package com.kbminisplit.ui.util

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class FormattingUtilsTest {

    @Test
    fun `formatKg formats whole numbers without decimals`() {
        assertThat(formatKg(0.0)).isEqualTo("0")
        assertThat(formatKg(60.0)).isEqualTo("60")
    }

    @Test
    fun `formatKg preserves tenths and quarter-kg micro-plates`() {
        assertThat(formatKg(62.5)).isEqualTo("62.5")
        assertThat(formatKg(1.25)).isEqualTo("1.25")
        assertThat(formatKg(10.05)).isEqualTo("10.05")
    }

    @Test
    fun `formatKg rounds instead of truncating floating-point drift`() {
        assertThat(formatKg(2.2999999999999998)).isEqualTo("2.3")
        assertThat(formatKg(59.99999999999999)).isEqualTo("60")
    }

    @Test
    fun `formatElapsed renders zero`() {
        assertThat(formatElapsed(0)).isEqualTo("0:00")
    }

    @Test
    fun `formatElapsed pads seconds under ten`() {
        assertThat(formatElapsed(725)).isEqualTo("12:05")
    }

    @Test
    fun `formatElapsed renders sub-minute values`() {
        assertThat(formatElapsed(47)).isEqualTo("0:47")
    }

    @Test
    fun `formatElapsed rolls seconds into minutes`() {
        assertThat(formatElapsed(89)).isEqualTo("1:29")
        assertThat(formatElapsed(90)).isEqualTo("1:30")
        assertThat(formatElapsed(180)).isEqualTo("3:00")
    }

    @Test
    fun `formatElapsed clamps negative input`() {
        assertThat(formatElapsed(-5)).isEqualTo("0:00")
    }
}
