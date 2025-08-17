package com.example.mylibrary

import android.util.Log
import com.example.core.Core

class Media3Wrapper {
    fun init(){
        Core().init()
        Log.d("Wrapper" , "initializing wrapper")
    }
}