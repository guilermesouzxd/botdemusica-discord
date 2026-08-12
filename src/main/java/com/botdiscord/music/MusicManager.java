package com.botdiscord.music;

import com.sedmelluq.discord.lavaplayer.player.AudioPlayer;
import com.sedmelluq.discord.lavaplayer.player.AudioPlayerManager;

public class MusicManager {
    private final AudioPlayer player;
    private final GerenciadorFila scheduler;
    private final AudioHandler sendHandler;
   public MusicManager(AudioPlayerManager manager) {
        this.player = manager.createPlayer();
        this.scheduler = new GerenciadorFila(this.player);
        this.player.addListener(this.scheduler);
        this.sendHandler = new AudioHandler(this.player);
    }
    
    public AudioHandler getSendHandler() {
        return sendHandler;
    }

    public GerenciadorFila getScheduler() {
        return scheduler;
    }

    public AudioPlayer getPlayer() {
        return player;
    }   

}
