package com.andrerinas.openheadunit.aap

import com.andrerinas.openheadunit.contract.NavigationUpdateIntent
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class NavigationUpdatePermissionTest {

    // LibreHU fork: the fork declares its own ${applicationId}.permission.NAVIGATION_UPDATE (signature, LibreHU key)
    // and not Open Headunit's NavigationUpdateIntent.BROADCAST_PERMISSION: two apps declaring one permission with
    // different keys cannot be installed together (see AndroidManifest.xml). AapNavigationHelper guards its
    // broadcast with the same name.
    @Test
    fun manifestDeclaresExactBroadcastPermissionString() {
        val candidates = listOf(
            File("src/main/AndroidManifest.xml"),
            File("app/src/main/AndroidManifest.xml"),
        )
        val manifest = candidates.firstOrNull { it.isFile }
            ?: error("Could not locate AndroidManifest.xml from ${File(".").absolutePath}")
        val xml = manifest.readText()
        val permission = "\${applicationId}.permission.NAVIGATION_UPDATE"
        assertTrue(
            "AndroidManifest.xml must declare $permission",
            xml.contains("android:name=\"$permission\""),
        )
        assertFalse(
            "AndroidManifest.xml must not declare ${NavigationUpdateIntent.BROADCAST_PERMISSION}",
            xml.contains("""android:name="${NavigationUpdateIntent.BROADCAST_PERMISSION}""""),
        )
    }
}
