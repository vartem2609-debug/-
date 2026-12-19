package com.undoo.tsbjjs.character;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class PlayerCombatData {
    private static final Map<UUID, State> STATES = new ConcurrentHashMap<>();

    private PlayerCombatData() {}

    private static State state(UUID id) {
        return STATES.computeIfAbsent(id, ignored -> new State());
    }

    public static String getSelected(UUID player) {
        return state(player).selected;
    }

    public static void select(UUID player, String characterId) {
        if (CharacterRegistry.all().stream().anyMatch(c -> c.id().equals(characterId))) {
            State state = state(player);
            state.selected = characterId;
            state.awakening = 0;
            state.awakened = false;
            state.cooldowns.clear();
        }
    }

    public static int getAwakening(UUID player) {
        return state(player).awakening;
    }

    public static boolean isAwakened(UUID player) {
        return state(player).awakened;
    }

    public static void addAwakening(UUID player, int amount) {
        State state = state(player);
        if (!state.awakened) state.awakening = Math.min(100, state.awakening + amount);
    }

    public static boolean activateAwakening(UUID player) {
        State state = state(player);
        if (state.awakening < 100 || state.awakened) return false;
        state.awakened = true;
        state.awakening = 0;
        state.cooldowns.clear();
        return true;
    }

    public static long cooldownUntil(UUID player, int ability) {
        return state(player).cooldowns.getOrDefault(ability, 0L);
    }

    public static void setCooldown(UUID player, int ability, long tick) {
        state(player).cooldowns.put(ability, tick);
    }

    public static void reset(UUID player) {
        STATES.remove(player);
    }

    private static final class State {
        private String selected = "tsb_strongest_hero";
        private int awakening;
        private boolean awakened;
        private final Map<Integer, Long> cooldowns = new ConcurrentHashMap<>();
    }
}
