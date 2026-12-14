package app.marlboroadvance.mpvex.domain.cinema

import `is`.xyz.mpv.MPVLib
import java.io.File

enum class CinemaTier(
  val code: String,
  val shortName: String,
  val hudDetail: String,
  val shaderFiles: List<String>,
  val debandEnabled: Boolean,
  val debandIterations: Int,
  val debandThreshold: Int,
  val debandRange: Int,
  val debandGrain: Int,
  val scale: String,
  val scaleAntiring: Double,
  val sharpen: Double,
  val enableInterpolation: Boolean,
  val audioFilter: String,
  val defaultSpeed: Float,
  val subUseMargins: Boolean,
  val hideDanmakuByDefault: Boolean,
) {
  S1(
    code = "S1",
    shortName = "文字UI",
    hudDetail = "锐利缩放 · 轻去色带 · 禁光流 · 人声均衡",
    shaderFiles = emptyList(),
    debandEnabled = true,
    debandIterations = 1,
    debandThreshold = 28,
    debandRange = 16,
    debandGrain = 8,
    scale = "ewa_lanczossharp",
    scaleAntiring = 0.6,
    sharpen = 0.12,
    enableInterpolation = false,
    audioFilter = "lavfi=[dynaudnorm=f=150:g=15:p=0.9]",
    defaultSpeed = 1.25f,
    subUseMargins = true,
    hideDanmakuByDefault = false,
  ),
  S2(
    code = "S2",
    shortName = "实拍口播",
    hudDetail = "FSRCNNX超分 · 色度还原 · 中去色带 · 人声均衡",
    shaderFiles = listOf("FSRCNNX_x2_8-0-4-1.glsl", "KrigBilateral.glsl"),
    debandEnabled = true,
    debandIterations = 2,
    debandThreshold = 48,
    debandRange = 16,
    debandGrain = 20,
    scale = "spline64",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = false,
    audioFilter = "lavfi=[dynaudnorm=f=150:g=15:p=0.9]",
    defaultSpeed = 1.25f,
    subUseMargins = true,
    hideDanmakuByDefault = false,
  ),
  S3(
    code = "S3",
    shortName = "实拍大片",
    hudDetail = "FSRCNNX 2x超分 · 色度还原 · 轻去色带 · 平滑插帧",
    shaderFiles = listOf("FSRCNNX_x2_8-0-4-1.glsl", "KrigBilateral.glsl"),
    debandEnabled = true,
    debandIterations = 1,
    debandThreshold = 32,
    debandRange = 16,
    debandGrain = 12,
    scale = "ewa_lanczossharp",
    scaleAntiring = 0.6,
    sharpen = 0.05,
    enableInterpolation = true,
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = false,
  ),
  S4(
    code = "S4",
    shortName = "2D动画",
    hudDetail = "ArtCNN线条重建 · 中去色带 · 平滑插帧",
    shaderFiles = listOf("Anime4K_Clamp_Highlights.glsl", "Ani4Kv2_ArtCNN_C4F32_i2_CMP.glsl"),
    debandEnabled = true,
    debandIterations = 2,
    debandThreshold = 48,
    debandRange = 16,
    debandGrain = 24,
    scale = "spline64",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = true,
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = false,
  ),
  S5(
    code = "S5",
    shortName = "3D游戏",
    hudDetail = "FSRCNNX 2x超分 · 色度还原 · 轻去色带 · 平滑插帧",
    shaderFiles = listOf("FSRCNNX_x2_8-0-4-1.glsl", "KrigBilateral.glsl"),
    debandEnabled = true,
    debandIterations = 1,
    debandThreshold = 32,
    debandRange = 16,
    debandGrain = 10,
    scale = "ewa_lanczossharp",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = true,
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = false,
  ),
  S6(
    code = "S6",
    shortName = "高频特效",
    hudDetail = "中去色带 · 稳定缩放 · 禁光流防撕裂",
    shaderFiles = emptyList(),
    debandEnabled = true,
    debandIterations = 2,
    debandThreshold = 44,
    debandRange = 16,
    debandGrain = 18,
    scale = "spline64",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = false,
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = false,
  ),
  S7(
    code = "S7",
    shortName = "低清抢救",
    hudDetail = "强去色带 · Anime4K修复放大 · 人声补强",
    shaderFiles = listOf(
      "Anime4K_Clamp_Highlights.glsl",
      "Anime4K_Restore_CNN_M.glsl",
      "Anime4K_Upscale_CNN_x2_M.glsl",
    ),
    debandEnabled = true,
    debandIterations = 3,
    debandThreshold = 64,
    debandRange = 20,
    debandGrain = 28,
    scale = "spline64",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = true,
    audioFilter = "lavfi=[dynaudnorm=f=150:g=15:p=0.9]",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = false,
  ),
  S8(
    code = "S8",
    shortName = "音乐沉浸",
    hudDetail = "音轨无损直通 · 轻去色带 · FSRCNNX超分",
    shaderFiles = listOf("FSRCNNX_x2_8-0-4-1.glsl", "KrigBilateral.glsl"),
    debandEnabled = true,
    debandIterations = 1,
    debandThreshold = 32,
    debandRange = 16,
    debandGrain = 10,
    scale = "spline64",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = false,
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = true,
  ),
  RAW(
    code = "原画",
    shortName = "对比",
    hudDetail = "已关闭所有增强滤镜与着色器（原画直出）",
    shaderFiles = emptyList(),
    debandEnabled = false,
    debandIterations = 1,
    debandThreshold = 32,
    debandRange = 16,
    debandGrain = 0,
    scale = "bilinear",
    scaleAntiring = 0.0,
    sharpen = 0.0,
    enableInterpolation = false,
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = false,
  );

  fun badgeLabel(): String = if (this == RAW) "原画对比" else "$code $shortName"

  fun hudBanner(skippedInterpForHighFps: Boolean = false): String {
    val suffix = if (skippedInterpForHighFps) " (原生高帧直出)" else ""
    return "${badgeLabel()} · $hudDetail$suffix"
  }

  fun next(): CinemaTier {
    val all = entries
    return all[(ordinal + 1) % all.size]
  }
}

