# LOLZ EXPLOIT — Catálogo de funcionalidades e filtros
Versão de especificação: 0.4.0 (proposta)
Idioma: Português do Brasil

## 1. Princípios do produto
O LOLZ é um aplicativo Android independente para organização de registros pessoais, coleção, inventário manual, mapas, rotas, cálculos e notificações baseadas em dados autorizados. Não modifica o Pokémon GO, não injeta código, não lê memória ou tráfego do jogo, não falsifica localização e não automatiza ações dentro do jogo.

As páginas oficiais do PGSharp e iPogo foram consultadas como referências de categorias e experiência do usuário. A existência de uma função em um concorrente não significa que ela será reproduzida tecnicamente no LOLZ. As listas públicas não expõem todos os campos internos de cada tela; por isso este documento distingue referências observadas e especificações propostas.

## 2. Sistema global de filtros
Todas as áreas que tiverem filtros devem seguir a mesma experiência:
- Os critérios mais usados aparecem inicialmente.
- Um botão chamado AVANÇADO expande critérios menos frequentes.
- Recolher a seção não apaga valores selecionados.
- Aplicar filtros atualiza a lista e informa a quantidade de resultados.
- Limpar filtros restaura os valores padrão.
- Campos inválidos devem ser sinalizados; intervalos mínimos não podem superar os máximos.
- Filtros podem ser combinados, desde que os campos existam nos dados.
- Filtros salvos, duplicados, renomeados e exportados são funcionalidades planejadas para a camada de persistência.
- Nenhum resultado pode ser inventado: quando não há dados, a tela deve mostrar estado vazio.

## 3. Filtros da coleção Pokémon
### Básicos
Pesquisa por nome ou identificador; geração; tipo; favoritos; shiny confirmado; HUNDO confirmado. A busca por texto deve ignorar diferenças entre maiúsculas e minúsculas. Gerações e tipos aceitam múltipla seleção.
### Avançados
Forma, gênero, IV mínimo/máximo, CP mínimo/máximo, nível mínimo/máximo, altura e peso por intervalo, além dos atributos individuais de ataque, defesa e stamina. Esses atributos ficam recolhidos por padrão, conforme requisito de interface.
### Regras
Se o registro não tiver um atributo necessário para um intervalo ativo, ele não deve ser tratado como se tivesse valor zero. Shiny e HUNDO só podem ser marcados quando confirmados por dados fornecidos pelo usuário ou fonte autorizada. Shundo é a combinação de shiny confirmado e IV perfeito, não uma inferência visual.
### Melhorias futuras
Data de captura, etiquetas, duplicados, região de origem, comparação de registros, filtros salvos e ordenação por CP, IV, nome ou data exigem armazenamento persistente e modelo de dados ampliado.

## 4. Filtros de inventário
### Básicos
Nome do item, categoria e favoritos.
### Avançados
Quantidade mínima/máxima, itens abaixo/acima de um limite definido e itens marcados para preservação.
### Regras
O LOLZ pode organizar uma lista local de itens. Não pode excluir, transferir ou alterar itens dentro do jogo. A limpeza é apenas uma recomendação/organização local, nunca uma ação remota no Pokémon GO.
### Melhorias futuras
Cadastro manual, importação autorizada, quantidades por histórico, categorias configuráveis, regras salvas e exportação CSV/JSON.

## 5. Radar, feeds e listas
Referências públicas dos concorrentes incluem feeds de Pokémon, raids, tarefas, ninhos e pontos de interesse. No LOLZ, listas equivalentes só podem ser preenchidas por fontes públicas/autorizadas ou dados adicionados pelo usuário.
Filtros propostos: categoria, nome, tipo, distância, período, estado do registro, favoritos, ordenação e exclusões. Um feed não deve ser chamado de tempo real se a fonte não fornecer atualização em tempo real. Não há leitura de tela, memória ou tráfego do jogo.

## 6. Raids, tarefas e eventos registrados
Organização local por categoria, nível informado, data/hora, recompensa, local salvo, estado (planejado, concluído, arquivado) e notas. Filtros avançados podem combinar intervalos de data, recompensas, tags e local. São registros pessoais; não automatizam batalhas nem interagem com servidores do jogo.

## 7. Mapas e rotas
Mapa baseado em localização real autorizada pelo Android; marcadores salvos; favoritos; distância entre pontos; rotas planejadas; importação/exportação GPX. A simulação de posição, quando necessária para QA, deve ficar restrita ao próprio LOLZ e nunca alterar a localização apresentada ao Pokémon GO.

## 8. Calculadoras independentes
Calculadora de IV quando os atributos forem fornecidos; estimativa/consulta de CP somente com fórmulas e dados documentados; comparação de registros; efetividade de tipos baseada em tabelas de referência; ferramentas de planejamento PvP quando a fórmula e as regras estiverem documentadas. Exibir premissas e não inventar resultados quando faltarem dados.

## 9. Histórico, favoritos e alertas
Histórico local pesquisável por período, categoria, nome e tipo. Favoritos e etiquetas. Alertas HUNDO/SHINY/SHUNDO somente quando uma fonte autorizada confirmar o evento. Sem scanner do jogo ou detecção automática não documentada.

## 10. Personalização e manutenção
Tema escuro; idioma pt-BR; atalhos internos; sons/vibração opcionais; exportação e restauração de backup; preferências de notificações; versão e diagnóstico. Filtros salvos e sincronização são etapas futuras, não devem ser anunciadas como prontas até implementação e teste.

## 11. Matriz de estado da implementação
- Implementado anteriormente: motor local de filtros Pokémon e configurações/histórico básico de notificações.
- Implementado nesta etapa: tela de filtros da coleção com controles básicos e seção AVANÇADO; motor de filtro local de inventário; tela de filtros de inventário; ação de limpar filtros.
- Ainda não implementado: banco de dados persistente, cadastro/importação de registros, filtros salvos, radar/feed com fonte autorizada, mapa real, GPX, calculadoras completas, filtros de raids/tarefas e testes automatizados abrangentes.
- Não faz parte do produto: modificação/injeção no Pokémon GO, spoofing, automação de captura/giro/batalha, manipulação de memória, API privada e evasão antitrapaça.

## 12. Referências públicas consultadas
- PGSharp: https://www.pgsharp.com/
- iPogo comparação oficial: https://ipogo.app/purchase.php
- iPogo página oficial: https://ipogo.app/
