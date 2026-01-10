package notacommodore64.coldboot;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class GenericComputerScreen extends AbstractContainerScreen<GenericComputerMenu> {
    private static final ResourceLocation BACKGROUND = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/gui/demo_background.png");

    public GenericComputerScreen(GenericComputerMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        this.titleLabelX = 10;
    }

    @Override
    protected void init() {
        super.init();

        MutableComponent exampleString = Component.literal("example");

        this.addRenderableWidget(new EditBox(
                this.font,
                leftPos + 2, topPos + 20,
                150,
                20,
                Component.literal("example")
        ));

        this.addRenderableWidget(new StringWidget(
                this.leftPos + 2, this.topPos + 40,
                font.width(exampleString), 9,
                exampleString, this.font
        ));


        this.addRenderableWidget(Button.builder(
                Component.literal("example"),
                button -> {
                    ColdBoot.LOGGER.info(exampleString.toString());
                }).bounds(
                    leftPos + 2, topPos + 60,
                    font.width(exampleString) + 4, 12
                ).build()
        );
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        super.render(graphics, mouseX, mouseY, partialTicks);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString( //"oh but why didn't you do this in the construc-" because i didn't feel like it ok bro
                this.font,
                this.title,
                this.titleLabelX, this.titleLabelY,
                0xFF0000, true //color, then drop shadow because we're cool like that
        );
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTicks, int mouseX, int mouseY) {
        graphics.blit(
            BACKGROUND,
            leftPos, topPos,        // screen x, y
            0, 0,             // u, v in the texture
            imageWidth, imageHeight,// draw size
            256, 256                // texture atlas size
    );
    }
}
