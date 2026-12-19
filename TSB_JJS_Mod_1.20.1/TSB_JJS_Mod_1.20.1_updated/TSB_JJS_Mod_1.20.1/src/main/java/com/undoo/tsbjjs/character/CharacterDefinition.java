package com.undoo.tsbjjs.character;

import java.util.List;

public record CharacterDefinition(
        String id,
        String name,
        String origin,
        String description,
        String passive,
        String[] abilities,
        String awakeningName,
        String[] awakenedAbilities,
        double m1Damage,
        double abilityDamageScale,
        int awakeningThreshold,
        boolean hasAwakenedMoves
) {
    public CharacterDefinition {
        abilities = abilities.clone();
        awakenedAbilities = awakenedAbilities.clone();
    }

    public List<String> abilityList() {
        return List.of(abilities);
    }

    public List<String> awakenedAbilityList() {
        return List.of(awakenedAbilities);
    }

    public String abilityName(int index, boolean awakened) {
        String[] source = awakened && hasAwakenedMoves ? awakenedAbilities : abilities;
        return source[Math.max(0, Math.min(source.length - 1, index))];
    }
}
