plugins { id("com.android.application") version "8.13.2" }

android {
    namespace = "com.musegadgets.j8"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.musegadgets.j8"
        minSdk = 27
        targetSdk = 28
        versionCode = 2
        versionName = "0.1-pairing-fixed"
    }
}
