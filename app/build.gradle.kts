import java.util.Properties
import java.io.FileInputStream

val props = Properties().apply {
    load(FileInputStream(rootProject.file("local.properties")))
}

plugins { alias(libs.plugins.android.application) }

android {
    namespace = "com.example.searchaddressexample"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.example.searchaddressexample"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        // BuildConfig로 주입
        buildConfigField(
            "String",
            "KAKAO_MAP_KEY",
            "\"${props.getProperty("KAKAO_MAP_KEY")}\""
        )
    }
    buildFeatures { buildConfig = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    implementation("com.kakao.maps.open:android:2.12.8")
}
