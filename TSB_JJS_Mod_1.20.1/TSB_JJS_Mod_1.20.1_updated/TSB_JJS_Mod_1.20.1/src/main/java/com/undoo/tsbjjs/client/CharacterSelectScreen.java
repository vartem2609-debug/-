package com.undoo.tsbjjs.client;

import com.undoo.tsbjjs.character.CharacterDefinition;
import com.undoo.tsbjjs.character.CharacterRegistry;
import com.undoo.tsbjjs.network.CombatNetwork;
import com.undoo.tsbjjs.entity.FighterAvatarEntity;
import com.undoo.tsbjjs.entity.ModEntities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public class CharacterSelectScreen extends Screen {
    private final List<CharacterDefinition> allCharacters = new ArrayList<>(CharacterRegistry.all());
    private String category = "ALL";
    private int selectedIndex;
    private int scroll;
    private FighterAvatarEntity previewEntity;

    public CharacterSelectScreen() {
        super(Component.translatable("screen.tsb_jjs_mod.characters"));
    }

    private List<CharacterDefinition> visibleCharacters() {
        if (category.equals("ALL")) return allCharacters;
        return allCharacters.stream()
                .filter(character -> category.equals("TSB")
                        ? character.origin().startsWith("TSB")
                        : character.origin().startsWith("JJS"))
                .toList();
    }

    private CharacterDefinition selectedCharacter() {
        List<CharacterDefinition> visible = visibleCharacters();
        if (visible.isEmpty()) return allCharacters.get(0);
        selectedIndex = Math.max(0, Math.min(selectedIndex, visible.size() - 1));
        return visible.get(selectedIndex);
    }

    @Override
    protected void init() {
        super.init();
        if (Minecraft.getInstance().level != null) {
            previewEntity = new FighterAvatarEntity(ModEntities.FIGHTER_AVATAR.get(), Minecraft.getInstance().level);
        }
        int center = width / 2;
        addRenderableWidget(Button.builder(Component.literal("ALL"), button -> changeCategory("ALL"))
                .bounds(center - 150, 34, 90, 20).build());
        addRenderableWidget(Button.builder(Component.literal("TSB"), button -> changeCategory("TSB"))
                .bounds(center - 45, 34, 90, 20).build());
        addRenderableWidget(Button.builder(Component.literal("JJS"), button -> changeCategory("JJS"))
                .bounds(center + 60, 34, 90, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("gui.tsb_jjs_mod.select"), button -> {
            CharacterDefinition selected = selectedCharacter();
            ClientFighterState.select(selected.id());
            CombatNetwork.sendCharacterSelection(selected.id());
            onClose();
        }).bounds(center - 55, height - 30, 110, 20).build());

        String selectedId = ClientFighterState.selectedId();
        List<CharacterDefinition> visible = visibleCharacters();
        for (int i = 0; i < visible.size(); i++) {
            if (visible.get(i).id().equals(selectedId)) {
                selectedIndex = i;
                break;
            }
        }
    }

    private void changeCategory(String next) {
        category = next;
        selectedIndex = 0;
        scroll = 0;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics);
        graphics.drawCenteredString(font, title, width / 2, 12, 0xFFFFFF);

        int panelLeft = width / 2 - 300;
        int panelTop = 60;
        int panelBottom = height - 42;
        graphics.fill(panelLeft, panelTop, panelLeft + 600, panelBottom, 0xE010101A);
        graphics.fill(panelLeft + 205, panelTop + 8, panelLeft + 593, panelBottom - 8, 0xA91D2638);

        List<CharacterDefinition> visible = visibleCharacters();
        int rowHeight = 19;
        int listTop = panelTop + 10;
        int listBottom = panelBottom - 12;
        int maxRows = Math.max(1, (listBottom - listTop) / rowHeight);

        for (int i = 0; i < visible.size(); i++) {
            int y = listTop + i * rowHeight - scroll;
            if (y < listTop - rowHeight || y > listBottom) continue;
            CharacterDefinition character = visible.get(i);
            boolean selected = i == selectedIndex;
            if (selected) graphics.fill(panelLeft + 7, y - 2, panelLeft + 197, y + 15, 0xA85B4822);
            int color = selected ? 0xFFFFD56A : 0xFFE6EAF4;
            graphics.drawString(font, character.name(), panelLeft + 12, y, color, false);
        }

        CharacterDefinition current = selectedCharacter();
        int detailX = panelLeft + 215;
        int detailY = panelTop + 17;
        graphics.drawString(font, current.name(), detailX, detailY, 0xFFFFD56A, false);
        graphics.drawString(font, current.origin(), detailX, detailY + 15, 0xFF91BCEB, false);
        graphics.drawWordWrap(font, Component.literal(current.description()),
                detailX, detailY + 32, 260, 0xFFFFFFFF);
        graphics.drawWordWrap(font, Component.literal("Passive: " + current.passive()),
                detailX, detailY + 75, 260, 0xFF9ED7FF);

        int movesY = detailY + 112;
        graphics.drawString(font, "BASE MOVES", detailX, movesY, 0xFFFFD56A, false);
        for (int i = 0; i < 4; i++) {
            graphics.drawString(font, (i + 1) + ". " + current.abilities()[i],
                    detailX, movesY + 14 + i * 12, 0xFFFFFFFF, false);
        }
        int awakeningY = movesY + 70;
        graphics.drawString(font, (current.hasAwakenedMoves() ? "AWAKENING: " : "SPECIAL / BASE-ONLY: ")
                        + current.awakeningName(),
                detailX, awakeningY, 0xFFFF8B8B, false);
        if (current.hasAwakenedMoves()) {
            for (int i = 0; i < 4; i++) {
                graphics.drawString(font, (i + 1) + ". " + current.awakenedAbilities()[i],
                        detailX, awakeningY + 14 + i * 12, 0xFFE6D6F2, false);
            }
        } else {
            graphics.drawWordWrap(font, Component.literal("This moveset does not have a separate four-slot awakening kit."),
                    detailX, awakeningY + 16, 260, 0xFFE6D6F2);
        }
        if (previewEntity != null) {
            previewEntity.setCharacterId(current.id());
            InventoryScreen.renderEntityInInventoryFollowsMouse(
                    graphics, panelLeft + 535, panelTop + 165, 48, mouseX, mouseY, previewEntity);
        }
        graphics.drawString(font, "V: character menu  |  G: awakening",
                panelLeft + 12, panelBottom - 20, 0xFF9CAAC0, false);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int panelLeft = width / 2 - 300;
        int panelTop = 60;
        int listTop = panelTop + 10;
        int rowHeight = 19;
        if (mouseX >= panelLeft + 5 && mouseX <= panelLeft + 200
                && mouseY >= listTop && mouseY < height - 54) {
            int index = (int) ((mouseY - listTop + scroll) / rowHeight);
            if (index >= 0 && index < visibleCharacters().size()) selectedIndex = index;
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        int visibleHeight = Math.max(1, height - 116);
        int maxScroll = Math.max(0, visibleCharacters().size() * 19 - visibleHeight);
        scroll = Math.max(0, Math.min(maxScroll, scroll - (int) (delta * 38)));
        return true;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
