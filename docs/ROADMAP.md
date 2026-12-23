# LOLZ EXPLOIT — backlog técnico e plano de implementação

## 1. Análise do pacote recebido

O arquivo recebido é um contêiner APKM, não um APK universal único. O manifesto de metadados do contêiner declara:
- Produto: Pokémon GO.
- Versão declarada: 0.441.2.
- Version code: 2026121002.
- Package name: com.nianticlabs.pokemongo.
- Variante: arm64-v8a, nodpi, Android 9.0+.
- API mínima declarada: 28.
- Conteúdo: base.apk e split_config.arm64_v8a.apk.

Conclusão: o arquivo enviado é uma variante para ARM64 e inclui dois APKs que precisam ser instalados como conjunto por um instalador compatível com APKM/splits. Não é a variante Samsung Store, mas também não é um pacote universal para todas as arquiteturas. A análise realizada aqui foi estrutural; o arquivo não foi instalado em um aparelho Android e a assinatura não foi validada nesta etapa.

O APK do jogo não é dependência de build do LOLZ. O LOLZ deve compilar e funcionar sem copiar, empacotar ou modificar arquivos do Pokémon GO.

## 2. Princípios de produto e limites de integração

### Implementar
- Aplicativo independente, com identidade própria.
- Ferramentas de organização, mapas, rotas, catálogo, calculadoras e estatísticas.
- Localização real do dispositivo, somente após permissão explícita.
- Simulação de posição para testar telas, mapas, geofences e fluxos do próprio LOLZ em builds de desenvolvimento/QA.
- Painel flutuante para controlar funções do próprio LOLZ, com permissão de sobreposição concedida pelo usuário.
- Importação/exportação de dados do usuário em formatos documentados.

### Fora do escopo
- Modificar, repacotar ou redistribuir o APK do Pokémon GO.
- Injetar código, hooks, patches, módulos ou bibliotecas no jogo.
- Falsificar localização para alterar a posição do jogador no Pokémon GO.
- Automatizar capturas, giros, transferências, arremessos ou qualquer ação do jogo.
- Ler memória, banco privado, tráfego privado ou APIs não documentadas do jogo.
- Contornar anti-cheat, detecção, limites ou controles de integridade.

## 3. Arquitetura proposta

Estrutura modular gradual:
- app: Activity, inicialização, navegação e injeção de dependências.
- core/model: modelos de domínio e validações.
- core/designsystem: cores, tipografia, componentes e ícones.
- core/data: repositórios e fontes de dados.
- core/database: Room, DAOs e migrações.
- feature/home: painel inicial.
- feature/maps: mapa, localização autorizada, marcadores e camadas.
- feature/routes: planejamento, GPX e histórico de trajetos.
- feature/collection: catálogo pessoal de Pokémon e registros manuais.
- feature/calculators: IV/CP com fórmulas documentadas e dados de referência licenciados.
- feature/events: calendário e lembretes inseridos pelo usuário ou obtidos de fontes autorizadas.
- feature/overlay: painel flutuante das ferramentas do próprio LOLZ.
- feature/settings: preferências, perfis, privacidade e backup.
- core/testing: fixtures, fakes e utilitários de teste.

Princípios:
- MVVM/UDF para fluxo de estado.
- Coroutines/Flow para operações assíncronas.
- Room para dados estruturados locais.
- DataStore para preferências simples.
- Injeção de dependências somente quando o número de módulos justificar.
- Interfaces entre módulos; evitar dependências circulares.
- Não adicionar bibliotecas sem necessidade demonstrada.

## 4. Backlog funcional detalhado

Legenda: P0 = fundação; P1 = primeira versão útil; P2 = expansão; P3 = opcional. Todos os itens começam como planejados, salvo indicação explícita.

### A. Fundação e experiência inicial — P0
- [ ] Nome, ícone, splash screen e identidade LOLZ.
- [ ] Tema escuro preto/verde com contraste acessível.
- [ ] Tipografia e escala de tamanhos.
- [ ] Navegação inferior e rotas internas.
- [ ] Estados de carregamento, vazio, erro e sucesso.
- [ ] Tratamento global de exceções.
- [ ] Tela Sobre com versão, build e licenças.
- [ ] Preferências de idioma e tema.
- [ ] Acessibilidade: TalkBack, alvos de toque e contraste.
- [ ] Layout adaptável a telas pequenas, grandes e tablets.
- [ ] Registro de eventos técnicos sem coletar dados sensíveis.

