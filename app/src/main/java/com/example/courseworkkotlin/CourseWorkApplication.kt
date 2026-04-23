package com.example.courseworkkotlin

import android.app.Application
import com.example.courseworkkotlin.di.AppContainer

class CourseWorkApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer()
    }
}
