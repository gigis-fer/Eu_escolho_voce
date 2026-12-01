package com.sortenoprato.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sortenoprato.app.ui.componentes.Ondas
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Cores
private val Fundo = Color(0xFFFFF6E5)
private val Coral = Color(0xFFFF5D72)
private val CartaoRosa = Color(0x66FF5D72)      // coral com 40% de opacidade
private val Marrom = Color(0xFF402626)
private val Creme = Color(0xFFFFFDDE)

// Fonte
private val EstiloTitulo = TextStyle(
    fontFamily = FonteTitulo, fontWeight = FontWeight.Normal,
    fontSize = 32.sp, color = Coral, textAlign = TextAlign.Center,
)
private val EstiloNome = TextStyle(
    fontFamily = FonteNome, fontWeight = FontWeight.Normal,
    fontSize = 28.sp, color = Marrom,
)
private val EstiloSecao = TextStyle(
    fontFamily = FonteNome, fontWeight = FontWeight.Normal,
    fontSize = 20.sp, color = Marrom,
)
private val EstiloTexto = TextStyle(
    fontFamily = FonteTexto, fontWeight = FontWeight.Normal,
    fontSize = 15.sp, color = Color.Black,
)
private val EstiloBotao = TextStyle(
    fontFamily = FonteTitulo, fontWeight = FontWeight.Normal,
    fontSize = 22.sp, color = Creme, textAlign = TextAlign.Center,
)
@Composable
fun TelaSorteio(
    tipo: Tipo,
    aoVoltar: () -> Unit = {},
) {
    val lista = remember(tipo) { comidas.filter { it.tipo == tipo } }

    var comida by remember { mutableStateOf<Comida?>(null) }
    var sorteando by remember { mutableStateOf(false) }
    val escopo = rememberCoroutineScope()

    fun sortear() {
        if (sorteando) return
        sorteando = true
        escopo.launch {
            repeat(12) {                 // roleta de fotos
                comida = lista.random()
                delay(80)
            }
            sorteando = false
        }
    }

    // A tela inteira cabe na altura do celular: não rola
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fundo),
    ) {
        Cabecalho(aoVoltar)

        Text(
            text = "Qual será sua próxima\nreceita?",
            style = EstiloTitulo,
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(Modifier.height(8.dp))

        val receita = comida

        if (receita != null && !sorteando) {
            // ═════════ Depois do sorteio: cartão com a receita ═════════
            Column(
                modifier = Modifier
                    .padding(horizontal = 34.dp)
                    .fillMaxWidth()
                    .weight(1f)                         // ocupa o espaço que sobra
                    .clip(RoundedCornerShape(20.dp))
                    .background(CartaoRosa)
                    .padding(start = 25.dp, end = 25.dp, top = 20.dp),
            ) {
                FotoDaComida(receita)

                Spacer(Modifier.height(2.dp))
                Text(text = receita.nome, style = EstiloNome)
                Spacer(Modifier.height(6.dp))

                // Só esta parte rola, dentro do cartão
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(start = 3.dp)
                        .verticalScroll(rememberScrollState()),
                ) {
                    agruparIngredientes(receita.ingredientes).forEach { (titulo, itens) ->
                        Text(text = titulo, style = EstiloSecao)
                        Spacer(Modifier.height(4.dp))
                        ListaComBolinhas(itens)
                        Spacer(Modifier.height(20.dp))
                    }

                    Text(text = "Modo de Preparo", style = EstiloSecao)
                    Spacer(Modifier.height(4.dp))
                    ListaComBolinhas(receita.preparo)

                    Spacer(Modifier.height(24.dp))
                }
            }

            // Botão fora do cartão, embaixo
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(top = 26.dp, bottom = 18.dp),
                contentAlignment = Alignment.Center,
            ) {
                BotaoPilula(texto = "Sortear Novamente", aoClicar = { sortear() })
            }
        } else {
            // ═════════ Antes / durante o sorteio ═════════
            Column(
                modifier = Modifier
                    .padding(horizontal = 34.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(CartaoRosa)
                    .padding(start = 25.dp, end = 25.dp, top = 20.dp, bottom = 24.dp),
            ) {
                FotoDaComida(comida)

                Spacer(Modifier.height(25.dp))

                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    BotaoSorteio(
                        texto = if (sorteando) "Sorteando…" else "Sorteie",
                        habilitado = !sorteando,
                        aoClicar = { sortear() },
                    )
                }
            }
        }
    }
}

