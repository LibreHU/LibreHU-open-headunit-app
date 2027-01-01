package com.andrerinas.openheadunit.connection.wifi.direct

import org.junit.Assert.assertEquals
import org.junit.Test

class LegacyGroupPolicyTest {
    @Test
    fun onlyAutomaticOnLegacyUsesFrameworkGroup() {
        for (legacy in listOf(true, false)) for (band in P2pBandPreference.values()) for (channel in listOf(0, 36)) {
            assertEquals(
                legacy && band == P2pBandPreference.AUTO && channel == 0,
                LegacyGroupPolicy.automatic(legacy, band, channel)
            )
        }
    }

    @Test
    fun stationOverrideIsRespected() {
        for (mode in StationStandDownMode.values()) {
            assertEquals(mode, LegacyGroupPolicy.stationMode(mode, false))
            assertEquals(
                if (mode == StationStandDownMode.AUTO) StationStandDownMode.NEVER else mode,
                LegacyGroupPolicy.stationMode(mode, true)
            )
        }
    }
}
