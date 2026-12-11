package com.gian.perpustakaanmini_modul5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.gian.perpustakaanmini_modul5.navigation.LibraryApp
import com.gian.perpustakaanmini_modul5.ui.theme.PerpustakaanMiniTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PerpustakaanMiniTheme {
                LibraryApp()
            }
        }
    }
}
