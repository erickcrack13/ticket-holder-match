package com.example.event.verify

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("ticket-holder-match", "engine ready=$ok ($message)") }
    }
}
