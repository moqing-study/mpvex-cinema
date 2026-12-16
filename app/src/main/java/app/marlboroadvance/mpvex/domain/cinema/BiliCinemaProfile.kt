package app.marlboroadvance.mpvex.domain.cinema

import `is`.xyz.mpv.MPVLib
import java.io.File

enum class CinemaTier(
  val code: String,
  val shortName: String,
  val hudDetail: String,
  val debandEnabled: Boolean,
  val debandIterations: Int,
  val debandThreshold: Int,
  val debandRange: Int,
  val debandGrain: Int,
  val scale: String,
  val dscale: String,
  val scaleAntiring: Double,
  val sharpen: Double,
  val enableInterpolation: Boolean,
  val tscale: String,
  val audioFilter: String,
  val defaultSpeed: Float,
  val subUseMargins: Boolean,
  val hideDanmakuByDefault: Boolean,
) {
  S1(
    code = "S1",
    shortName = "文字UI",
    hudDetail = "轻量自适应锐化 · 零涂抹 · 无弹幕 · 流畅直出",
    debandEnabled = false,
    debandIterations = 1,
    debandThreshold = 24,
    debandRange = 16,
    debandGrain = 0,
    scale = "spline36",
    dscale = "mitchell",
    scaleAntiring = 0.5,
    sharpen = 0.0,
    enableInterpolation = false,
    tscale = "oversample",
    audioFilter = "lavfi=[dynaudnorm=f=150:g=15:p=0.9]",
    defaultSpeed = 1.25f,
    subUseMargins = true,
    hideDanmakuByDefault = true,
  ),
  S2(
    code = "S2",
    shortName = "实拍口播",
    hudDetail = "纯净spline36缩放 · 轻锐化不放大马赛克 · 人声均衡",
    debandEnabled = false,
    debandIterations = 1,
    debandThreshold = 24,
    debandRange = 16,
    debandGrain = 0,
    scale = "spline36",
    dscale = "mitchell",
    scaleAntiring = 0.5,
    sharpen = 0.06,
    enableInterpolation = false,
    tscale = "oversample",
    audioFilter = "lavfi=[dynaudnorm=f=150:g=15:p=0.9]",
    defaultSpeed = 1.25f,
    subUseMargins = true,
    hideDanmakuByDefault = true,
  ),
  S3(
    code = "S3",
    shortName = "实拍大片",
    hudDetail = "单路FSRCNNX-8轻量超分 · 无卡顿 · 原生帧率",
    debandEnabled = false,
    debandIterations = 1,
    debandThreshold = 24,
    debandRange = 16,
    debandGrain = 0,
    scale = "spline36",
    dscale = "mitchell",
    scaleAntiring = 0.5,
    sharpen = 0.0,
    enableInterpolation = false,
    tscale = "oversample",
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = true,
  ),
  S4(
    code = "S4",
    shortName = "2D动画",
    hudDetail = "轻量Anime4K线条重建 · 轻去色带 · 流畅不卡",
    debandEnabled = true,
    debandIterations = 1,
    debandThreshold = 28,
    debandRange = 16,
    debandGrain = 0,
    scale = "spline36",
    dscale = "mitchell",
    scaleAntiring = 0.5,
    sharpen = 0.0,
    enableInterpolation = false,
    tscale = "oversample",
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = true,
  ),
  S5(
    code = "S5",
    shortName = "3D游戏",
    hudDetail = "单路FSRCNNX-8轻量超分 · 流畅直出",
    debandEnabled = false,
    debandIterations = 1,
    debandThreshold = 24,
    debandRange = 16,
    debandGrain = 0,
    scale = "spline36",
    dscale = "mitchell",
    scaleAntiring = 0.5,
    sharpen = 0.0,
    enableInterpolation = false,
    tscale = "oversample",
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = true,
  ),
  S6(
    code = "S6",
    shortName = "高频特效",
    hudDetail = "纯净spline36缩放 · 零着色器防撕裂",
    debandEnabled = false,
    debandIterations = 1,
    debandThreshold = 24,
    debandRange = 16,
    debandGrain = 0,
    scale = "spline36",
    dscale = "mitchell",
    scaleAntiring = 0.5,
    sharpen = 0.0,
    enableInterpolation = false,
    tscale = "oversample",
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = true,
  ),
  S7(
    code = "S7",
    shortName = "低清优化",
    hudDetail = "单路FSRCNNX-8轻量放大 · 轻去色带 · 人声均衡",
    debandEnabled = true,
    debandIterations = 1,
    debandThreshold = 28,
    debandRange = 16,
    debandGrain = 0,
    scale = "spline36",
    dscale = "mitchell",
    scaleAntiring = 0.5,
    sharpen = 0.0,
    enableInterpolation = false,
    tscale = "oversample",
    audioFilter = "lavfi=[dynaudnorm=f=150:g=15:p=0.9]",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = true,
  ),
  S8(
    code = "S8",
    shortName = "音乐沉浸",
    hudDetail = "音轨无损直通 · 纯净spline36缩放 · 静默弹幕",
    debandEnabled = false,
    debandIterations = 1,
    debandThreshold = 24,
    debandRange = 16,
    debandGrain = 0,
    scale = "spline36",
    dscale = "mitchell",
    scaleAntiring = 0.5,
    sharpen = 0.0,
    enableInterpolation = false,
    tscale = "oversample",
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = true,
  ),
  RAW(
    code = "原画",
    shortName = "直出",
    hudDetail = "已关闭所有滤镜与着色器（纯硬解原画直出）",
    debandEnabled = false,
    debandIterations = 1,
    debandThreshold = 24,
    debandRange = 16,
    debandGrain = 0,
    scale = "bilinear",
    dscale = "bilinear",
    scaleAntiring = 0.0,
    sharpen = 0.0,
    enableInterpolation = false,
    tscale = "oversample",
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = true,
  );

  fun badgeLabel(): String = if (this == RAW) "原画直出" else "$code $shortName"

  fun hudBanner(
    skippedInterpForHighFps: Boolean = false,
    backendTag: String = "",
    shaderCount: Int = 0,
  ): String {
    val meta = if (backendTag.isNotEmpty() && this != RAW) " [$backendTag · ${shaderCount}着色器]" else ""
    return "${badgeLabel()} · $hudDetail$meta"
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

  /**
   * Mobile-safe, anti-freeze shader selection (max 1-2 lightweight shaders, zero desktop-class stacks).
   * - S2 (low/mid-bitrate talking-head): ZERO neural upscalers so compression blocks & news footage never get smeared or exaggerated.
   * - S1: lightweight adaptive-sharpen only.
   * - S3/S5/S7: single lightweight FSRCNNX_x2_8-0-4-1 (8ch) only.
   * - S4: lightweight Anime4K clamp + single x2_M upscale (safe on both OpenGL ES & Vulkan).
   */
  fun selectShaderFiles(
    tier: CinemaTier,
    isNativeHighFps: Boolean,
    isVulkanGpuNext: Boolean,
  ): List<String> =
    when (tier) {
      CinemaTier.S1 -> listOf("adaptive-sharpen.glsl")
      CinemaTier.S2, CinemaTier.S6, CinemaTier.S8, CinemaTier.RAW -> emptyList()
      CinemaTier.S3, CinemaTier.S5, CinemaTier.S7 ->
        if (isNativeHighFps) emptyList() else listOf("FSRCNNX_x2_8-0-4-1.glsl")
      CinemaTier.S4 ->
        if (isNativeHighFps) {
          emptyList()
        } else {
          listOf("Anime4K_Clamp_Highlights.glsl", "Anime4K_Upscale_CNN_x2_M.glsl")
        }
    }

  fun applyToMpv(
    tier: CinemaTier,
    shaderDir: File,
    videoFps: Double,
    applyDefaultSpeed: Boolean,
  ): Pair<String, String> {
    val currentVo = runCatching { MPVLib.getPropertyString("current-vo") ?: MPVLib.getPropertyString("vo") }.getOrNull().orEmpty()
    val currentGpuApi = runCatching { MPVLib.getPropertyString("gpu-api") }.getOrNull().orEmpty()
    val isVulkanGpuNext = currentVo == "gpu-next" && currentGpuApi == "vulkan"
    val isNativeHighFps = videoFps >= 55.0

    val chosenFiles = selectShaderFiles(
      tier = tier,
      isNativeHighFps = isNativeHighFps,
      isVulkanGpuNext = isVulkanGpuNext,
    )
    val resolvedShaders = chosenFiles
      .map { File(shaderDir, it) }
      .filter { it.isFile && it.length() > 0 }
      .map { it.absolutePath }
    val shaderChain = resolvedShaders.joinToString(":")

    runCatching { MPVLib.setPropertyString("glsl-shaders", shaderChain) }
    runCatching { MPVLib.setPropertyString("scale", tier.scale) }
    runCatching { MPVLib.setPropertyString("dscale", tier.dscale) }
    runCatching { MPVLib.setPropertyDouble("scale-antiring", tier.scaleAntiring) }
    runCatching { MPVLib.setPropertyBoolean("correct-downscaling", false) }
    runCatching { MPVLib.setPropertyBoolean("linear-downscaling", false) }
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

    // Always use audio sync & no interpolation on mobile to eliminate GPU frame-queue freezes
    runCatching {
      MPVLib.setPropertyString("video-sync", "audio")
      MPVLib.setPropertyBoolean("interpolation", false)
    }

    // Hide subtitles/danmaku by default (user can still manually toggle soft subtitles anytime)
    runCatching {
      MPVLib.setPropertyBoolean("sub-use-margins", tier.subUseMargins)
      MPVLib.setPropertyBoolean("sub-ass-force-margins", false)
      MPVLib.setPropertyBoolean("sub-visibility", !tier.hideDanmakuByDefault)
    }

    runCatching { MPVLib.setPropertyString("af", tier.audioFilter) }

    if (applyDefaultSpeed) {
      runCatching { MPVLib.setPropertyDouble("speed", tier.defaultSpeed.toDouble()) }
    }

    val backendTag = when {
      isVulkanGpuNext -> "Vulkan"
      currentVo.isNotEmpty() -> "$currentVo/$currentGpuApi"
      else -> "GPU"
    }
    return shaderChain to tier.hudBanner(
      skippedInterpForHighFps = false,
      backendTag = backendTag,
      shaderCount = resolvedShaders.size,
    )
  }
}
