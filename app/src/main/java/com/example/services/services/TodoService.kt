package com.example.services.services

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder

//Services
//Background
//Foreground
//Bound
class TodoService : Service() {

    inner class TodoBinder : Binder() {
        fun getService() : TodoService {
            return  this@TodoService
        }

    }

    override fun onBind(intent: Intent?): IBinder {
        return TodoBinder()
    }

    override fun onCreate() {
        super.onCreate()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return super.onStartCommand(intent, flags, startId)
    }

}