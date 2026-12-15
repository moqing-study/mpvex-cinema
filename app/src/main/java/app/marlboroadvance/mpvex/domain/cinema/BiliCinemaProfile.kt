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
    hudDetail = "自适应锐化 · 轻去色带 · 禁光流 · 人声均衡",
    debandEnabled = true,
    debandIterations = 1,
    debandThreshold = 28,
    debandRange = 16,
    debandGrain = 8,
    scale = "ewa_lanczossharp",
    dscale = "mitchell",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = false,
    tscale = "oversample",
    audioFilter = "lavfi=[dynaudnorm=f=150:g=15:p=0.9]",
    defaultSpeed = 1.25f,
    subUseMargins = true,
    hideDanmakuByDefault = false,
  ),
  S2(
    code = "S2",
    shortName = "实拍口播",
    hudDetail = "FSRCNNX-16超分 · SSSR锐度锁 · 色度还原 · 人声均衡",
    debandEnabled = true,
    debandIterations = 2,
    debandThreshold = 48,
    debandRange = 16,
    debandGrain = 20,
    scale = "ewa_lanczossharp",
    dscale = "mitchell",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = false,
    tscale = "oversample",
    audioFilter = "lavfi=[dynaudnorm=f=150:g=15:p=0.9]",
    defaultSpeed = 1.25f,
    subUseMargins = true,
    hideDanmakuByDefault = false,
  ),
  S3(
    code = "S3",
    shortName = "实拍大片",
    hudDetail = "FSRCNNX-16超分 · SSSR锐度锁 · 色度还原 · 120Hz平滑插帧",
    debandEnabled = true,
    debandIterations = 1,
    debandThreshold = 32,
    debandRange = 16,
    debandGrain = 12,
    scale = "ewa_lanczossharp",
    dscale = "mitchell",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = true,
    tscale = "sphinx",
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = false,
  ),
  S4(
    code = "S4",
    shortName = "2D动画",
    hudDetail = "ArtCNN去噪超分 · SSSR锐度锁 · 中去色带 · 120Hz平滑插帧",
    debandEnabled = true,
    debandIterations = 2,
    debandThreshold = 48,
    debandRange = 16,
    debandGrain = 24,
    scale = "spline64",
    dscale = "mitchell",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = true,
    tscale = "sphinx",
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = false,
  ),
  S5(
    code = "S5",
    shortName = "3D游戏",
    hudDetail = "FSRCNNX超分 · SSSR锐度锁 · 色度还原 · 120Hz平滑插帧",
    debandEnabled = true,
    debandIterations = 1,
    debandThreshold = 32,
    debandRange = 16,
    debandGrain = 10,
    scale = "ewa_lanczossharp",
    dscale = "mitchell",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = true,
    tscale = "sphinx",
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = false,
  ),
  S6(
    code = "S6",
    shortName = "高频特效",
    hudDetail = "SSSR锐度锁 · 中去色带 · 稳定缩放 · 禁光流防撕裂",
    debandEnabled = true,
    debandIterations = 2,
    debandThreshold = 44,
    debandRange = 16,
    debandGrain = 18,
    scale = "spline64",
    dscale = "mitchell",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = false,
    tscale = "oversample",
    audioFilter = "",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = false,
  ),
  S7(
    code = "S7",
    shortName = "低清抢救",
    hudDetail = "强去色带 · Anime4K修复放大 · SSSR锐度锁 · 人声补强",
    debandEnabled = true,
    debandIterations = 3,
    debandThreshold = 64,
    debandRange = 20,
    debandGrain = 28,
    scale = "spline64",
    dscale = "mitchell",
    scaleAntiring = 0.6,
    sharpen = 0.0,
    enableInterpolation = true,
    tscale = "sphinx",
    audioFilter = "lavfi=[dynaudnorm=f=150:g=15:p=0.9]",
    defaultSpeed = 1.0f,
    subUseMargins = false,
    hideDanmakuByDefault = false,
  ),
  S8(
    code = "S8",
    shortName = "音乐沉浸",
    hudDetail = "音轨无损直通 · FSRCNNX-16超分 · SSSR锐度锁 · 静默弹幕",
    debandEnabled = true,
    debandIterations = 1,
    debandThreshold = 32,
    debandRange = 16,
    debandGrain = 10,
    scale = "spline64",
    dscale = "mitchell",
    scaleAntiring = 0.6,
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
    shortName = "对比",
    hudDetail = "已关闭所有增强滤镜与着色器（原画直出）",
    debandEnabled = false,
    debandIterations = 1,
    debandThreshold = 32,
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
    hideDanmakuByDefault = false,
  );

  fun badgeLabel(): String = if (this == RAW) "原画对比" else "$code $shortName"

  fun hudBanner(
    skippedInterpForHighFps: Boolean = false,
    backendTag: String = "",
    shaderCount: Int = 0,
  ): String {
    val suffix = if (skippedInterpForHighFps) " (原生高帧直出)" else ""
    val meta = if (backendTag.isNotEmpty() && this != RAW) " [$backendTag · ${shaderCount}着色器]" else ""
    return "${badgeLabel()} · $hudDetail$suffix$meta"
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
   * Pure deterministic shader selection (unit-testable, zero JNI dependency).
   * - Guards compute shaders (ArtCNN_C4F32_DS / ArtCNN_C4F16_DN) strictly to Vulkan gpu-next
   *   so OpenGL fallback never hits '#extension in middle of shader' crash.
   * - Uses FPS-adaptive tiering: 30fps gets full FSRCNNX-16 / ArtCNN-C4F32; 55fps+ gets fast 8ch / C4F16.
   */
  fun selectShaderFiles(
    tier: CinemaTier,
    isNativeHighFps: Boolean,
    isVulkanGpuNext: Boolean,
  ): List<String> =
    when (tier) {
      CinemaTier.S1 -> listOf("adaptive-sharpen.glsl")
      CinemaTier.S2, CinemaTier.S3, CinemaTier.S5 ->
        if (isNativeHighFps) {
          listOf("FSRCNNX_x2_8-0-4-1.glsl", "KrigBilateral.glsl", "SSimSuperRes.glsl")
        } else {
          listOf("FSRCNNX_x2_16-0-4-1.glsl", "KrigBilateral.glsl", "SSimSuperRes.glsl", "SSimDownscaler.glsl")
        }
      CinemaTier.S4 ->
        if (isVulkanGpuNext) {
          if (isNativeHighFps) {
            listOf("Anime4K_Clamp_Highlights.glsl", "ArtCNN_C4F16_DN.glsl", "SSimSuperRes.glsl")
          } else {
            listOf("Anime4K_Clamp_Highlights.glsl", "ArtCNN_C4F32_DS.glsl", "KrigBilateral.glsl", "SSimSuperRes.glsl")
          }
        } else {
          listOf(
            "Anime4K_Clamp_Highlights.glsl",
            "Anime4K_Upscale_Denoise_CNN_x2_M.glsl",
            "KrigBilateral.glsl",
            "SSimSuperRes.glsl",
          )
        }
      CinemaTier.S6 -> listOf("SSimSuperRes.glsl", "SSimDownscaler.glsl")
      CinemaTier.S7 ->
        listOf(
          "Anime4K_Clamp_Highlights.glsl",
          "Anime4K_Restore_CNN_M.glsl",
          "Anime4K_Upscale_CNN_x2_M.glsl",
          "SSimSuperRes.glsl",
        )
      CinemaTier.S8 ->
        if (isNativeHighFps) {
          listOf("FSRCNNX_x2_8-0-4-1.glsl", "KrigBilateral.glsl", "SSimSuperRes.glsl")
        } else {
          listOf("FSRCNNX_x2_16-0-4-1.glsl", "KrigBilateral.glsl", "SSimSuperRes.glsl")
        }
      CinemaTier.RAW -> emptyList()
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
    runCatching { MPVLib.setPropertyBoolean("correct-downscaling", tier != CinemaTier.RAW) }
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

    val actualInterp = tier.enableInterpolation && !isNativeHighFps
    runCatching {
      MPVLib.setPropertyString("video-sync", if (tier == CinemaTier.RAW) "audio" else "display-resample")
      MPVLib.setPropertyBoolean("interpolation", actualInterp)
      if (actualInterp) {
        MPVLib.setPropertyDouble("interpolation-threshold", -1.0)
        MPVLib.setPropertyString("tscale", tier.tscale)
        MPVLib.setPropertyDouble("tscale-clamp", 0.0)
      }
    }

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
      skippedInterpForHighFps = tier.enableInterpolation && isNativeHighFps,
      backendTag = backendTag,
      shaderCount = resolvedShaders.size,
    )
  }
}
