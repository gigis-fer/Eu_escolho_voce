# 🍽️ Sorte no Prato

Não sabe o que cozinhar? Escolha entre **doce** ou **salgado**, toque em **Sorteie** e descubra sua próxima receita.

## Funcionalidades

- Tela de abertura animada
- Escolha entre receitas doces e salgadas
- Sorteio com "roleta" de fotos
- Receita com foto, ingredientes separados por grupo e modo de preparo
- Opção de sortear novamente
- Botão de voltar para trocar o tipo de receita

## Tecnologias

- Kotlin
- Jetpack Compose
- Material 3
- Android Studio

## Identidade visual

| Cor | Código |
|---|---|
| Coral | `#FF5D72` |
| Creme (fundo) | `#FFF6E5` |
| Marrom (texto) | `#402626` |

Tipografia definida no Figma: **Fredoka One**, **Baloo** e **Nunito Sans**.

As ondas com granulado são desenhadas com `Canvas`, no próprio Compose.

## Estrutura principal

```
app/src/main/java/com/sortenoprato/app/
├── MainActivity.kt
└── ui/
    ├── AppNav.kt          # navegação entre as telas
    ├── componentes/       # componentes visuais, como as ondas
    ├── screens/
    │   ├── splash screen.kt
    │   ├── Minha tela.kt  # escolha do tipo
    │   ├── Tela Sorteio.kt
    │   ├── Comidas.kt     # receitas
    │   └── Fonts.kt       # fontes
    └── theme/
```

## Como rodar

1. Clone o repositório:
   ```bash
   git clone https://github.com/gigis-fer/Eu_escolho_voce.git
   ```
2. Abra a pasta no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Escolha um emulador ou celular Android e clique em **Run**.

## Autora

**Giovanna Fernandes** — [@gigis-fer](https://github.com/gigis-fer)
