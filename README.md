# 🎵 Discord Music Bot

Bot de música para Discord construído em Java, usando JDA 6 (com suporte ao protocolo de criptografia de voz DAVE) e Lavalink para extração e streaming de áudio.

## Funcionalidades

- `/play` — toca uma música por nome ou link (YouTube/SoundCloud)
- `/skip` — pula para a próxima música da fila
- `/pause` / `/resume` — pausa e retoma a reprodução
- `/stop` — para a reprodução e limpa a fila
- `/queue` — mostra as próximas músicas na fila
- `/volume` — ajusta o volume de reprodução
- `/remove` — remove uma música específica da fila
- `/shuffle` — embaralha a ordem da fila

## Arquitetura

O projeto é dividido em dois processos independentes:

1. **Bot** (Java + JDA 6): responsável por interagir com o Discord — receber comandos, gerenciar a fila de reprodução e enviar mensagens.
2. **Servidor Lavalink**: processo separado responsável por buscar, extrair e transmitir o áudio (YouTube/SoundCloud), mantido pela comunidade Lavalink.

O bot se conecta ao Lavalink via WebSocket, delegando todo o processamento pesado de áudio para esse servidor — o que torna o bot mais leve e resiliente a mudanças na extração de áudio.

## Tecnologias

- **Java 17**
- **JDA 6.5.0** — biblioteca cliente para a API do Discord
- **Lavalink 4.x** — servidor de streaming de áudio
- **lavalink-client 3.4.0** — biblioteca cliente Java para conectar ao Lavalink
- **Maven** — gerenciamento de dependências e build

## Pré-requisitos

- JDK 17 ou superior
- Maven
- Uma instância do [Lavalink](https://github.com/lavalink-devs/Lavalink) rodando (local ou remota)
- Um token de bot do Discord ([guia oficial](https://discord.com/developers/docs/getting-started))

## Configuração

1. Clone o repositório: git clone git@github.com:guilermesouzxd/botdemusica-discord.git (SSH)
link https: https://github.com/guilermesouzxd/botdemusica-discord.git

2. Crie um arquivo `.env` na raiz do projeto
3. Configure e rode uma instância do Lavalink (veja [docs/LAVALINK_SETUP.md](docs/LAVALINK_SETUP.md))

4. Compile o projeto:
mvn clean package
5. Rode o bot:
java -cp "target/carlos-1.0-SNAPSHOT.jar:target/libs/*" com.botdiscord.Main
*(no Windows, troque `:` por `;` no classpath)*

## Documentação adicional

- [Arquitetura detalhada](docs/ARCHITECTURE.md)
- [Configuração do Lavalink](docs/LAVALINK_SETUP.md)
- [Lista de comandos](docs/COMMANDS.md)

## Licença

Projeto pessoal para fins de aprendizado.