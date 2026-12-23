# LOLZ EXPLOIT — LOWS EXPLOIT

Aplicativo Android independente de apoio, mapas, organização, coleção e estatísticas. O projeto não modifica o cliente do Pokémon GO, não injeta código, não automatiza ações do jogo e não tenta contornar mecanismos de integridade ou regras do serviço.

## Estado atual
- [x] Estrutura Android com Kotlin e Jetpack Compose.
- [x] Preferências para alertas HUNDO, SHINY e SHUNDO.
- [x] Solicitação da permissão de notificações na primeira abertura (Android 13+).
- [x] Canal Android para notificações e histórico local limitado aos 50 alertas mais recentes.
- [ ] Primeira compilação validada em CI.
- [ ] Fonte de dados legítima e compatível para alimentar alertas confirmados.
- [ ] Banco de dados local principal.
- [ ] Mapas e rotas.
- [ ] Catálogo e calculadoras.
- [ ] Testes em aparelho real.

## Alertas
O módulo recebe eventos confirmados por uma fonte independente e autorizada e pode emitir notificações de HUNDO, SHINY e SHUNDO. A implementação de notificações não é, por si só, um scanner: não lê a tela, memória, tráfego ou dados internos do Pokémon GO. A detecção automática depende de uma fonte de dados permitida e ainda não está conectada.

## Requisitos de desenvolvimento
- Android Gradle Plugin 9.4.0.
- JDK 17.
- Android SDK Platform 37.
- Gradle 9.6.0.
- Kotlin 2.4.10.
- Jetpack Compose BOM 2026.09.00.

## Abrir
Abra o repositório no Android Studio e aguarde a sincronização do Gradle. O GitHub Actions executa a compilação de depuração e publica o APK como artefato quando o build passar.

## Escopo de localização
O mapa do LOLZ poderá mostrar a localização concedida pelo usuário, locais salvos e trajetos planejados. Simulação de localização será limitada a testes do próprio LOLZ e ambientes de QA. Não haverá falsificação de GPS para alterar a posição do jogador dentro do Pokémon GO.

Consulte [docs/ROADMAP.md](docs/ROADMAP.md) para o backlog funcional, arquitetura, fases e critérios de aceite.