/** Ondas mais baixas (o Figma corta o topo nesta tela) + seta de voltar. */
@Composable
private fun Cabecalho(aoVoltar: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(393f / 146f)
            .clipToBounds(),
    ) {
        Ondas(
            modifier = Modifier
                .wrapContentHeight(align = Alignment.Bottom, unbounded = true),
        )
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 3.dp, top = 68.dp)
                .size(48.dp)
                .clip(CircleShape)
                .clickable(onClick = aoVoltar),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Voltar",
                tint = Marrom,
                modifier = Modifier.size(24.dp),
            )
        }
    }
}

/** Foto da comida */
@Composable
private fun FotoDaComida(comida: Comida?) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(274f / 212f)
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFFC9DDF6)),
        contentAlignment = Alignment.Center,
    ) {
        if (comida != null) {
            Image(
                painter = painterResource(comida.foto),
                contentDescription = comida.nome,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
        } else {
            Text(text = "?", style = EstiloTitulo.copy(fontSize = 90.sp))
        }
    }
}

@Composable
private fun ListaComBolinhas(itens: List<String>) {
    itens.forEach { item ->
        Row(Modifier.padding(vertical = 2.dp)) {
            Text(text = "•", style = EstiloTexto, modifier = Modifier.width(22.dp))
            Text(text = item, style = EstiloTexto, modifier = Modifier.weight(1f))
        }
    }
}

/**
 * Separa os ingredientes em grupos pelo texto antes dos dois pontos.
 * "Recheio: 2 ovos" -> grupo "Recheio", item "2 ovos"
 * "2 ovos" (sem prefixo) -> grupo "Ingredientes"
 */
private fun agruparIngredientes(itens: List<String>): List<Pair<String, List<String>>> {
    val grupos = linkedMapOf<String, MutableList<String>>()
    itens.forEach { item ->
        val partes = item.split(": ", limit = 2)
        val titulo: String
        val texto: String
        if (partes.size == 2 && partes[0].length <= 25) {
            titulo = partes[0]
            texto = partes[1]
        } else {
            titulo = "Ingredientes"
            texto = item
        }
        grupos.getOrPut(titulo) { mutableListOf() }.add(texto)
    }
    return grupos.map { it.key to it.value }
}

/** Botão em pílula, embaixo do cartão (tela da receita). */
@Composable
private fun BotaoPilula(
    texto: String,
    modifier: Modifier = Modifier,
    aoClicar: () -> Unit,
) {
    Box(
        modifier = modifier
            .widthIn(min = 228.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Coral)
            .clickable(onClick = aoClicar)
            .padding(10.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(text = texto, style = EstiloBotao, maxLines = 1, softWrap = false)
    }
}

/** Botão "Sorteie" (tela antes do sorteio). */
@Composable
private fun BotaoSorteio(
    texto: String,
    modifier: Modifier = Modifier,
    largura: Dp = 187.dp,
    habilitado: Boolean = true,
    aoClicar: () -> Unit,
) {
    Box(
        modifier = modifier
            .width(largura)
            .clip(RoundedCornerShape(20.dp))
            .background(if (habilitado) Coral else Coral.copy(alpha = 0.6f))
            .clickable(enabled = habilitado, onClick = aoClicar)
            .padding(10.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(text = texto, style = EstiloBotao)
    }
}

@Preview(showBackground = true, heightDp = 852, widthDp = 393)
@Composable
fun TelaSorteioPreview() {
    TelaSorteio(tipo = Tipo.DOCE)
}