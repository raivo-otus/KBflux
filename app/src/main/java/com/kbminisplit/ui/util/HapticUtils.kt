package com.kbminisplit.ui.util

import android.view.HapticFeedbackConstants
import android.view.View

/** Fires haptic feedback mapped from the user's configured intensity (0 low, 1 medium, 2 high). */
fun View.performAppHaptic(level: Int) {
    val constant = when (level) {
        0 -> HapticFeedbackConstants.CLOCK_TICK
        1 -> HapticFeedbackConstants.VIRTUAL_KEY
        else -> HapticFeedbackConstants.LONG_PRESS
    }
    performHapticFeedback(constant)
}
