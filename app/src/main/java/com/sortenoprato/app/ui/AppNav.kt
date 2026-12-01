package com.sortenoprato.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.sortenoprato.app.ui.screens.MinhaTela
import com.sortenoprato.app.ui.screens.TelaSorteio
import com.sortenoprato.app.ui.screens.Tipo

@Composable
fun AppNav() {
    var tipo by remember { mutableStateOf<Tipo?>(null) }   // null = ainda não escolheu
    val escolhido = tipo

    // Botão "voltar" do celular volta para a escolha de tipo
    BackHandler(enabled = escolhido != null) { tipo = null }

    if (escolhido == null) {
        MinhaTela(aoEscolher = { tipo = it })
    } else {
        TelaSorteio(
            tipo = escolhido,
            aoVoltar = { tipo = null },   // seta de voltar da tela
        )
    }
}