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
  fun selectShaderFiles_s2IsZeroShaderCleanScale() {
    val s2 = BiliCinemaProfile.selectShaderFiles(CinemaTier.S2, isNativeHighFps = false, isVulkanGpuNext = true)
    assertTrue(s2.isEmpty())
    assertFalse(CinemaTier.S2.debandEnabled)
  }

  @Test
  fun selectShaderFiles_keepsMobileLightweightMaxTwoShaders() {
    for (tier in CinemaTier.entries) {
      val chain = BiliCinemaProfile.selectShaderFiles(tier, isNativeHighFps = false, isVulkanGpuNext = true)
      assertTrue("Tier $tier exceeded 2 shaders: $chain", chain.size <= 2)
      assertFalse(chain.any { it.contains("16-0-4-1") || it.contains("ArtCNN") || it.contains("SSim") })
      assertFalse("Interpolation must stay disabled on mobile for $tier", tier.enableInterpolation)
      assertTrue("Danmaku/sub must be hidden by default for $tier", tier.hideDanmakuByDefault)
    }
  }

  @Test
  fun selectShaderFiles_highFpsSkipsUpscalers() {
    assertTrue(BiliCinemaProfile.selectShaderFiles(CinemaTier.S3, isNativeHighFps = true, isVulkanGpuNext = true).isEmpty())
    assertTrue(BiliCinemaProfile.selectShaderFiles(CinemaTier.S4, isNativeHighFps = true, isVulkanGpuNext = true).isEmpty())
  }
}
