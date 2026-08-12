# Arquitetura

## Visão geral

O bot segue uma arquitetura de responsabilidades separadas:

- `Main.java` — inicializa o bot, conecta ao Lavalink e registra o listener de fim de música (para avançar a fila automaticamente)
- `CommandManager.java` — recebe interações do Discord e roteia para o comando certo
- `Botcommand.java` — interface que todo comando implementa (Command Pattern)
- `music/FilaManager.java` — gerencia a fila de reprodução por servidor (em memória)
- Cada comando (`Musica.java`, `Skip.java`, etc.) — implementa uma ação específica

## Por que Lavalink em vez de processar áudio localmente?

Inicialmente, o bot usava Lavaplayer embutido diretamente. Isso trazia problemas de manutenção: qualquer mudança no YouTube exigia atualizar dependências manualmente no próprio bot. Migrar para um servidor Lavalink separado delega essa responsabilidade para um projeto mantido ativamente pela comunidade, e mantém o bot mais simples e estável.

## Fluxo de uma música tocando

1. Usuário digita `/play nome da música`
2. Bot pede ao Lavalink para buscar a música (`link.loadItem(...)`)
3. Lavalink retorna o resultado (`TrackLoaded`, `SearchResult`, etc.)
4. Se não houver nada tocando, o bot manda tocar direto; senão, adiciona à fila (`FilaManager`)
5. Quando uma música termina, o evento `TrackEndEvent` dispara, e o bot pega a próxima da fila automaticamente

Inicialmente, o bot usava Lavaplayer embutido diretamente. Isso trazia problemas de manutenção: qualquer mudança no YouTube exigia atualizar dependências manualmente no próprio bot. Migrar para um servidor Lavalink separado delega essa responsabilidade para um projeto mantido ativamente pela comunidade, e mantém o bot mais simples e estável.

## Fluxo de uma música tocando

1. Usuário digita `/play nome da música`
2. Bot pede ao Lavalink para buscar a música (`link.loadItem(...)`)
3. Lavalink retorna o resultado (`TrackLoaded`, `SearchResult`, etc.)
4. Se não houver nada tocando, o bot manda tocar direto; senão, adiciona à fila (`FilaManager`)
5. Quando uma música termina, o evento `TrackEndEvent` dispara, e o bot pega a próxima da fila automaticamente