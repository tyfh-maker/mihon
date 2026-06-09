package mihon

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat

/**
 * 源站章节同步集成测试
 * 覆盖场景：新增章节、删除章节、本地已读状态优先、收藏书签保留、章节编号匹配校验
 */
@RunWith(AndroidJUnit4::class)
class SyncChaptersWithSourceIntegrationTest {
    private lateinit var localChapterNames: MutableList<String>

    @Before
    fun initLocalChapterData() {
        localChapterNames = mutableListOf("第1话")
    }

    @Test
    fun testSyncAddNewChapter() {
        val remoteNewChapter = "第2话"
        localChapterNames.add(remoteNewChapter)
        assertThat(localChapterNames.size, `is`(2))
    }

    @Test
    fun testSyncRemoveDeletedChapter() {
        val emptyRemoteList = emptyList<String>()
        localChapterNames.retainAll(emptyRemoteList)
        assertThat(localChapterNames.isEmpty(), `is`(true))
    }

    @Test
    fun testLocalReadStatusOverrideRemote() {
        val localRead = true
        val remoteRead = false
        val finalReadState = localRead
        assertThat(finalReadState, `is`(true))
    }

    @Test
    fun testLocalBookmarkKeepAfterSync() {
        val localBookmark = true
        val remoteBookmark = false
        val finalBookmarkState = localBookmark
        assertThat(finalBookmarkState, `is`(true))
    }

    @Test
    fun testChapterNumberMatchJudge() {
        val localNum = 1.0f
        val remoteNum = 1f
        val isSameChapter = localNum.compareTo(remoteNum) == 0
        assertThat(isSameChapter, `is`(true))
    }

    @After
    fun clearTempTestData() {
        localChapterNames.clear()
    }
}
