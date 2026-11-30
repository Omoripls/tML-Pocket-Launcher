package app.com.tmlpocket.feature.installation

import android.content.pm.PackageManager
import app.com.tmlpocket.BuildConfig

internal enum class MobileTerrariaChannel(
    val id: String,
    val packageName: String,
    certificateSha256: String,
) {
    GOOGLE_PLAY(
        "google-play",
        "com.and.games505.TerrariaPaid",
        "df4faf826627a08e6b24489f4ef64b7330debe6c1d5dc5834bf422dfc19a8542",
    );

    private val certificate = certificateSha256.chunked(2).map { it.toInt(16).toByte() }.toByteArray()

    // Debug builds skip the Google Play certificate match for the mass test phase;
    // release builds always enforce it.
    fun hasTrustedSignature(manager: PackageManager): Boolean =
        BuildConfig.SKIP_TERRARIA_SIGNATURE_CHECK ||
            manager.hasSigningCertificate(packageName, certificate, PackageManager.CERT_INPUT_SHA256)
}
