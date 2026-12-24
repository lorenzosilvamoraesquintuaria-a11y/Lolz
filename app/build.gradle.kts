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

val missingCardArt = mapOf(
    "ronin.png" to "https://api-assets.clashroyale.com/cards/300/X0dTFs7OGUavreDEzOtYd_YNZ8Zly6qgAE-dd-bNfWU.png",
    "minion-giant.png" to "https://api-assets.clashroyale.com/cards/300/VRjL0yVLzrnoe-IBh2l2fDHDok0L-UoM9cG-X_8xbMk.png",
    "barbarian-king.png" to "https://api-assets.clashroyale.com/cards/300/y_9ptoQP31ba01_EDFvXb7k9OotwUAhZRAkMbj2zmHk.png",
    "giant-ev1.png" to "https://api-assets.clashroyale.com/cardevolutions/300/Axr4ox5_b7edmLsoHxBX3vmgijAIibuF6RImTbqLlXE.png",
    "minion-horde-ev1.png" to "https://api-assets.clashroyale.com/cardevolutions/300/Wyjq5l0IXHTkX9Rmpap6HaH08MvjbxFp1xBO9a47YSI.png",
    "princess-ev1.png" to "https://api-assets.clashroyale.com/cardevolutions/300/bAwMcqp9EKVIKH3ZLm_m0MqZFSG72zG-vKxpx8aKoVs.png",
    "elite-barbarians-ev1.png" to "https://api-assets.clashroyale.com/cardevolutions/300/C88C5JH_F3lLZj6K-tLcMo5DPjrFmvzIb1R2M6xCfTE.png",
    "archer-queen-ev1.png" to "https://api-assets.clashroyale.com/cardevolutions/300/p7OQmOAFTery7zCzlpDdm-LOD1kINTm42AwIHchZfWk.png",
    "electro-giant-ev1.png" to "https://api-assets.clashroyale.com/cardevolutions/300/_uChZkNHAMq6tPb3v6A49xinOe3CnhjstOhG6OZbPYc.png",
    "mirror-ev1.png" to "https://api-assets.clashroyale.com/cardevolutions/300/wC6Cm9rKLEOk72zTsukVwxewKIoO4ZcMJun54zCPWvA.png",
    "balloon-hero.png" to "https://api-assets.clashroyale.com/cardheroes/300/qBipxLo-3hhCnPrApp2Nn3b2NgrSrvwzWytvREev0CY.png",
    "valkyrie-hero.png" to "https://api-assets.clashroyale.com/cardheroes/300/0lIoYf3Y_plFTzo95zZL93JVxpfb3MMgFDDhgSDGU9A.png",
    "ice-wizard-hero.png" to "https://api-assets.clashroyale.com/cardheroes/300/W3dkw0HTw9n1jB-zbknY2w3wHuyuLxSRIAV5fUT1SEY.png",
    "dark-prince-hero.png" to "https://api-assets.clashroyale.com/cardheroes/300/M7fXlrKXHu2IvpSGpk36kXVstslbR08Bbxcy0jQcln8.png",
    "bowler-hero.png" to "https://api-assets.clashroyale.com/cardheroes/300/SU4qFXmbQXWjvASxVI6z9IJuTYolx4A0MKK90sTIE88.png",
    "electro-wizard-hero.png" to "https://api-assets.clashroyale.com/cardheroes/300/RsFaHgB3w6vXsTjXdPr3x8l_GbV9TbOUCvIx07prbrQ.png",
    "berserker-hero.png" to "https://api-assets.clashroyale.com/cardheroes/300/NA6W8S1JBYBlOPwD3dNvJLFvVDKq-UuBs_J3i3ewLFI.png",
    "tombstone-hero.png" to "https://api-assets.clashroyale.com/cardheroes/300/LjSfSbwQfkZuRJY4pVxKspZ-a0iM5KAhU8w-a_N5Z7Y.png"
)

val downloadMissingCardArt by tasks.registering {
    dependsOn(syncClashAssets)
    doLast {
        val cardsDir = generatedClashAssets.get().dir("cards").asFile
        cardsDir.mkdirs()
        missingCardArt.forEach { (fileName, imageUrl) ->
            val target = cardsDir.resolve(fileName)
            if (!target.exists()) {
                try {
                    val connection = java.net.URL(imageUrl).openConnection()
                    connection.connectTimeout = 10000
                    connection.readTimeout = 15000
                    connection.setRequestProperty("User-Agent", "DeckRoyale-AssetSync/1.0")
                    val bytes = connection.getInputStream().use { it.readBytes() }
                    val pngSignature = byteArrayOf(
                        0x89.toByte(), 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A
                    )
                    if (bytes.size > 128 && bytes.copyOfRange(0, 8).contentEquals(pngSignature)) {
                        target.writeBytes(bytes)
                    } else {
                        logger.warn("Card artwork response was not a valid PNG: $fileName")
                    }
                } catch (error: Exception) {
                    logger.warn("Could not download $fileName; runtime CDN fallback remains enabled. ${error.message}")
                }
            }
        }
    }
}

tasks.named("preBuild").configure { dependsOn(downloadMissingCardArt) }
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
