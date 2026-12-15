package org.tdgs.ph

import android.content.Context
import androidx.annotation.PluralsRes
import androidx.annotation.StringRes

/** String lookup for code that has no Compose or Context at hand (formatters, widget, notifications). */
object Str {
    private lateinit var app: Context

    fun init(context: Context) {
        app = context.applicationContext
    }

    fun get(@StringRes id: Int, vararg args: Any): String = app.getString(id, *args)

    fun plural(@PluralsRes id: Int, count: Int, vararg args: Any): String =
        app.resources.getQuantityString(id, count, *args)
}
