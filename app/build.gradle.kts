plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}
android {
    namespace = "com.lolzexploit"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.lolzexploit"
        minSdk = 28
        targetSdk = 36
        versionCode = 3
        versionName = "1.2.0"
    }
    buildFeatures { compose = true }
    sourceSets.getByName("main").assets.srcDir(layout.buildDirectory.dir("generated/clashAssets"))
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
val generatedClashAssets = layout.buildDirectory.dir("generated/clashAssets")
val syncClashAssets by tasks.registering(Copy::class) {
    from("../clash-assets/cards") { into("cards") }
    from("../clash-assets/arenas") { into("arenas") }
    from("../clash-assets/badges") { into("badges") }
    from("../clash-assets/chests") { into("chests") }
    from("../clash-assets/trade-tokens") { into("trade-tokens") }
    from("../clash-assets/ui") { into("ui") }
    into(generatedClashAssets)
}

// Ensure generated Clash assets exist before Android processes the main asset source set.
tasks.named("preBuild").configure {
    dependsOn(syncClashAssets)
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2026.06.01")
    implementation(composeBom)
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.core:core-ktx:1.17.0")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("io.coil-kt:coil-compose:2.7.0")
    debugImplementation("androidx.compose.ui:ui-tooling")
}
