package app.marlboroadvance.mpvex.domain.cinema

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BiliCinemaProfileTest {
  @Test
  fun detectTier_extractsTagFromFilename() {
    assertEquals(CinemaTier.S3, BiliCinemaProfile.detectTier("[S3] 极客湾_test.mp4", null))
    assertEquals(CinemaTier.S4, BiliCinemaProfile.detectTier("[S4] 泛式_test.mp4", null))
    assertEquals(null, BiliCinemaProfile.detectTier("ordinary_video.mp4", null))
  }

  @Test
  fun selectShaderFiles_usesArtCnnOnlyOnVulkanGpuNext() {
    val vk30 = BiliCinemaProfile.selectShaderFiles(CinemaTier.S4, isNativeHighFps = false, isVulkanGpuNext = true)
    assertTrue(vk30.contains("ArtCNN_C4F32_DS.glsl"))
    assertTrue(vk30.contains("SSimSuperRes.glsl"))

    val vk60 = BiliCinemaProfile.selectShaderFiles(CinemaTier.S4, isNativeHighFps = true, isVulkanGpuNext = true)
    assertTrue(vk60.contains("ArtCNN_C4F16_DN.glsl"))

    val glFallback = BiliCinemaProfile.selectShaderFiles(CinemaTier.S4, isNativeHighFps = false, isVulkanGpuNext = false)
    assertFalse(glFallback.any { it.contains("ArtCNN") })
    assertTrue(glFallback.contains("Anime4K_Upscale_Denoise_CNN_x2_M.glsl"))
  }

  @Test
  fun selectShaderFiles_adaptsFsrcnnxToFrameRate() {
    val s3_30 = BiliCinemaProfile.selectShaderFiles(CinemaTier.S3, isNativeHighFps = false, isVulkanGpuNext = true)
    assertTrue(s3_30.contains("FSRCNNX_x2_16-0-4-1.glsl"))
    assertTrue(s3_30.contains("SSimSuperRes.glsl"))

    val s3_60 = BiliCinemaProfile.selectShaderFiles(CinemaTier.S3, isNativeHighFps = true, isVulkanGpuNext = true)
    assertTrue(s3_60.contains("FSRCNNX_x2_8-0-4-1.glsl"))
    assertFalse(s3_60.contains("FSRCNNX_x2_16-0-4-1.glsl"))
  }

  @Test
  fun selectShaderFiles_rawIsEmpty() {
    assertTrue(BiliCinemaProfile.selectShaderFiles(CinemaTier.RAW, isNativeHighFps = false, isVulkanGpuNext = true).isEmpty())
  }
}
