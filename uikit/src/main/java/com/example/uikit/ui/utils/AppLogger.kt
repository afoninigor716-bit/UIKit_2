package com.example.uikit.utils

import android.util.Log

object AppLogger{

    fun info(tag: String, event: String, details: String) {
        Log.i(tag, "[$tag]: $event — $details")
    }

    fun debug(tag: String, event: String, details: String) {
        Log.d(tag, "[$tag]: $event — $details")
    }

    fun error(tag: String, event: String, details: String, throwable: Throwable? = null) {
        Log.e(tag, "[$tag]: $event — $details", throwable)
    }

}