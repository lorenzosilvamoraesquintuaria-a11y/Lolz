# LOLZ EXPLOIT — LOWS EXPLOIT

Aplicativo Android independente de apoio, mapas, organização e estatísticas para jogadores. O projeto não modifica o cliente do Pokémon GO, não injeta código, não automatiza ações do jogo e não tenta contornar mecanismos de integridade ou regras do serviço.

## Estado atual
- [x] Repositório verificado e estrutura inicial criada.
- [x] Esqueleto Android com Kotlin e Jetpack Compose.
- [ ] Primeira compilação validada em CI.
- [ ] Banco de dados local.
- [ ] Mapas e rotas.
- [ ] Catálogo e calculadoras.
- [ ] Testes em aparelho real.

## Requisitos de desenvolvimento
- Android Studio compatível com AGP 9.4.
- JDK 17.
- Android SDK Platform 37.
- Gradle 9.6.
- Kotlin 2.4.10.
- Jetpack Compose BOM 2026.09.00.

## Abrir
Abra o repositório no Android Studio e aguarde a sincronização do Gradle. A compilação automatizada será executada pelo GitHub Actions após o workflow ser adicionado.

## Escopo de localização
O mapa do LOLZ poderá mostrar a localização concedida pelo usuário, locais salvos e trajetos planejados. Simulação de localização será limitada a testes do próprio LOLZ e ambientes de QA. Não haverá falsificação de GPS para alterar a posição do jogador dentro do Pokémon GO.

## Documentação
Consulte [docs/ROADMAP.md](docs/ROADMAP.md) para o backlog funcional, arquitetura, fases e critérios de aceite.
