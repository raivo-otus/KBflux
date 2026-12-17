package com.kbminisplit.ui.util

import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToLong

/**
 * Shared formatting for KG values. Rounds to up to two decimal places and strips
 * trailing zeros, so whole numbers render as `"60"`, halves as `"62.5"`, and
 * fractional micro-plates as `"1.25"` without float truncation drift.
 */
fun formatKg(value: Double): String {
    val scaled = (value * 100.0).roundToLong()
    val sign = if (scaled < 0L) "-" else ""
    val absScaled = abs(scaled)
    val whole = absScaled / 100L
    val frac = absScaled % 100L
    return when {
        frac == 0L -> "$sign$whole"
        frac % 10L == 0L -> "$sign$whole.${frac / 10L}"
        else -> "%s%d.%02d".format(Locale.US, sign, whole, frac)
    }
}

/**
 * Elapsed time as `m:ss` (`0:47`, `1:30`, `12:05`). Minutes are uncapped;
 * negative input clamps to `0:00`.
 */
fun formatElapsed(totalSeconds: Long): String {
    val clamped = totalSeconds.coerceAtLeast(0)
    val minutes = clamped / 60
    val seconds = clamped % 60
    return "%d:%02d".format(Locale.US, minutes, seconds)
}
