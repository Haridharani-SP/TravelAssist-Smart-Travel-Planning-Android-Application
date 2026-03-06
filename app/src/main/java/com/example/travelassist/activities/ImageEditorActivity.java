package com.example.travelassist.activities;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.travelassist.R;

import java.io.OutputStream;

public class ImageEditorActivity extends AppCompatActivity {

    ImageView imageViewEditor;
    Button btnUploadImage, btnGrayScale, btnSepia, btnResize, btnSaveImage, btnResetImage;

    Bitmap originalBitmap;
    Bitmap editedBitmap;

    final int PICK_IMAGE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_editor);

        imageViewEditor = findViewById(R.id.imageViewEditor);
        btnUploadImage = findViewById(R.id.btnUploadImage);
        btnGrayScale = findViewById(R.id.btnGrayScale);
        btnSepia = findViewById(R.id.btnSepia);
        btnResize = findViewById(R.id.btnResize);
        btnSaveImage = findViewById(R.id.btnSaveImage);
        btnResetImage = findViewById(R.id.btnResetImage);

        btnUploadImage.setOnClickListener(v -> openGallery());
        btnGrayScale.setOnClickListener(v -> applyGray());
        btnSepia.setOnClickListener(v -> applySepia());
        btnResize.setOnClickListener(v -> resizeImage());
        btnSaveImage.setOnClickListener(v -> saveImageToGallery());
        btnResetImage.setOnClickListener(v -> resetImage());
    }

    // 📷 OPEN GALLERY
    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        startActivityForResult(intent, PICK_IMAGE);
    }

    // 📥 RECEIVE IMAGE
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE && resultCode == Activity.RESULT_OK && data != null) {
            try {
                Uri uri = data.getData();

                originalBitmap = MediaStore.Images.Media.getBitmap(
                        this.getContentResolver(),
                        uri
                );

                // ⭐ IMPORTANT → Copy to editable bitmap
                editedBitmap = originalBitmap.copy(Bitmap.Config.ARGB_8888, true);

                imageViewEditor.setImageBitmap(editedBitmap);

            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this,"Error Loading Image",Toast.LENGTH_SHORT).show();
            }
        }
    }

    // 🎨 GRAYSCALE
    private void applyGray() {

        if (editedBitmap == null) return;

        Bitmap bmpGray = Bitmap.createBitmap(
                editedBitmap.getWidth(),
                editedBitmap.getHeight(),
                Bitmap.Config.ARGB_8888);

        Canvas canvas = new Canvas(bmpGray);
        Paint paint = new Paint();

        ColorMatrix cm = new ColorMatrix();
        cm.setSaturation(0);

        paint.setColorFilter(new ColorMatrixColorFilter(cm));
        canvas.drawBitmap(editedBitmap, 0, 0, paint);

        editedBitmap = bmpGray;
        imageViewEditor.setImageBitmap(editedBitmap);
    }

    // 🎨 SEPIA
    private void applySepia() {

        if (editedBitmap == null) return;

        ColorMatrix sepiaMatrix = new ColorMatrix();
        sepiaMatrix.setScale(1f, 0.95f, 0.82f, 1f);

        Bitmap bmpSepia = Bitmap.createBitmap(
                editedBitmap.getWidth(),
                editedBitmap.getHeight(),
                Bitmap.Config.ARGB_8888);

        Canvas canvas = new Canvas(bmpSepia);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(sepiaMatrix));

        canvas.drawBitmap(editedBitmap, 0, 0, paint);

        editedBitmap = bmpSepia;
        imageViewEditor.setImageBitmap(editedBitmap);
    }

    // 📏 SAFE RESIZE
    private void resizeImage() {

        if (editedBitmap == null) {
            Toast.makeText(this,"Upload Image First",Toast.LENGTH_SHORT).show();
            return;
        }

        int oldWidth = editedBitmap.getWidth();
        int oldHeight = editedBitmap.getHeight();

        // ⭐ Resize to 50%
        int newWidth = (int)(oldWidth * 0.5);
        int newHeight = (int)(oldHeight * 0.5);

        editedBitmap = Bitmap.createScaledBitmap(
                editedBitmap,
                newWidth,
                newHeight,
                true
        );

        // ⭐ IMPORTANT → change scale type so resize visible
        imageViewEditor.setScaleType(ImageView.ScaleType.CENTER_INSIDE);

        imageViewEditor.setImageBitmap(editedBitmap);
        imageViewEditor.invalidate();

        Toast.makeText(this,
                "Resized: " + oldWidth + "x" + oldHeight +
                        " → " + newWidth + "x" + newHeight,
                Toast.LENGTH_LONG).show();
    }


    // 🔄 RESET IMAGE
    private void resetImage() {

        if(originalBitmap == null) return;

        editedBitmap = originalBitmap.copy(Bitmap.Config.ARGB_8888, true);
        imageViewEditor.setImageBitmap(editedBitmap);

        Toast.makeText(this,"Back To Original",Toast.LENGTH_SHORT).show();
    }

    // 💾 SAVE TO GALLERY
    private void saveImageToGallery() {

        if (editedBitmap == null) return;

        try {

            ContentValues values = new ContentValues();
            values.put(MediaStore.Images.Media.DISPLAY_NAME,
                    "Edited_" + System.currentTimeMillis() + ".png");
            values.put(MediaStore.Images.Media.MIME_TYPE, "image/png");
            values.put(MediaStore.Images.Media.RELATIVE_PATH,
                    "Pictures/TravelAssist");

            Uri uri = getContentResolver().insert(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                    values
            );

            OutputStream out = getContentResolver().openOutputStream(uri);

            editedBitmap.compress(Bitmap.CompressFormat.PNG, 100, out);

            if(out != null) out.close();

            Toast.makeText(this,
                    "Saved in Gallery → TravelAssist Folder",
                    Toast.LENGTH_LONG).show();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this,"Save Failed",Toast.LENGTH_SHORT).show();
        }
    }
}
