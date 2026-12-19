package com.undoo.tsbjjs.entity;

import com.undoo.tsbjjs.character.CharacterRegistry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;

public class FighterAvatarEntity extends PathfinderMob {
    private String characterId = "tsb_strongest_hero";

    public FighterAvatarEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        setNoAi(true);
        setPersistenceRequired();
    }

    public String getCharacterId() {
        return characterId;
    }

    public void setCharacterId(String id) {
        boolean exists = CharacterRegistry.all().stream().anyMatch(character -> character.id().equals(id));
        if (exists) {
            characterId = id;
            getPersistentData().putString("CharacterId", id);
        }
    }

    @Override
    protected void registerGoals() {
        // Stationary avatar used for model preview and training.
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("CharacterId", characterId);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("CharacterId")) setCharacterId(tag.getString("CharacterId"));
    }
}