object BiliCinemaProfile {
  private val TAG_REGEX = Regex("""\[(S[1-8])\]""")

  fun detectTier(fileName: String?, filePath: String?): CinemaTier? {
    val fromName = fileName?.let { TAG_REGEX.find(it)?.groupValues?.getOrNull(1) }
    val fromPath = filePath?.let { TAG_REGEX.find(it)?.groupValues?.getOrNull(1) }
    val code = fromName ?: fromPath ?: readSidecarTier(filePath)
    return code?.let { c -> CinemaTier.entries.firstOrNull { it.code == c } }
  }

  private fun readSidecarTier(filePath: String?): String? {
    if (filePath.isNullOrBlank() || !filePath.startsWith("/")) return null
    return runCatching {
      val videoFile = File(filePath)
      val base = videoFile.nameWithoutExtension
      val sidecar = File(videoFile.parentFile, "$base.bili.json")
      if (!sidecar.isFile) return null
      val text = sidecar.readText()
      Regex(""""tier"\s*:\s*"(S[1-8])"""").find(text)?.groupValues?.getOrNull(1)
    }.getOrNull()
  }

  fun applyToMpv(
    tier: CinemaTier,
    shaderDir: File,
    videoFps: Double,
    applyDefaultSpeed: Boolean,
  ): Pair<String, String> {
    val resolvedShaders = tier.shaderFiles
      .map { File(shaderDir, it) }
      .filter { it.isFile && it.length() > 0 }
      .map { it.absolutePath }
    val shaderChain = resolvedShaders.joinToString(":")

    runCatching { MPVLib.setPropertyString("glsl-shaders", shaderChain) }
    runCatching { MPVLib.setPropertyString("scale", tier.scale) }
    runCatching { MPVLib.setPropertyDouble("scale-antiring", tier.scaleAntiring) }
    runCatching { MPVLib.setPropertyDouble("sharpen", tier.sharpen) }

    runCatching {
      MPVLib.setPropertyBoolean("deband", tier.debandEnabled)
      if (tier.debandEnabled) {
        MPVLib.setPropertyInt("deband-iterations", tier.debandIterations)
        MPVLib.setPropertyInt("deband-threshold", tier.debandThreshold)
        MPVLib.setPropertyInt("deband-range", tier.debandRange)
        MPVLib.setPropertyInt("deband-grain", tier.debandGrain)
      }
    }

    val isNativeHighFps = videoFps >= 55.0
    val actualInterp = tier.enableInterpolation && !isNativeHighFps
    runCatching {
      MPVLib.setPropertyString("video-sync", if (tier == CinemaTier.RAW) "audio" else "display-resample")
      MPVLib.setPropertyBoolean("interpolation", actualInterp)
      if (actualInterp) {
        MPVLib.setPropertyString("tscale", "oversample")
      }
    }

    runCatching {
      MPVLib.setPropertyBoolean("sub-use-margins", tier.subUseMargins)
      MPVLib.setPropertyBoolean("sub-ass-force-margins", false)
    }

    runCatching { MPVLib.setPropertyString("af", tier.audioFilter) }

    if (applyDefaultSpeed) {
      runCatching { MPVLib.setPropertyDouble("speed", tier.defaultSpeed.toDouble()) }
    }

    if (tier.hideDanmakuByDefault) {
      runCatching { MPVLib.setPropertyBoolean("sub-visibility", false) }
    }

    return shaderChain to tier.hudBanner(skippedInterpForHighFps = tier.enableInterpolation && isNativeHighFps)
  }
}
