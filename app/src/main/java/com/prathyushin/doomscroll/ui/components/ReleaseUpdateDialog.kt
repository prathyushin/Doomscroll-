package com.prathyushin.doomscroll.ui.components

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Environment
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.prathyushin.doomscroll.ui.theme.ZenColors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class ReleaseUpdate(
    val version: String,
    val apkUrl: String,
    val apkName: String
)

object ReleaseUpdateChecker {
    private const val PREFS = "doom_scroll_updates"
    private const val LAST_CHECK = "last_daily_check"
    private const val RELEASE_API = "https://api.github.com/repos/prathyushin/Doomscroll-/releases/latest"
    private const val DAY_MS = 24L * 60L * 60L * 1000L

    suspend fun checkDaily(context: Context): ReleaseUpdate? = withContext(Dispatchers.IO) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val now = System.currentTimeMillis()
        if (now - prefs.getLong(LAST_CHECK, 0L) < DAY_MS) return@withContext null

        var connection: HttpURLConnection? = null
        try {
            connection = (URL(RELEASE_API).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 7000
                readTimeout = 7000
                setRequestProperty("Accept", "application/vnd.github+json")
                setRequestProperty("User-Agent", "Doom-Scroll-Android")
            }
            if (connection.responseCode != HttpURLConnection.HTTP_OK) return@withContext null
            val body = connection.inputStream.bufferedReader().use { it.readText() }
            prefs.edit().putLong(LAST_CHECK, now).apply()

            val release = JSONObject(body)
            val tag = release.optString("tag_name").removePrefix("v")
            val current = context.packageManager.getPackageInfo(context.packageName, 0).versionName
                .orEmpty().substringBefore(' ')
            if (compareVersions(tag, current) <= 0) return@withContext null

            val assets = release.optJSONArray("assets") ?: return@withContext null
            for (index in 0 until assets.length()) {
                val asset = assets.optJSONObject(index) ?: continue
                val expectedApkName = "DoomScroll-v$tag.apk"
                if (asset.optString("name") == expectedApkName) {
                    val url = asset.optString("browser_download_url")
                    if (url.startsWith("https://github.com/")) {
                        return@withContext ReleaseUpdate(tag, url, expectedApkName)
                    }
                }
            }
            null
        } catch (_: Exception) {
            null
        } finally {
            connection?.disconnect()
        }
    }

    fun download(context: Context, update: ReleaseUpdate) {
        val request = DownloadManager.Request(Uri.parse(update.apkUrl))
            .setTitle("Doom Scroll v${update.version}")
            .setDescription("Downloading the latest Zen update")
            .setMimeType("application/vnd.android.package-archive")
            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            .setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, update.apkName)
            .setAllowedOverMetered(true)
            .setAllowedOverRoaming(false)
        val manager = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
        manager.enqueue(request)
    }

    private fun compareVersions(first: String, second: String): Int {
        val a = Regex("\\d+").findAll(first).mapNotNull { it.value.toIntOrNull() }.toList()
        val b = Regex("\\d+").findAll(second).mapNotNull { it.value.toIntOrNull() }.toList()
        for (index in 0 until maxOf(a.size, b.size)) {
            val left = a.getOrElse(index) { 0 }
            val right = b.getOrElse(index) { 0 }
            if (left != right) return left.compareTo(right)
        }
        return 0
    }
}

@Composable
fun ReleaseUpdateDialog(
    update: ReleaseUpdate,
    onDownload: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 22.dp),
            shape = RoundedCornerShape(34.dp),
            color = Color(0xFF191C20),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
            shadowElevation = 28.dp
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(27.dp),
                    color = Color(0xFF101215),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.07f))
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Doom Scroll v${update.version}",
                            color = Color.White,
                            fontWeight = FontWeight.Medium,
                            style = androidx.compose.material3.MaterialTheme.typography.headlineSmall
                        )
                        Spacer(Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(
                                modifier = Modifier.size(7.dp).clip(RoundedCornerShape(50))
                                    .background(ZenColors.Mint)
                            )
                            Text("Update available", color = Color(0xFF9A9FA6), style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
                        }
                        Spacer(Modifier.height(26.dp))
                        ZenUpdateEmblem(modifier = Modifier.size(154.dp))
                        Spacer(Modifier.height(20.dp))
                    }
                }

                Spacer(Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 4.dp, bottom = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ZenUpdateEmblem(modifier = Modifier.size(38.dp))
                        Column {
                            Text("v${update.version}", color = Color.White, fontWeight = FontWeight.SemiBold)
                            Text("Ready to install", color = Color(0xFF9A9FA6), style = androidx.compose.material3.MaterialTheme.typography.labelMedium)
                        }
                    }
                    Button(
                        onClick = onDownload,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = ZenColors.Mint, contentColor = Color(0xFF101215))
                    ) {
                        Text("Update now", fontWeight = FontWeight.Bold)
                    }
                }
                TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) {
                    Text("Not now", color = Color(0xFF9A9FA6))
                }
            }
        }
    }
}

@Composable
private fun ZenUpdateEmblem(modifier: Modifier = Modifier) {
    androidx.compose.foundation.Canvas(modifier = modifier) {
        val stroke = size.minDimension * 0.105f
        val inset = stroke * 1.25f
        drawArc(
            brush = Brush.sweepGradient(listOf(Color(0xFF72E8BD), Color(0xFFB8F2D0), Color(0xFF72E8BD))),
            startAngle = 48f,
            sweepAngle = 286f,
            useCenter = false,
            topLeft = androidx.compose.ui.geometry.Offset(inset, inset),
            size = androidx.compose.ui.geometry.Size(size.width - inset * 2, size.height - inset * 2),
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = stroke, cap = androidx.compose.ui.graphics.StrokeCap.Round)
        )
        drawCircle(
            color = Color(0xFFB8F2D0),
            radius = stroke * 0.58f,
            center = androidx.compose.ui.geometry.Offset(size.width * 0.68f, size.height * 0.17f)
        )
        val barWidth = stroke * 0.82f
        val barHeight = size.height * 0.36f
        val top = (size.height - barHeight) / 2f
        drawRoundRect(Color(0xFFB8F2D0), androidx.compose.ui.geometry.Offset(size.width * 0.39f, top), androidx.compose.ui.geometry.Size(barWidth, barHeight), androidx.compose.ui.geometry.CornerRadius(barWidth / 2f))
        drawRoundRect(Color(0xFF72E8BD), androidx.compose.ui.geometry.Offset(size.width * 0.57f, top), androidx.compose.ui.geometry.Size(barWidth, barHeight), androidx.compose.ui.geometry.CornerRadius(barWidth / 2f))
    }
}