### B. Localização do próprio dispositivo — P0/P1
- [ ] Explicar por que a permissão de localização é necessária.
- [ ] Pedir localização aproximada ou precisa somente quando a função exigir.
- [ ] Exibir estado da permissão e permitir abrir configurações do Android.
- [ ] Mostrar latitude/longitude fornecidas pelo Android.
- [ ] Mostrar precisão estimada e horário da última atualização.
- [ ] Tratar localização indisponível, desatualizada e permissão negada.
- [ ] Botão centralizar mapa na posição autorizada.
- [ ] Atualização sob demanda e limites de frequência para poupar bateria.
- [ ] Não manter rastreamento em segundo plano sem necessidade e consentimento.
- [ ] Não enviar coordenadas para servidor por padrão.
- [ ] Permitir apagar histórico de localização local.
- [ ] Informar claramente quando uma posição for simulada em ambiente de teste.

### C. Mapas — P1
- [ ] Selecionar motor de mapas: avaliar MapLibre Native/Compose.
- [ ] Definir provedor de tiles e cumprir atribuição/licença/limites de uso.
- [ ] Exibir mapa base e controles de zoom.
- [ ] Pan, zoom, rotação e restauração da câmera.
- [ ] Marcador da localização do dispositivo.
- [ ] Marcador selecionado e detalhes do ponto.
- [ ] Pesquisa de endereço por serviço geocoding autorizado.
- [ ] Pesquisa por latitude/longitude com validação de faixa.
- [ ] Camadas de mapa e alternância de estilo.
- [ ] Escala e coordenadas do centro.
- [ ] Favoritos e categorias.
- [ ] Agrupamento de marcadores em áreas densas.
- [ ] Cache com política de expiração.
- [ ] Estados offline e aviso de ausência de tiles.
- [ ] Atribuição visível aos provedores de dados.
- [ ] Testar consumo de memória, FPS e rede.

### D. Locais e favoritos — P1
- [ ] Criar, editar e excluir local.
- [ ] Nome, descrição, categoria, coordenadas e observações.
- [ ] Marcar/desmarcar favorito.
- [ ] Pesquisar e ordenar locais.
- [ ] Filtrar por categoria.
- [ ] Importar lista CSV/GPX/GeoJSON com validação.
- [ ] Exportar dados próprios.
- [ ] Compartilhar um ponto por Android Sharesheet.
- [ ] Detectar duplicatas por coordenada e nome.
- [ ] Histórico de alterações local.

### E. Rotas e GPX — P1/P2
- [ ] Criar rota por pontos escolhidos pelo usuário.
- [ ] Inserir, mover e remover pontos intermediários.
- [ ] Calcular distância geodésica aproximada.
- [ ] Mostrar perfil de rota e duração estimada apenas quando houver dados adequados.
- [ ] Salvar, renomear, duplicar e excluir rota.
- [ ] Importar GPX com validação de XML e limites de tamanho.
- [ ] Exportar GPX com metadados do usuário.
- [ ] Mostrar rota no mapa.
- [ ] Reordenar pontos.
- [ ] Detectar coordenadas inválidas.
- [ ] Histórico de rotas recentes.
- [ ] Compartilhar rota.
- [ ] Não transformar rota planejada em movimento simulado dentro de jogos de terceiros.

### F. Simulação de localização para QA — P2, somente ambiente próprio
- [ ] Criar modo de demonstração claramente identificado.
- [ ] Permitir escolher um ponto fictício para pré-visualizar a interface do LOLZ.
- [ ] Reproduzir um trajeto sintético apenas dentro do estado de teste do LOLZ.
- [ ] Separar interfaces LocationSource real e FakeLocationSource.
- [ ] Bloquear o modo de simulação em builds de produção.
- [ ] Exibir selo “SIMULAÇÃO” enquanto ativo.
- [ ] Testar geofences e telas com dados sintéticos.
- [ ] Nunca usar esse modo para alterar a localização reportada ao Pokémon GO ou a outro jogo.

### G. Joystick de interface — P2
- [ ] Componente circular Compose com área de toque adequada.
- [ ] Direções cardeais e diagonais como eventos internos do LOLZ.
- [ ] Ajustar tamanho, opacidade e posição dentro do próprio app.
- [ ] Feedback tátil opcional.
- [ ] Sensibilidade e curva de resposta visual.
- [ ] Salvar predefinições.
- [ ] Testes de gesto, cancelamento e acessibilidade.
- [ ] Não encaminhar gestos para controlar jogos de terceiros.

