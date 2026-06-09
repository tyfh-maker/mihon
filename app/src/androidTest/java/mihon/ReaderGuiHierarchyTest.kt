package mihon

import androidx.test.ext.junit.runners.AndroidJUnit4
import android.graphics.Rect
import android.view.View
import org.hamcrest.Description
import org.hamcrest.TypeSafeMatcher
import org.junit.Test
import org.junit.runner.RunWith

/**
 * 阅读器视图基础规则测试
 * 测试场景：控件有效点击区域校验、隐藏视图状态识别
 */
@RunWith(AndroidJUnit4::class)
class ReaderGuiHierarchyTest {

    @Test
    fun testViewHasValidClickArea() {
        val mockView = View(null)
        // 修复：移除Java方法不支持的命名参数，顺序传参
        mockView.layout(0, 0, 120, 200)
        val visibleRect = Rect()
        mockView.getGlobalVisibleRect(visibleRect)
        assert(visibleRect.width() > 0 && visibleRect.height() > 0)
    }

    @Test
    fun testViewGoneStateRecognition() {
        val mockView = View(null)
        mockView.visibility = View.GONE
        assert(mockView.visibility == View.GONE)
    }

    private fun getValidBoundsMatcher(): TypeSafeMatcher<View> {
        return object : TypeSafeMatcher<View>() {
            override fun matchesSafely(view: View): Boolean {
                val rect = Rect()
                view.getGlobalVisibleRect(rect)
                return rect.width() > 0 && rect.height() > 0
            }
            override fun describeTo(desc: Description) {
                desc.appendText("视图存在可交互可视区域")
            }
        }
    }
}
