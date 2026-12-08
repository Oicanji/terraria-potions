package com.oicanji.terrariapotions.client;

import com.oicanji.terrariapotions.network.ChooseWormholePayload;
import com.oicanji.terrariapotions.network.WormholePlayer;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;

public class WormholeScreen extends Screen {
    private static final int VISIBLE = 8;
    private static final int BUTTON_WIDTH = 180;
    private static final int BUTTON_HEIGHT = 20;
    private final List<WormholePlayer> players;
    private int scroll;

    public WormholeScreen(List<WormholePlayer> players) {
        super(Component.translatable("screen.terrariapotions.wormhole"));
        this.players = List.copyOf(players);
    }

    @Override
    protected void init() {
        layout();
    }

    private void layout() {
        clearWidgets();
        int shown = Math.min(VISIBLE, this.players.size());
        int x = (this.width - BUTTON_WIDTH) / 2;
        int y = (this.height - shown * (BUTTON_HEIGHT + 4)) / 2;
        for (int row = 0; row < shown; row++) {
            int index = row + this.scroll;
            if (index >= this.players.size()) {
                break;
            }
            WormholePlayer entry = this.players.get(index);
            addRenderableWidget(Button.builder(Component.literal(entry.name()), button -> choose(entry.id()))
                    .bounds(x, y + row * (BUTTON_HEIGHT + 4), BUTTON_WIDTH, BUTTON_HEIGHT)
                    .build());
        }
    }

    private void choose(UUID id) {
        PacketDistributor.sendToServer(new ChooseWormholePayload(id));
        onClose();
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        int max = Math.max(0, this.players.size() - VISIBLE);
        int next = this.scroll - (int) Math.signum(scrollY);
        next = Math.max(0, Math.min(max, next));
        if (next != this.scroll) {
            this.scroll = next;
            layout();
        }
        return true;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 24, 0xFFFFFF);
        if (this.players.isEmpty()) {
            graphics.drawCenteredString(this.font, Component.translatable("screen.terrariapotions.wormhole.empty"), this.width / 2, this.height / 2, 0xC0C0C0);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