### H. Painel flutuante — P2
- [ ] Avaliar necessidade real da permissão SYSTEM_ALERT_WINDOW.
- [ ] Explicar a permissão antes de abrir configurações do Android.
- [ ] Serviço em primeiro plano somente se necessário e com notificação visível.
- [ ] Botão flutuante para abrir ferramentas do LOLZ.
- [ ] Arrastar, minimizar, expandir e fechar.
- [ ] Respeitar recortes, barras do sistema e orientação.
- [ ] Encerrar serviço quando o usuário desativar.
- [ ] Não desenhar sobre campos sensíveis ou telas de pagamento.
- [ ] Não capturar toques ou conteúdo de aplicativos de terceiros.
- [ ] Testar ciclo de vida e restrições de segundo plano.

### I. Catálogo pessoal de Pokémon — P1
- [ ] Cadastro manual de espécie.
- [ ] Nome, forma, tipo e observações.
- [ ] Registro de CP/IV informado pelo próprio usuário.
- [ ] Registro de Shiny como atributo de coleção.
- [ ] Favoritos e tags pessoais.
- [ ] Pesquisa por nome e filtro por tipo.
- [ ] Ordenação e paginação.
- [ ] Imagens somente de fontes com licença/uso permitido.
- [ ] Exportação e backup da coleção.
- [ ] Histórico de edição.
- [ ] Importação de arquivo próprio com validação.
- [ ] Não escanear o jogo nem extrair dados privados.

### J. Calculadoras — P1/P2
- [ ] Definir fonte de fórmulas e dados de referência.
- [ ] Documentar versão da tabela de espécies.
- [ ] Validar entradas e limites.
- [ ] Calculadora IV a partir de dados inseridos manualmente.
- [ ] Calculadora CP com fórmula e parâmetros documentados.
- [ ] Comparar dois registros.
- [ ] Mostrar explicação do resultado.
- [ ] Testes unitários com casos conhecidos.
- [ ] Avisar quando dados ou fórmulas estiverem incompletos.

### K. Estatísticas e relatórios — P2
- [ ] Estatísticas da coleção pessoal.
- [ ] Contagem por tipo, forma e atributo.
- [ ] Gráficos locais sem enviar dados.
- [ ] Intervalo de datas.
- [ ] Exportar CSV.
- [ ] Comparar períodos.
- [ ] Estados vazios úteis.
- [ ] Testes com grande volume de registros.

### L. Eventos, raids e lembretes — P2
- [ ] Calendário manual de eventos.
- [ ] Lembretes locais configuráveis.
- [ ] Favoritar evento.
- [ ] Registrar notas pessoais.
- [ ] Fonte e data de atualização visíveis para dados externos.
- [ ] Usar somente fontes públicas/autorizadas.
- [ ] Não afirmar status “ao vivo” sem uma fonte em tempo real.
- [ ] Notificações com canais Android e controles por categoria.

### M. Cooldown / temporizadores — P2
- [ ] Criar temporizador genérico de sessão configurável pelo usuário.
- [ ] Iniciar, pausar, retomar, reiniciar e concluir temporizador.
- [ ] Histórico local de temporizadores.
- [ ] Notificação opcional ao terminar.
- [ ] Persistir estado após fechar o app.
- [ ] Testar mudança de fuso, reinicialização e relógio do sistema.
- [ ] Não calcular, recomendar ou automatizar tempos de espera para contornar limites do Pokémon GO.
- [ ] Não inferir ações feitas dentro do jogo nem prometer sincronização com o jogo.

### N. Banco de dados e backup — P1
- [ ] Room para entidades estruturadas.
- [ ] DataStore para preferências.
- [ ] Migrações versionadas.
- [ ] Chaves e índices apropriados.
- [ ] Repositórios e DAOs testáveis.
- [ ] Backup exportável com versão de esquema.
- [ ] Importação com validação e prévia.
- [ ] Tratamento de conflito e duplicidade.
- [ ] Opção apagar todos os dados.
- [ ] Testes de persistência e migração.

### O. Perfis e configurações — P2
- [ ] Perfil padrão e perfis nomeados.
- [ ] Preferências de tema e idioma.
- [ ] Configurações de mapa.
- [ ] Configurações de painel.
- [ ] Atalhos internos.
- [ ] Exportar/importar perfis.
- [ ] Restaurar padrão.
- [ ] Confirmação antes de apagar perfil.

