package com.botdiscord;

import dev.arbjerg.lavalink.client.LavalinkClient;
import dev.arbjerg.lavalink.client.NodeOptions;
import dev.arbjerg.lavalink.libraries.jda.JDAVoiceUpdateListener;
import dev.arbjerg.lavalink.client.Helpers;
import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;
import dev.arbjerg.lavalink.client.event.TrackEndEvent;
import dev.arbjerg.lavalink.client.player.Track;
import com.botdiscord.music.filamanager;

import java.net.URI;

public class Main {

    public static LavalinkClient lavalinkClient;

    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.configure()
                .directory("./")
                .ignoreIfMissing()
                .load();
        String token = dotenv.get("BOT_TOKEN");

        if (token == null || token.isEmpty()) {
            System.err.println("ERRO: Configure o BOT_TOKEN no .env!");
            return;
        }

        lavalinkClient = new LavalinkClient(Helpers.getUserIdFromToken(token));
        lavalinkClient.addNode(new NodeOptions.Builder()
                .setName("main-node")
                .setServerUri(URI.create("ws://localhost:2333"))
                .setPassword("souza140208")
                .build());

        lavalinkClient.on(TrackEndEvent.class).subscribe(event -> {
            if (event.getEndReason().getMayStartNext()) {
                Track proxima = filamanager.proxima(event.getGuildId());
                if (proxima != null) {
                    lavalinkClient.getOrCreateLink(event.getGuildId())
                            .createOrUpdatePlayer()
                            .setTrack(proxima)
                            .subscribe();
                }
            }
        });

        JDA jda = JDABuilder.createDefault(token)
                .enableIntents(GatewayIntent.GUILD_VOICE_STATES)
                .setVoiceDispatchInterceptor(new JDAVoiceUpdateListener(lavalinkClient))
                .addEventListeners(new CommandManager())
                .build();

        System.out.println("Bot configurado e iniciado com sucesso!");
    }
}