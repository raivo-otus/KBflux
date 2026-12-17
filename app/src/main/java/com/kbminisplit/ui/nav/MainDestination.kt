package com.kbminisplit.ui.nav

import androidx.annotation.DrawableRes
import com.kbminisplit.R

sealed class MainDestination(
    val route: String,
    @param:DrawableRes val iconRes: Int,
    val label: String,
) {
    data object Tracker : MainDestination("tracker", R.drawable.ic_track_changes, "Tracker")
    data object Log : MainDestination("log", R.drawable.ic_history, "Log")
    data object Program : MainDestination("program", R.drawable.ic_tune, "Program")

    companion object {
        val all = listOf(Tracker, Log, Program)
    }
}
