package notacommodore64.coldboot;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class GenericComputerScreen extends AbstractContainerScreen<GenericComputerMenu> {
    private static final ResourceLocation BACKGROUND = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/gui/demo_background.png");

    public GenericComputerScreen(GenericComputerMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);

        this.titleLabelX = 10;
        this.inventoryLabelX = 10;
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        if (this.minecraft != null) { //i genuinely cannot remember what this is for
            this.renderBackground(graphics, mouseX, mouseY, partialTicks);
        }
        graphics.blit(
                BACKGROUND,
                leftPos, topPos,        // screen x, y
                0, 0,                   // u, v in the texture
                imageWidth, imageHeight,// draw size
                256, 256                // texture atlas size
        );
        super.render(graphics, mouseX, mouseY, partialTicks);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTicks, int mouseX, int mouseY) {
    }
}
