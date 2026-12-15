package org.tdgs.ph.ui

import org.tdgs.ph.R
import org.tdgs.ph.Str

/**
 * Texts that the hub sends as keys or fixed phrases. Known values map to string resources;
 * unknown values fall back to the original text so a newer hub never shows an empty label.
 */
object ServerText {
    private val components = mapOf(
        "hrv" to R.string.component_hrv, "resting_hr" to R.string.component_resting_hr,
        "sleep" to R.string.component_sleep, "training_load" to R.string.component_training_load,
    )
    private val hrvStatuses = mapOf(
        "balanced" to R.string.hrv_balanced, "unbalanced_low" to R.string.hrv_unbalanced_low,
        "unbalanced_high" to R.string.hrv_unbalanced_high, "low" to R.string.hrv_low,
        "insufficient" to R.string.hrv_insufficient, "baseline_building" to R.string.hrv_baseline_building,
    )

    private val briefingPages = mapOf(
        "today" to R.string.tab_today, "sleep" to R.string.tile_sleep, "recovery" to R.string.metric_recovery,
        "training" to R.string.today_training, "patterns" to R.string.today_patterns, "more" to R.string.briefing_collection,
    )

    /** Heading of an AI briefing page. */
    fun briefingPage(key: String): String =
        briefingPages[key]?.let { Str.get(it) } ?: key.replaceFirstChar { it.uppercase() }

    /** Name of a readiness or sleep component. */
    fun component(key: String): String = components[key]?.let { Str.get(it) } ?: key.replace('_', ' ')

    /** HRV status word, or null for a status this app does not know. */
    fun hrvStatus(key: String): String? = hrvStatuses[key]?.let { Str.get(it) }
}
