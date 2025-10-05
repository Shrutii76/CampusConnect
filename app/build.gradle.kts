


// The file path is 'build.gradle.kts' (app:module)

// app/build.gradle.kts

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // Apply the Compose plugin directly. Remove the duplicate line.
    alias(libs.plugins.kotlin.compose) // Corrected alias
}


android {
    namespace = "com.example.campusconnect"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.campusconnect"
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
    // REMOVED: The deprecated kotlinOptions block is no longer needed here.
    buildFeatures {
        compose = true
        viewBinding = true
        dataBinding = true
    }
    // For Compose, it's also common to specify the compiler version here

}

// FIX: Add this block to configure the Kotlin compiler
tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
        // You can set other compiler options here if needed
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.annotation)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.room.common.jvm)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    // Note: libs.ui.test.junit4 seems to be a duplicate of androidx.ui.test.junit4
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
    implementation(libs.androidx.glance)
    implementation(libs.androidx.glance.material3)
// Fixes: AppCompatActivity
    implementation(libs.androidx.appcompat.v161)

// Fixes: EdgeToEdge, which is part of the activity library
    implementation(libs.androidx.activity.ktx)

// Fixes: ViewCompat, WindowInsetsCompat, Insets, and other core utilities
    implementation(libs.androidx.core.ktx.v1101)

// Recommended: This is often required if R.id.main is a ConstraintLayout
// and helps resolve R.id.main if it's the root of activity_home.xml
    implementation(libs.androidx.constraintlayout.v214)
    // Room Database dependencies
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    // To use the Kotlin Symbol Processing (KSP) for Room, you should have a dependency like this:
    // ksp(libs.androidx.room.compiler)
    constraints {
        implementation("androidx.arch.core:core-runtime:2.2.0") {
            because("Ensuring a consistent version of core-runtime across the app")
        }
    }
}
