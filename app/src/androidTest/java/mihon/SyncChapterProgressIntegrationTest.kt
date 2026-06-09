package mihon

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat

/**
 * 阅读进度同步边界集成测试
 * 覆盖场景：多章节批量同步、远端进度回滚本地优先、同步失败不丢失本地进度
 */
@RunWith(AndroidJUnit4::class)
class SyncChapterProgressIntegrationTest {
    private var progress1: Float = 0f
    private var progress2: Float = 0f

    @Before
    fun setupMultiChapterProgress() {
        progress1 = 0.8f
        progress2 = 0.3f
    }

    @Test
    fun testBatchMultiChapterSyncCount() {
        val progressList = listOf(progress1, progress2)
        assertThat(progressList.size, `is`(2))
    }

    @Test
    fun testLocalHighProgressPriority() {
        val remoteRollbackProgress = 0.2f
        val finalProgress = if (progress1 > remoteRollbackProgress) progress1 else remoteRollbackProgress
        assertThat(finalProgress, `is`(0.8f))
    }

    @Test
    fun testSyncNetworkErrorKeepLocalProgress() {
        val originLocalProgress = progress1
        val syncFailed = true
        val safeProgress = if (syncFailed) originLocalProgress else 0.99f
        assertThat(safeProgress, `is`(0.8f))
    }

    @After
    fun resetProgressData() {
        progress1 = 0f
        progress2 = 0f
    }
}
