// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply true

}
android {
    compileSdk = 34  // harus ada di SDK kamu

    defaultConfig {
        targetSdk = 34
        minSdk = 24
    }
}