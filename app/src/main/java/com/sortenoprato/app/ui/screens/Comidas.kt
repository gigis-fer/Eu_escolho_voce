package com.sortenoprato.app.ui.screens

import com.sortenoprato.app.R

enum class Tipo { SALGADO, DOCE }

data class Comida(
    val nome: String,
    val tipo: Tipo,
    val foto: Int,
    val tempo: String,
    val rende: String,
    val ingredientes: List<String>,
    val preparo: List<String>,
)

val comidas = listOf(

    // ───────────── SALGADOS ─────────────

    Comida(
        nome = "Nikuman",
        tipo = Tipo.SALGADO,
        foto = R.drawable.nikuman,   // troque por R.drawable.receita_nikuman
        tempo = "2h",
        rende = "8 bolinhos",
        ingredientes = listOf(
            "Massa: 2 xícaras (chá) de farinha de trigo",
            "Massa: 1 colher (sopa) de açúcar",
            "Massa: 1 colher (chá) de fermento biológico seco",
            "Massa: ½ colher (chá) de sal",
            "Massa: cerca de ⅔ de xícara (chá) de água morna",
            "Massa: 1 colher (sopa) de óleo",
            "Recheio: 250 g de carne moída (suína ou mista)",
            "Recheio: ½ cebola picada",
            "Recheio: 1 colher (sopa) de molho de soja",
            "Recheio: 1 colher (chá) de gengibre ralado",
            "Recheio: 1 colher (chá) de óleo de gergelim",
            "Recheio: 1 colher (sopa) de cebolinha picada",
        ),
        preparo = listOf(
            "Dissolva o fermento e o açúcar na água morna. Junte a farinha, o sal e o óleo e sove até a massa ficar lisa.",
            "Cubra e deixe descansar por cerca de 1 hora, até dobrar de volume.",
            "Misture todos os ingredientes do recheio.",
            "Divida a massa em 8 bolinhas e abra cada uma em um disco, com as bordas mais finas que o centro.",
            "Coloque o recheio no centro e feche puxando as bordas para o meio, torcendo para selar.",
            "Apoie cada bolinho em um quadrado de papel manteiga e deixe descansar 15 minutos.",
            "Cozinhe no vapor, em fogo médio, por 15 a 20 minutos.",
        ),
    ),

    Comida(
        nome = "Strogonoff",
        tipo = Tipo.SALGADO,
        foto = R.drawable.stroganoff,   // troque por R.drawable.receita_strogonoff
        tempo = "40 min",
        rende = "4 porções",
        ingredientes = listOf(
            "600 g de peito de frango (ou carne) em cubos",
            "1 cebola picada",
            "2 dentes de alho",
            "1 colher (sopa) de manteiga",
            "3 colheres (sopa) de ketchup",
            "1 colher (sopa) de mostarda",
            "1 colher (sopa) de molho inglês",
            "200 g de champignon fatiado",
            "1 caixinha (200 g) de creme de leite",
            "Sal e pimenta a gosto",
            "Para acompanhar: arroz branco e batata palha",
        ),
        preparo = listOf(
            "Tempere o frango com sal e pimenta.",
            "Derreta a manteiga em uma panela e doure o frango em fogo alto.",
            "Junte a cebola, o alho e o champignon e refogue por alguns minutos.",
            "Adicione o ketchup, a mostarda e o molho inglês. Cozinhe por 10 minutos com a panela meio tampada.",
            "Desligue o fogo e misture o creme de leite.",
            "Sirva com arroz branco e batata palha.",
        ),
    ),

    Comida(
        nome = "Torta de frango",
        tipo = Tipo.SALGADO,
        foto = R.drawable.torta_de_frango,   // troque por R.drawable.receita_torta_frango
        tempo = "1h",
        rende = "8 fatias",
        ingredientes = listOf(
            "Massa: 3 ovos",
            "Massa: 1 xícara (chá) de leite",
            "Massa: ½ xícara (chá) de óleo",
            "Massa: 2 xícaras (chá) de farinha de trigo",
            "Massa: 1 colher (sopa) de fermento em pó",
            "Massa: 1 colher (chá) de sal",
            "Recheio: 2 xícaras (chá) de frango cozido e desfiado",
            "Recheio: ½ cebola picada e 2 dentes de alho",
            "Recheio: 1 tomate sem sementes picado",
            "Recheio: ½ xícara (chá) de milho verde",
            "Recheio: 1 xícara (chá) de requeijão cremoso",
            "Sal, pimenta e cheiro-verde a gosto",
            "Queijo ralado para polvilhar",
        ),
        preparo = listOf(
            "Refogue a cebola, o alho e o tomate. Junte o frango, o milho e os temperos, depois misture o requeijão. Reserve.",
            "No liquidificador, bata os ovos, o leite, o óleo e o sal. Adicione a farinha e, por último, o fermento, só misturando.",
            "Em uma forma untada, coloque metade da massa, espalhe o recheio e cubra com o restante da massa.",
            "Polvilhe queijo ralado por cima.",
            "Asse a 180 °C por 35 a 40 minutos, até dourar.",
        ),
    ),

    // ───────────── DOCES ─────────────

    Comida(
        nome = "Cinnamon roll",
        tipo = Tipo.DOCE,
        foto = R.drawable.cinnamon_roll,      // troque por R.drawable.receita_cinnamon_roll
        tempo = "2h",
        rende = "12 rolinhos",
        ingredientes = listOf(
            "5 xícaras (chá) de farinha de trigo",
            "270 ml de leite",
            "85 g de manteiga sem sal (em temperatura ambiente)",
            "2 ovos",
            "¼ xícara (chá) de açúcar",
            "1 colher (chá) de sal",
            "1 envelope (10 g) de fermento biológico seco",
            "Recheio: 120 g de manteiga sem sal (em temperatura ambiente)",
            "Recheio: ½ xícara (chá) de açúcar mascavo",
            "Recheio: 1 colher (sopa) de canela em pó",
            "Glacê: leite e açúcar de confeiteiro a gosto",
        ),
        preparo = listOf(
            "Leve o leite ao fogo até ferver, desligue, adicione a manteiga e reserve até derreter.",
            "Em uma bacia, misture 2 ¼ xícaras da farinha, o fermento, o açúcar, os ovos, o sal e a mistura de leite com manteiga.",
            "Vá adicionando aos poucos a farinha que sobrou, até a massa desgrudar totalmente do recipiente.",
            "Cubra e deixe a massa descansar por cerca de 40 minutos, até dobrar de volume.",
            "Em uma superfície enfarinhada, estique a massa sem deixar muito fina para não rasgar.",
            "Espalhe a manteiga do recheio por toda a massa, deixando dois dedos livres em uma das pontas. Polvilhe o açúcar mascavo e a canela.",
            "Enrole a massa e, na ponta que sobrou, passe um pouco de água para servir de cola.",
            "Corte em fatias de 2 ou 3 dedos e leve ao forno médio (180 °C) por 15 a 20 minutos.",
            "Misture o leite e o açúcar de confeiteiro para fazer o glacê. Depois de assados, despeje por cima e sirva.",
        ),
    ),

    Comida(
        nome = "Brownie",
        tipo = Tipo.DOCE,
        foto = R.drawable.brownie,      // troque por R.drawable.receita_brownie
        tempo = "45 min",
        rende = "9 pedaços",
        ingredientes = listOf(
            "200 g de chocolate meio amargo picado",
            "150 g de manteiga",
            "1 xícara (chá) de açúcar",
            "3 ovos",
            "¾ de xícara (chá) de farinha de trigo",
            "1 pitada de sal",
        ),
        preparo = listOf(
            "Preaqueça o forno a 180 °C e unte uma forma de cerca de 20 x 20 cm.",
            "Derreta o chocolate com a manteiga e deixe amornar.",
            "Misture o açúcar e os ovos só até incorporar, sem bater demais.",
            "Junte o chocolate derretido, a farinha e o sal, mexendo até ficar homogêneo.",
            "Asse por 25 a 30 minutos. O centro deve ficar ainda úmido.",
            "Espere amornar antes de cortar em quadrados.",
        ),
    ),

    Comida(
        nome = "Brigadeiro de paçoca",
        tipo = Tipo.DOCE,
        foto = R.drawable.brigadeiro_de_pa_oca,      // troque por R.drawable.receita_brigadeiro_pacoca
        tempo = "30 min",
        rende = "25 brigadeiros",
        ingredientes = listOf(
            "1 lata de leite condensado",
            "1 colher (sopa) de manteiga, mais um pouco para untar as mãos",
            "1 xícara (chá) de paçoca esfarelada (cerca de 8 paçocas)",
            "Paçoca esfarelada extra para enrolar",
        ),
        preparo = listOf(
            "Esfarele as paçocas até virarem um pó fino.",
            "Em uma panela funda, misture o leite condensado, a manteiga e 1 xícara da paçoca esfarelada.",
            "Cozinhe em fogo baixo, mexendo sem parar, por cerca de 8 a 10 minutos, até aparecer o fundo da panela.",
            "Despeje em um prato untado com manteiga e deixe esfriar.",
            "Unte as mãos, enrole bolinhas e passe na paçoca esfarelada.",
        ),
    ),
)