package com.botdiscord.music;

import dev.arbjerg.lavalink.client.player.Track;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class filamanager {
    private static final Map<Long, Deque<Track>> filas = new HashMap<>();
    private static final int LIMITE_FILA = 50;

    public static boolean adicionar(long guildId, Track track) {
        Deque<Track> fila = filas.computeIfAbsent(guildId, id -> new ArrayDeque<>());
        if (fila.size() >= LIMITE_FILA) return false;
        fila.offer(track);
        return true;
    }

    public static Track proxima(long guildId) {
        Deque<Track> fila = filas.get(guildId);
        if (fila == null) return null;
        return fila.poll();
    }

    public static List<Track> listar(long guildId) {
        Deque<Track> fila = filas.get(guildId);
        return fila == null ? List.of() : List.copyOf(fila);
    }

    public static void limpar(long guildId) {
        Deque<Track> fila = filas.get(guildId);
        if (fila != null) fila.clear();
    }

    public static void embaralhar(long guildId) {
        Deque<Track> fila = filas.get(guildId);
        if (fila == null) return;
        List<Track> lista = new ArrayList<>(fila);
        Collections.shuffle(lista);
        fila.clear();
        fila.addAll(lista);
    }

    public static Track remover(long guildId, int index) {
        Deque<Track> fila = filas.get(guildId);
        if (fila == null) return null;
        List<Track> lista = new ArrayList<>(fila);
        if (index < 0 || index >= lista.size()) return null;
        Track removida = lista.remove(index);
        fila.clear();
        fila.addAll(lista);
        return removida;
    }
}