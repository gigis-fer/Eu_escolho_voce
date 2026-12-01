package com.sortenoprato.app.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sortenoprato.app.R
import com.sortenoprato.app.ui.componentes.Ondas
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val FundoSplash = Color(0xFFFFF6E5)
private val CoralSplash = Color(0xFFFF5D72)
private val MarromSplash = Color(0xFF522913)

// Fontes do Figma (arquivos em app/src/main/res/font)
private val FredokaOne = FontFamily(Font(R.font.fredoka_bold))
private val Baloo = FontFamily(Font(R.font.baloo2_bold))

/** Tela de abertura: as ondas entram, o nome "pula" e depois o app continua. */
@Composable
fun TelaSplash(aoTerminar: () -> Unit) {
    val naPrevia = LocalInspectionMode.current   // no Preview já começa pronta
    val inicio = if (naPrevia) 1f else 0f
    val ondas = remember { Animatable(inicio) }
    val titulo = remember { Animatable(inicio) }
    val terminar by rememberUpdatedState(aoTerminar)

    LaunchedEffect(Unit) {
        launch { ondas.animateTo(1f, tween(700, easing = FastOutSlowInEasing)) }
        delay(350)
        titulo.animateTo(
            1f,
            spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        )
        delay(1200)          // tempo parado na tela
        terminar()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FundoSplash),
    ) {
        // Onda de cima, com granulado
        Ondas(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .graphicsLayer { translationY = (ondas.value - 1f) * size.height },
        )

        // Onda de baixo: a mesma, de cabeça para baixo
        Ondas(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .graphicsLayer { translationY = (1f - ondas.value) * size.height }
                .rotate(180f),
            comGranulado = false,
        )

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 32.dp)
                .graphicsLayer {
                    scaleX = titulo.value
                    scaleY = titulo.value
                    alpha = titulo.value.coerceIn(0f, 1f)
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = "Sorte no\nPrato",
                fontFamily = FredokaOne,
                fontSize = 56.sp,
                lineHeight = 62.sp,
                color = CoralSplash,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Sua próxima receita começa aqui",
                fontFamily = Baloo,
                fontSize = 20.sp,
                color = MarromSplash,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Preview(showBackground = true, heightDp = 852, widthDp = 393)
@Composable
private fun TelaSplashPreview() {
    TelaSplash(aoTerminar = {})
}