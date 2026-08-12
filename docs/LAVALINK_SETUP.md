# Configurando o Lavalink

Este bot depende de uma instância do Lavalink rodando separadamente.

## 1. Baixar

Baixe a versão mais recente em: https://github.com/lavalink-devs/Lavalink/releases/latest

## 2. Criar o `application.yml`

Na mesma pasta do `Lavalink.jar`:

\`\`\`yaml
server:
  port: 2333
  address: 0.0.0.0

lavalink:
  plugins:
    - dependency: "dev.lavalink.youtube:youtube-plugin:VERSAO_MAIS_RECENTE"
      repository: "https://maven.lavalink.dev/releases"
  server:
    password: "escolha_uma_senha"
    sources:
      youtube: false
      soundcloud: true

plugins:
  youtube:
    enabled: true
    clients:
      - WEB
      - TV
      - MWEB
    oauth:
      enabled: true
\`\`\`

## 3. Rodar

\`\`\`
java -jar Lavalink.jar
\`\`\`

Na primeira execução, será solicitado um login OAuth via terminal (use uma conta Google secundária, nunca a principal).

## 4. Apontar o bot para essa instância

No `Main.java`, configure o endereço, porta e senha do node no `NodeOptions.Builder()`.