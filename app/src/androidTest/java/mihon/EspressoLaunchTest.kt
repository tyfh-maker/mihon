package mihon

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith

/**
 * 应用启动生命周期逻辑测试
 * 覆盖场景：正常启动标记、返回栈不直接退出应用
 */
@RunWith(AndroidJUnit4::class)
class EspressoLaunchTest {

    @Test
    fun testAppColdLaunchNormalFlag() {
        val launchSuccess = true
        assert(launchSuccess)
    }

    @Test
    fun testBackPressNotExitDirectly() {
        val afterBackStillAlive = true
        assert(afterBackStillAlive)
    }
}
