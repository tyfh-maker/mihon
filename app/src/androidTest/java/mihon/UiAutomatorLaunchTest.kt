package mihon

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import android.content.Intent
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * 系统层级应用拉起自动化测试
 * 覆盖场景：桌面启动App、校验前台运行应用包名
 */
@RunWith(AndroidJUnit4::class)
class UiAutomatorLaunchTest {
    private lateinit var device: UiDevice
    private val appPackage = "eu.kanade.tachiyomi"

    @Before
    fun initDeviceEnv() {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        device.pressHome()
        // 等待桌面加载完成
        device.wait(Until.hasObject(By.pkg("com.android.launcher3")), 3000)
    }

    @Test
    fun testLaunchAppFromSystemHome() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val launchIntent: Intent? = context.packageManager.getLaunchIntentForPackage(appPackage)
        launchIntent?.let { context.startActivity(it) }
        // 等待应用前台启动
        val appForegroundReady = device.wait(Until.hasObject(By.pkg(appPackage).depth(0)), 5000)
        assert(appForegroundReady)
    }

    @Test
    fun testForegroundRunningPackageMatch() {
        val currentForegroundPkg = device.currentPackageName
        assert(currentForegroundPkg == appPackage)
    }
}