### P. Segurança, privacidade e qualidade — contínuo
- [ ] Princípio de menor privilégio nas permissões.
- [ ] Política de privacidade clara.
- [ ] Nenhuma credencial embutida no APK.
- [ ] Nenhuma coleta de localização sem consentimento.
- [ ] Dependências fixadas e revisadas.
- [ ] Verificação de licenças de bibliotecas e imagens.
- [ ] Análise estática e atualização de dependências.
- [ ] Testes unitários, instrumentados e de interface.
- [ ] Testes de instalação, atualização e desinstalação.
- [ ] Testes de inicialização e encerramento.
- [ ] Testes em diferentes densidades e versões Android.
- [ ] Relatório de crashes e ANRs sem dados pessoais.
- [ ] Verificação de assinatura e hash do APK final.

## 5. Pesquisa técnica e decisões atuais

### Mapas
MapLibre Native é uma opção open source para mapas Android com renderização acelerada. MapLibre Compose integra mapas a interfaces Compose, mas sua documentação informa que a API ainda evolui e que a estabilidade Android é Beta; portanto, antes de adotá-la definitivamente, será feito um spike de integração e teste de memória. Fontes: documentação MapLibre Compose e MapLibre Native.

A camada de tiles não é “gratuita sem limites” por padrão. O provedor, atribuição, cache e política de uso devem ser definidos antes de publicar o aplicativo.

### Localização
O Android oferece uma opção de aplicativo de localização simulada em Opções do desenvolvedor para testar aplicativos. Localizações simuladas são identificáveis por APIs do Android. No LOLZ, isso será usado somente para validar o próprio aplicativo e builds de QA; não será usado para interferir na localização de jogos de terceiros.

### Concorrência
PGSharp divulga recursos como joystick, controle de velocidade, spoofing e temporizador de cooldown; também informa que o timer não consegue registrar ações feitas fora do próprio app. O LOLZ pode estudar a organização visual e oferecer ferramentas independentes de mapas, coleção e temporizadores genéricos, mas não reproduzir o mecanismo de spoofing, automação ou manipulação do cliente do jogo.

## 6. Plano de execução

### Fase 0 — concluída parcialmente
- [x] Verificar repositório e permissões.
- [x] Inspecionar estrutura do pacote APKM recebido.
- [x] Definir limites de integração.
- [x] Criar backlog técnico.
- [ ] Validar compilação do esqueleto.

### Fase 1 — fundação Android
- [ ] Sincronizar Gradle.
- [ ] Compilar debug.
- [ ] Implementar tema e navegação.
- [ ] Testar inicialização em emulador.
- [ ] Criar workflow CI.

### Fase 2 — dados locais
- [ ] Room e DataStore.
- [ ] Favoritos e locais.
- [ ] Backup e importação.

### Fase 3 — mapa e rotas
- [ ] Spike MapLibre.
- [ ] Localização consentida.
- [ ] Marcadores e busca.
- [ ] GPX.

### Fase 4 — catálogo e calculadoras
- [ ] Modelo de coleção.
- [ ] Pesquisa e filtros.
- [ ] Fórmulas e testes.

### Fase 5 — painel e joystick interno
- [ ] Componente joystick dentro do app.
- [ ] Painel flutuante do próprio LOLZ.
- [ ] Testes de permissão e ciclo de vida.

### Fase 6 — qualidade e entrega
- [ ] Testes unitários e UI.
- [ ] Auditoria de dependências.
- [ ] Build release.
- [ ] Assinatura de release com segredo fornecido pelo proprietário fora do repositório.
- [ ] Teste de instalação em dispositivo real.
- [ ] Publicar release e notas.

## 7. Critérios para declarar uma função concluída

Uma função só muda para “concluída” quando:
1. Existe implementação real no código.
2. Tem estado de carregamento, erro e vazio quando aplicável.
3. Tem teste automatizado adequado.
4. Foi integrada à navegação.
5. Foi validada no Android ou em emulador.
6. A documentação descreve limitações e permissões.
7. Não é apenas um botão visual ou dado estático.

## 8. Referências consultadas
- Android Developers — configuração do Jetpack Compose e BOM.
- Android Developers — Opções do desenvolvedor e seleção de app de localização simulada.
- MapLibre — MapLibre Compose, setup Android e MapLibre Native.
- PGSharp — página pública de descrição de funcionalidades, consultada apenas como referência de produto concorrente.

Este documento é um backlog vivo. Cada item deverá ser atualizado com commit, testes e evidências.
