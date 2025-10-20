package com.example.MyApp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class NotepadModelView {
//    public var displayText by mutableStateOf("")
    public var italic by mutableStateOf(false)
    public var bold by mutableStateOf(false)
    public var fontSize by mutableIntStateOf(12)


    fun changeItalic(){
        italic = !italic
    }
    fun changeBold(){
        bold = !bold
    }
    fun changeNormal(){
        italic = false
        bold = false
    }
    fun fontSizeUp(){
        fontSize += 2
    }
    fun fontSizeDown(){
        fontSize -= 2
    }
}