plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.travelassist"

    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.travelassist"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    // ⭐ Core Android
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // ⭐ Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // ⭐ Glide (Images from Internet)
    implementation("com.github.bumptech.glide:glide:4.16.0")
    annotationProcessor("com.github.bumptech.glide:compiler:4.16.0")

    // ⭐ OpenStreetMap (OSMDroid)
    implementation("org.osmdroid:osmdroid-android:6.1.18")

    // ⭐ Location Services (Current Location)
    implementation("com.google.android.gms:play-services-location:21.0.1")

}
