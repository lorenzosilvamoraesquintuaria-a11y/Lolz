# Deck Royale

Aplicativo Android independente de fã para montar, comparar e analisar decks de Clash Royale.

## Produto
- Experiência de montagem inspirada no fluxo de decks do jogo, com oito espaços de cartas e três espaços especiais separados: Evolução, Herói e Curinga.
- Catálogo pesquisável com cartas normais e imagens de formas especiais quando disponíveis.
- Seleção de formas especiais vinculada aos espaços próprios: 1 Evolução, 1 Herói e 1 Curinga. A Evolução da Arqueira (Archer Queen) ocupa simultaneamente os espaços de Evolução e Herói, conforme a regra oficial de dezembro de 2026.
- Vários decks salvos localmente, cálculo de custo total, média de elixir e ciclo das quatro cartas mais baratas.
- Análise estrutural explicável, com cobertura de condição de vitória, feitiços, construção defensiva, defesa aérea, curva de elixir e ciclo.
- Página de decks de jogadores competitivos e sugestões de cartas; estatísticas são snapshots atribuídos e não um feed ao vivo.
- Galeria complementar de arenas, baús e recursos visuais.

## Modelo dos espaços especiais
O fluxo implementa três slots: Evolution, Hero e Wild. A documentação oficial descreve o slot de Evolução, o slot de Herói (que também aceita Campeões) e o slot Curinga, que pode ativar uma forma especial compatível. A disponibilidade oficial depende da progressão no jogo; o Deck Royale representa a montagem para análise e não verifica desbloqueios da conta do jogador.

## Dados e imagens
- `cards.json`: catálogo de cartas, custos e URLs de imagens do CDN do Clash Royale, adaptado de `nkozlo3/royale_api`.
- `featured_decks.json`: exemplos históricos de decks e referências de estatísticas do RoyaleAPI. Não são apresentados como ranking ao vivo.
- `clash-assets`: submódulo de `RoyaleAPI/cr-api-assets`; o build copia a pasta `cards` em resolução completa e os diretórios selecionados de arenas, distintivos, baús, tokens e interface.
- As imagens e marcas de Clash Royale pertencem à Supercell. Este projeto é independente, não oficial e não deve sugerir afiliação.

## Aviso de fã
Este material não é oficial nem endossado pela Supercell. O uso de conteúdo visual deve seguir a [Fan Content Policy](https://supercell.com/en/fan-content-policy/). Clash Royale, seus personagens, imagens e marcas pertencem aos respectivos titulares. Não use este aplicativo para promover cheats, hacks, bots, mods ou software que interfira no jogo.

## Análise
A nota é uma heurística própria e explicável; não é uma nota oficial da Supercell nem uma previsão garantida de vitórias. Os dados de meta devem ser atualizados e conferidos com fontes atuais antes de serem descritos como atuais.

## Build
Android Studio, JDK 17 e Android SDK 36. Clone incluindo submódulos:
`git clone --recurse-submodules https://github.com/lorenzosilvamoraesquintuaria-a11y/Lolz.git`
