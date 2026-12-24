# LOLZ Royale Deck Lab

Aplicativo Android independente de fã para explorar cartas, consultar decks de jogadores do topo global e montar vários decks próprios.

## Interface e recursos
- Navegação: Início, Meta, Montar e Coleção.
- Catálogo de cartas com imagem normal, evolução e forma de herói quando disponível.
- Galeria de arenas, baús, moedas, elixir, tokens e outros recursos visuais.
- Decks de referência de jogadores do topo global, com posição e troféus no fechamento da temporada de novembro de 2026.
- Montador de vários decks, salvamento local, custo total, média de elixir e ciclo das quatro cartas mais baratas.
- Nota estrutural estimada, com explicação dos critérios, pontos positivos e alertas.

## Dados e imagens
- `cards.json`: catálogo de cartas e URLs de imagens oficiais do CDN do Clash Royale, adaptado de `nkozlo3/royale_api`.
- `featured_decks.json`: snapshot histórico baseado no resumo do leaderboard de novembro de 2026 e nas páginas de estatísticas do RoyaleAPI. Não é feed ao vivo.
- `clash-assets`: submódulo do repositório `RoyaleAPI/cr-api-assets`. O app copia para o APK apenas arenas, badges, baús, tokens e imagens de UI, evitando empacotar áudio e variantes redundantes de imagens.
- Cartas/evoluções/heróis usam URLs do CDN oficial; as outras categorias visuais selecionadas ficam no pacote local.

## Aviso de fã
Este material é não oficial e não é endossado pela Supercell. Clash Royale, seus personagens e recursos visuais pertencem aos respectivos titulares. O uso dos recursos da Supercell deve seguir a [Fan Content Policy](https://supercell.com/en/fan-content-policy/). A política restringe o conteúdo de fã a finalidades permitidas, proíbe sugerir afiliação oficial e limita a monetização. Não use este app para promover cheats, hacks, bots, mods ou software que interfira no jogo.

Aviso exibido no aplicativo: "This material is unofficial and is not endorsed by Supercell. For more information see Supercell's Fan Content Policy: www.supercell.com/fan-content-policy."

A nota do deck é uma heurística própria de composição; não é uma nota oficial da Supercell nem uma previsão garantida de vitórias. Estatísticas de decks são atribuídas ao RoyaleAPI e devem ser atualizadas periodicamente.

## Checkout
Clone com submódulos: `git clone --recurse-submodules https://github.com/lorenzosilvamoraesquintuaria-a11y/Lolz.git`
Para atualizar os assets: `git submodule update --init --recursive`

## Build
Android Studio, JDK 17 e Android SDK 36.
