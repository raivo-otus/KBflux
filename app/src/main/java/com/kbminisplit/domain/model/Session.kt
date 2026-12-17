package com.kbminisplit.domain.model

import java.time.LocalDate

/** Minimal header fields shared by full [Session]s and lightweight [SessionSummary] rows. */
interface SessionRecord {
    val date: LocalDate
    val dayKey: String
    val feedback: Feedback
}

/**
 * Header-only projection of a logged session (no sets loaded). Used for calendar
 * rendering, day turnover, rotation counts, and rest-week tracking without
 * querying or sorting every historical [SetEntry].
 */
data class SessionSummary(
    override val date: LocalDate,
    override val dayKey: String,
    override val feedback: Feedback,
) : SessionRecord

data class Session(
    override val date: LocalDate,
    /**
     * The [ProgramDay.key] this session was logged against. Free text rather than
     * an id so history survives a day being renamed, reordered or deleted.
     */
    override val dayKey: String,
    override val feedback: Feedback,
    /**
     * Weight of the day's first ladder circuit at commit time, kept as a snapshot
     * for the Log. Zero when the day had no circuit group.
     */
    val circuitWeightKg: Double,
    val sets: List<SetEntry>,
    /**
     * Bodyweight snapshot at commit time, mirroring [circuitWeightKg]. Null for
     * sessions logged before bodyweight tracking (or when never entered). Used to
     * derive effective load for assisted movements without re-joining history.
     */
    val bodyweightKg: Double? = null,
) : SessionRecord {
    fun toSummary(): SessionSummary = SessionSummary(date = date, dayKey = dayKey, feedback = feedback)
}
