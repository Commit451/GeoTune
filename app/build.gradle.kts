buildscript {
    repositories {
        maven("https://maven.fabric.io/public")
    }
    dependencies {
        classpath(libs.fabricGradle)
    }
}

plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.androidLegacyKapt)
}

// Retain the existing crash-reporting integration; replacing Fabric needs a
// separately authorized service migration and real Firebase app configuration.
apply(plugin = "io.fabric")

android {
    namespace = "com.jawnnypoo.geotune"
    compileSdk = libs.versions.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.jawnnypoo.geotune"
        minSdk = libs.versions.minSdk.get().toInt()
        targetSdk = libs.versions.targetSdk.get().toInt()
        versionCode = 111
        versionName = "1.1.1"
        vectorDrawables.useSupportLibrary = true
        manifestPlaceholders["google_api_key"] =
            providers.gradleProperty("GEOTUNE_GOOGLE_API_KEY").getOrElse("")
        // Preserve the existing build-only fallback, not a working service key.
        manifestPlaceholders["fabric_key"] = providers.gradleProperty("GEOTUNE_FABRIC_KEY")
            .getOrElse("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa")
    }

    buildFeatures {
        buildConfig = true
    }

    // Kotlin 2.5 no longer supports the old compiler's default JVM 1.6 target.
    // D8 desugars JVM 8 bytecode without changing the app's minimum Android API.
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        debug {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            (this as ExtensionAware).extraProperties["enableCrashlytics"] = false
        }
    }
}

dependencies {
    implementation(libs.kotlinStdlib)

    implementation(libs.appcompat)
    implementation(libs.recyclerview)
    implementation(libs.design)
    implementation(libs.cardview)

    implementation(libs.playServicesLocation)
    implementation(libs.playServicesMaps)
    implementation(libs.playServicesPlaces)

    implementation(libs.timber)
    implementation(libs.rxjava)
    implementation(libs.rxandroid)

    implementation(libs.parcelerApi)
    kapt(libs.parcelerProcessor)

    implementation(libs.discreteSeekbar)
    implementation(libs.reptar)
    implementation(libs.addendum)
    implementation(libs.addendumRecyclerview)
    implementation(libs.addendumParceler)
    implementation(libs.crashlytics)
}
