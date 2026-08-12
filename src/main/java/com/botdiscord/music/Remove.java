package com.botdiscord;

import com.botdiscord.music.filamanager;
import dev.arbjerg.lavalink.client.player.Track;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.ArrayList;
import java.util.List;

public class Remove implements Botcommand {
    @Override
    public String getName() { return "remove"; }

    @Override
    public String getDescription() { return "Remove uma música da fila pela posição."; }

    @Override
    public List<OptionData> getOptions() {
        List<OptionData> options = new ArrayList<>();
        options.add(new OptionData(OptionType.INTEGER, "posicao", "Posição na fila (1 = primeira)", true));
        return options;
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        long posicao = event.getOption("posicao").getAsLong();
        Track removida = filamanager.remover(event.getGuild().getIdLong(), (int) (posicao - 1));

        if (removida == null) {
            event.reply("Posição inválida.").setEphemeral(true).queue();
        } else {
            event.reply("Removido: **" + removida.getInfo().getTitle() + "**").queue();
        }
    }
}