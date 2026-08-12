package com.botdiscord;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.ArrayList;
import java.util.List;

public class Volume implements Botcommand {
    @Override
    public String getName() { return "volume"; }

    @Override
    public String getDescription() { return "Ajusta o volume (0 a 150)."; }

    @Override
    public List<OptionData> getOptions() {
        List<OptionData> options = new ArrayList<>();
        options.add(new OptionData(OptionType.INTEGER, "nivel", "Volume de 0 a 150", true));
        return options;
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        long nivel = event.getOption("nivel").getAsLong();
        if (nivel < 0 || nivel > 150) {
            event.reply("O volume deve estar entre 0 e 150.").setEphemeral(true).queue();
            return;
        }
        Main.lavalinkClient.getOrCreateLink(event.getGuild().getIdLong())
                .createOrUpdatePlayer().setVolume((int) nivel).subscribe();
        event.reply("Volume ajustado para " + nivel + ".").queue();
    }
}