package com.sortenoprato.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.sortenoprato.app.ui.AppNav
import com.sortenoprato.app.ui.screens.TelaSplash
import com.sortenoprato.app.ui.theme.Eu_escolho_vocêTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Eu_escolho_vocêTheme {
                var mostrarSplash by rememberSaveable { mutableStateOf(true) }

                if (mostrarSplash) {
                    TelaSplash(aoTerminar = { mostrarSplash = false })
                } else {
                    AppNav()
                }
            }
        }
    }
}
