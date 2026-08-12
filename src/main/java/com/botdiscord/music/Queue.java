package com.botdiscord;

import com.botdiscord.music.filamanager;
import dev.arbjerg.lavalink.client.player.Track;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class Queue implements Botcommand {
    @Override
    public String getName() { return "queue"; }

    @Override
    public String getDescription() { return "Mostra a fila de músicas."; }

    @Override
    public List<OptionData> getOptions() { return new ArrayList<>(); }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        List<Track> fila = filamanager.listar(event.getGuild().getIdLong());

        EmbedBuilder embed = new EmbedBuilder().setColor(Color.CYAN).setTitle("Fila de músicas");

        if (fila.isEmpty()) {
            embed.setDescription("Nenhuma música na fila.");
        } else {
            StringBuilder sb = new StringBuilder();
            int limite = Math.min(fila.size(), 10);
            for (int i = 0; i < limite; i++) {
                sb.append(i + 1).append(". ").append(fila.get(i).getInfo().getTitle()).append("\n");
            }
            if (fila.size() > 10) {
                sb.append("... e mais ").append(fila.size() - 10).append(" música(s)");
            }
            embed.setDescription(sb.toString());
        }

        event.replyEmbeds(embed.build()).queue();
    }
}