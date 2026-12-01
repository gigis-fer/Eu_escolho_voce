package com.sortenoprato.app.ui.componentes


import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.StrokeCap

// Pontos da borda de baixo da onda (largura 393, altura 212)
private val pontosDaOnda = listOf(
    0f to 138f,
    32f to 109f,
    84f to 143f,
    136f to 93f,
    214f to 203f,
    276f to 141f,
    321f to 173f,
    368f to 143f,
    393f to 175f,
)

// x e y são o CENTRO de cada granulado, nas medidas do Figma (393 x 212)
private data class Granulo(val x: Float, val y: Float, val angulo: Float, val cor: Int)

private val granulado = listOf(
    Granulo(14f, 98f, 0f, 5),     Granulo(16f, 14f, 125f, 3),
    Granulo(40f, 62f, 50f, 1),    Granulo(51f, 93f, 120f, 2),
    Granulo(56f, 16f, 10f, 4),    Granulo(73f, 53f, 120f, 0),
    Granulo(91f, 117f, 5f, 3),    Granulo(108f, 26f, 65f, 2),
    Granulo(116f, 77f, 45f, 4),   Granulo(142f, 40f, 120f, 1),
    Granulo(173f, 24f, 0f, 0),    Granulo(176f, 69f, 45f, 5),
    Granulo(188f, 121f, 120f, 2), Granulo(200f, 166f, 160f, 0),
    Granulo(207f, 32f, 95f, 4),   Granulo(208f, 93f, 85f, 1),
    Granulo(228f, 128f, 30f, 5),  Granulo(245f, 75f, 135f, 3),
    Granulo(264f, 29f, 50f, 5),   Granulo(264f, 114f, 100f, 0),
    Granulo(290f, 81f, 40f, 2),   Granulo(296f, 126f, 0f, 3),
    Granulo(320f, 99f, 145f, 4),  Granulo(321f, 29f, 90f, 1),
    Granulo(330f, 135f, 35f, 0),  Granulo(343f, 55f, 35f, 3),
    Granulo(359f, 113f, 75f, 1),  Granulo(369f, 22f, 125f, 5),
    Granulo(378f, 71f, 0f, 2),
)

private val coresGranulado = listOf(
    Color(0xFFFF8A3D), Color(0xFFFFD23F), Color(0xFF4F8BFF),
    Color(0xFF7BC74D), Color(0xFFFF4FA3), Color(0xFFFFFFFF),
)

@Composable
fun Ondas(
    modifier: Modifier = Modifier,
    cor: Color = Color(0xFFFF5A6E),
    comGranulado: Boolean = true,
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(393f / 212f)   // mantém a proporção do Figma em qualquer tela
    ) {
        val e = size.width / 393f       // escala: converte "pixels do Figma" para a tela

        val forma = Path().apply {
            moveTo(0f, 0f)
            lineTo(0f, pontosDaOnda.first().second * e)

            for (i in 0 until pontosDaOnda.size - 1) {
                val (x0, y0) = pontosDaOnda[i]
                val (x1, y1) = pontosDaOnda[i + 1]
                val meio = (x1 - x0) / 2f
                cubicTo(
                    (x0 + meio) * e, y0 * e,   // controle 1: sai na horizontal
                    (x1 - meio) * e, y1 * e,   // controle 2: chega na horizontal
                    x1 * e, y1 * e,
                )
            }

            lineTo(size.width, 0f)
            close()
        }

        // sombra suave embaixo
        translate(top = 5f * e) { drawPath(forma, Color(0x30000000)) }
        drawPath(forma, cor)

        if (comGranulado) {
            val meio = Offset(4f * e, 0f)   // metade do traço, sem as pontas
            val espessura = 5.5f * e

            granulado.forEach { g ->
                val centro = Offset(g.x * e, g.y * e)

                fun traco(corTraco: Color, descer: Float) = translate(top = descer) {
                    rotate(degrees = g.angulo, pivot = centro) {
                        drawLine(corTraco, centro - meio, centro + meio, espessura, StrokeCap.Round)
                    }
                }

                traco(Color(0x30000000), 1.5f * e)    // sombra
                traco(coresGranulado[g.cor], 0f)
            }
        }
    }
}
