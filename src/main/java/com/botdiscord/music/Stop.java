package com.botdiscord;

import com.botdiscord.music.filamanager;
import dev.arbjerg.lavalink.client.player.Track;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.ArrayList;
import java.util.List;

public class Stop implements Botcommand {
    @Override
    public String getName() { return "stop"; }

    @Override
    public String getDescription() { return "Para a música e limpa a fila."; }

    @Override
    public List<OptionData> getOptions() { return new ArrayList<>(); }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        filamanager.limpar(event.getGuild().getIdLong());
        Main.lavalinkClient.getOrCreateLink(event.getGuild().getIdLong())
                .createOrUpdatePlayer().setTrack((Track) null).subscribe();
        event.reply("Fila limpa.").queue();
    }
}