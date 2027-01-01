package com.andrerinas.openheadunit.connection.wifi.direct

import android.os.Build
import com.andrerinas.openheadunit.connection.wifi.FiveGhzChannelPolicy
import com.andrerinas.openheadunit.utils.SystemProperties

/** Q exposes the named group API even when the vendor only implements supplicant 1.0. */
internal object LegacyGroupPolicy {
    fun useFrameworkGroup(band: P2pBandPreference, channel: Int): Boolean {
        if (Build.VERSION.SDK_INT != Build.VERSION_CODES.Q) return false
        // Older images predate the capability flag. Only match the known legacy Q stack.
        val legacy = SystemProperties.get("ro.librehu.p2p_legacy", "").ifEmpty {
            if (SystemProperties.get("ro.librehu.soc", "") == "ac8227l")
                SystemProperties.get("ro.librehu.wifi_supplicant_after_iface", "") else ""
        }
        return automatic(legacy == "true", band, channel)
    }

    fun automatic(legacy: Boolean, band: P2pBandPreference, channel: Int): Boolean =
        legacy && band == P2pBandPreference.AUTO && channel == FiveGhzChannelPolicy.AUTOMATIC

    fun stationMode(mode: StationStandDownMode, frameworkGroup: Boolean): StationStandDownMode =
        if (frameworkGroup && mode == StationStandDownMode.AUTO) StationStandDownMode.NEVER else mode
}
