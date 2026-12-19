package com.undoo.tsbjjs.client;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class CombatAnimationState {
    private static final Map<UUID, Animation> ACTIVE = new ConcurrentHashMap<>();

    private CombatAnimationState() {}

    public static void punch(UUID player, int comboStep) {
        ACTIVE.put(player, new Animation(Kind.values()[Math.max(0, Math.min(3, comboStep - 1))], 9));
    }

    public static void ability(UUID player, int slot) {
        Kind kind = switch (slot) {
            case 1 -> Kind.DASH;
            case 2 -> Kind.LAUNCH;
            case 3 -> Kind.SLAM;
            default -> Kind.BURST;
        };
        ACTIVE.put(player, new Animation(kind, 14));
    }

    public static Animation get(UUID player) {
        return ACTIVE.get(player);
    }

    public static void tick() {
        ACTIVE.replaceAll((id, animation) -> animation.tick());
        ACTIVE.entrySet().removeIf(entry -> entry.getValue().remaining <= 0);
    }

    public enum Kind {
        JAB, CROSS, HOOK, UPPERCUT, DASH, LAUNCH, SLAM, BURST
    }

    public static final class Animation {
        private final Kind kind;
        private int remaining;
        private final int duration;

        private Animation(Kind kind, int duration) {
            this.kind = kind;
            this.remaining = duration;
            this.duration = duration;
        }

        private Animation tick() {
            remaining--;
            return this;
        }

        public Kind kind() { return kind; }
        public int remaining() { return remaining; }
        public float progress(float partialTick) {
            return Math.max(0.0F, Math.min(1.0F, 1.0F - (remaining - partialTick) / duration));
        }
    }
}
