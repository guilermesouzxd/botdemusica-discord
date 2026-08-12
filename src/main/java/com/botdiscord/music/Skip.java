package com.botdiscord;

import com.botdiscord.Main;
import com.botdiscord.music.filamanager;
import dev.arbjerg.lavalink.client.Link;
import dev.arbjerg.lavalink.client.player.Track;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.ArrayList;
import java.util.List;

public class Skip implements Botcommand {
    @Override
    public String getName() { return "skip"; }

    @Override
    public String getDescription() { return "Pula para a próxima música."; }

    @Override
    public List<OptionData> getOptions() { return new ArrayList<>(); }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        Link link = Main.lavalinkClient.getOrCreateLink(event.getGuild().getIdLong());
        Track proxima = filamanager.proxima(event.getGuild().getIdLong());

        if (proxima != null) {
            link.createOrUpdatePlayer().setTrack(proxima).subscribe();
            event.reply("Pulado. Tocando: **" + proxima.getInfo().getTitle() + "**").queue();
        } else {
            link.createOrUpdatePlayer().setTrack((Track) null).subscribe();
            event.reply("Pulado. Fila vazia agora.").queue();
        }
    }
}