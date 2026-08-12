package com.botdiscord;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.ArrayList;
import java.util.List;

public class pingpong implements Botcommand {
    @Override
    public String getName() {
        return "ping";
    }

    @Override
    public String getDescription() {
        return "Responde com Pong e a latência!";
    }

    @Override
    public List<OptionData> getOptions() {
        return new ArrayList<>(); // Sem argumentos extras por enquanto
    }

    @Override
    public void execute(SlashCommandInteractionEvent event) {
        long time = System.currentTimeMillis();

        // Envia uma resposta inicial rápida e atualiza calculando o tempo
        event.reply("Calculando...")
                .flatMap(v -> event.getHook().editOriginalFormat("pong q demorou: %d ms", System.currentTimeMillis() - time))
                .queue();
    }
}

