package app.longwave.ui

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalTime
import java.util.Locale

class TimeFormatTest {
    private val afternoon = LocalTime.of(14, 15)
    private val morning = LocalTime.of(7, 5)

    @Test fun twentyFourHourSettingWinsOverUsLocale() {
        assertEquals("14:15", formatAlarmTime(afternoon, is24Hour = true, Locale.US))
        assertEquals("07:05", formatAlarmTime(morning, is24Hour = true, Locale.US))
    }

    @Test fun twelveHourSettingInUsLocale() {
        assertEquals("2:15\u202fPM", formatAlarmTime(afternoon, is24Hour = false, Locale.US)
            .replace(' ', '\u202f'))
    }

    @Test fun twelveHourSettingWinsOverTwentyFourHourLocale() {
        val s = formatAlarmTime(afternoon, is24Hour = false, Locale.GERMANY)
        assert(s.startsWith("2:15")) { "expected 12-hour time, got $s" }
    }
}
