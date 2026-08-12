package com.botdiscord.music;

import com.sedmelluq.discord.lavaplayer.player.AudioLoadResultHandler;
import com.sedmelluq.discord.lavaplayer.player.AudioPlayerManager;
import com.sedmelluq.discord.lavaplayer.player.DefaultAudioPlayerManager;
import com.sedmelluq.discord.lavaplayer.source.AudioSourceManagers;
import com.sedmelluq.discord.lavaplayer.tools.FriendlyException;
import com.sedmelluq.discord.lavaplayer.track.AudioPlaylist;
import com.sedmelluq.discord.lavaplayer.track.AudioTrack;
import dev.lavalink.youtube.YoutubeAudioSourceManager; // NOVO import
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

import java.util.HashMap;
import java.util.Map;

    public class GerenciadorPlayer {
    private static GerenciadorPlayer INSTANCE;
    private final Map<Long, MusicManager> musicManagers;
    private final AudioPlayerManager audioPlayerManager;

    public GerenciadorPlayer() {
        this.musicManagers = new HashMap<>();
        this.audioPlayerManager = new DefaultAudioPlayerManager();

        this.audioPlayerManager.registerSourceManager(new YoutubeAudioSourceManager());
        AudioSourceManagers.registerRemoteSources(this.audioPlayerManager);
        AudioSourceManagers.registerLocalSource(this.audioPlayerManager);
    } // <- fecha o construtor aqui


    public synchronized MusicManager getMusicManager(Guild guild) {
    return this.musicManagers.computeIfAbsent(guild.getIdLong(), (guildId) -> {
        MusicManager guildMusicManager = new MusicManager(this.audioPlayerManager);
        guild.getAudioManager().setSendingHandler(guildMusicManager.getSendHandler());
        return guildMusicManager;
    });
}
    public void loadAndPlay(SlashCommandInteractionEvent event, String trackUrl) {
        MusicManager musicManager = this.getMusicManager(event.getGuild());

        this.audioPlayerManager.loadItemOrdered(musicManager, trackUrl, new AudioLoadResultHandler() {
            @Override
            public void trackLoaded(AudioTrack track) {
                musicManager.getScheduler().queue(track);
                event.getHook().sendMessage("🎵 Adicionado à fila: **" + track.getInfo().title + "**").queue();
            }

            @Override
            public void playlistLoaded(AudioPlaylist playlist) {
                // Se for um link de busca ou playlist, pega a primeira música
                AudioTrack firstTrack = playlist.getSelectedTrack();
                if (firstTrack == null) {
                    firstTrack = playlist.getTracks().get(0);
                }
                musicManager.getScheduler().queue(firstTrack);
                event.getHook().sendMessage("🎵 Adicionado à fila: **" + firstTrack.getInfo().title + "**").queue();
            }

            @Override
            public void noMatches() {
                event.getHook().sendMessage("❌ Nenhuma música encontrada.").queue();
            }

            @Override
            public void loadFailed(FriendlyException exception) {
                event.getHook().sendMessage("❌ Falha ao carregar a música: " + exception.getMessage()).queue();
            }
        });
    }

    public static synchronized GerenciadorPlayer getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new GerenciadorPlayer();
    }
    return INSTANCE;
}
    }

