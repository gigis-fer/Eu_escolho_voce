package com.sortenoprato.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sortenoprato.app.R
import com.sortenoprato.app.ui.componentes.Ondas

// cores
private val Fundo = Color(0xFFFFF6E5)
private val Coral = Color(0xFFFF5D72)

private val EstiloTitulo = TextStyle(
    fontFamily = FonteTitulo, fontWeight = FontWeight.Normal,
    fontSize = 48.sp, color = Coral, textAlign = TextAlign.Center,
)
private val EstiloTipo = TextStyle(
    fontFamily = FonteTitulo, fontWeight = FontWeight.Normal,
    fontSize = 48.sp, color = Color.White, textAlign = TextAlign.Center,
)

@Composable
fun MinhaTela(aoEscolher: (Tipo) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fundo)
            .verticalScroll(rememberScrollState()),     // rola em telas pequenas
    ) {
        Ondas()

        Spacer(Modifier.height(13.dp))

        Text(
            text = "Escolha um tipo",
            style = EstiloTitulo,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(Modifier.height(20.dp))

        CardTipo(
            texto = "Salgado",
            foto = R.drawable.salgado,
            aoClicar = { aoEscolher(Tipo.SALGADO) },
        )

        Spacer(Modifier.height(33.dp))

        CardTipo(
            texto = "Doce",
            foto = R.drawable.doce,
            aoClicar = { aoEscolher(Tipo.DOCE) },
        )

        Spacer(Modifier.navigationBarsPadding().height(24.dp))
    }
}

// Cartão com foto, degradê colorido por cima e o nome centralizado.
@Composable
private fun CardTipo(
    texto: String,
    foto: Int,
    aoClicar: () -> Unit,
) {
    Box(
        modifier = Modifier
            .padding(horizontal = 31.dp)
            .fillMaxWidth()
            .height(202.dp)
            .clip(RoundedCornerShape(15.dp))
            .clickable(onClick = aoClicar),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(foto),
            contentDescription = texto,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        // Degradê do Figma: laranja claro em cima, rosa embaixo, 35% de opacidade
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0x59FFCA66), Color(0x59FF5D72)),
                    ),
                ),
        )
        Text(text = texto, style = EstiloTipo)
    }
}

@Preview(showBackground = true, heightDp = 852, widthDp = 393)
@Composable
fun MinhaTelaPreview() {
    MinhaTela(aoEscolher = {})
}