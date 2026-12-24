# LOLZ Decks

Aplicativo Android independente de fã para montar, salvar e revisar decks de Clash Royale.

## Recursos iniciais
- Catálogo de 124 cartas com imagens carregadas sob demanda.
- Imagens normais, evoluções e formas de herói quando disponíveis no catálogo.
- Montagem de decks de até 8 cartas e vários decks salvos localmente.
- Busca por nome e filtro de cartas com evolução.
- Análise inicial de elixir médio e quantidade de feitiços.

## Dados e imagens
O catálogo JSON foi adaptado de `nkozlo3/royale_api` (MIT, copyright LeinK 2025). As URLs das imagens apontam para o CDN de assets do Clash Royale/Supercell. As imagens não são empacotadas no APK.

A lista é um snapshot e pode ficar desatualizada. A API oficial da Supercell exige chave e vincula a chave ao IP autorizado; não coloque uma chave privada dentro do APK. Uma sincronização futura deve usar backend seguro ou atualização manual do catálogo.

## Aviso
Este material é não oficial e não é endossado pela Supercell. Clash Royale e seus recursos visuais pertencem aos respectivos titulares. O uso de recursos da Supercell deve seguir: https://supercell.com/en/fan-content-policy/pt

Este aplicativo é uma ferramenta de fã, não modifica o jogo, não acessa contas e não garante decks vencedores.

## Build
Android Studio, JDK 17 e Android SDK 36. CI executa `gradle assembleDebug` com Gradle 9.6.0.
