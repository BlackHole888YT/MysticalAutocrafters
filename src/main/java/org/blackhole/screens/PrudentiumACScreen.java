package org.blackhole.screens;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import org.blackhole.MysticalAutocrafters;
import org.blackhole.gui.gui_tiers.InferiumACMenu;
import org.blackhole.gui.gui_tiers.PrudentiumACMenu;

public class PrudentiumACScreen extends AbstractContainerScreen<PrudentiumACMenu> {

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(MysticalAutocrafters.MODID, "textures/gui/mystical_autocrafter_gui.png");

    public PrudentiumACScreen(PrudentiumACMenu menu, Inventory playerInv, Component title) {
        super(menu, playerInv, title);

        // Размеры твоей картинки интерфейса (стандарт 176х166)
        this.imageWidth = 176;
        this.imageHeight = 194;

        // Смещение надписи "Инвентарь" (чтобы она не наезжала на слоты)
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick); // Затемняет задний фон
        super.render(graphics, mouseX, mouseY, partialTick); // Рисует слоты и предметы
        this.renderTooltip(graphics, mouseX, mouseY); // Рисует подсказки при наведении на предмет

        // Тултип для энергии (показываем цифры при наведении на полоску)
        renderEnergyTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        // Вычисляем координаты X и Y, чтобы интерфейс был ровно по центру экрана
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        // 1. Рисуем главную текстуру (фон)
        graphics.blit(TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight);

        // 2. Рисуем Энергию
        renderEnergyBar(graphics, x, y);

        // 3. Рисуем Прогресс (Стрелочку)
        renderProgressArrow(graphics, x, y);
    }

    private void renderEnergyBar(GuiGraphics graphics, int x, int y) {
        int energy = this.menu.getEnergy();
        int maxEnergy = this.menu.getMaxEnergy();

        if (maxEnergy > 0 && energy > 0) {
            // Допустим, полоска энергии имеет высоту 50 пикселей. Считаем процент.
            int scale = (int) (((float) energy / maxEnergy) * 78);

            // Рисуем заполненную часть шкалы снизу вверх.
            graphics.blit(TEXTURE, x + 11, y + 17 + (78 - scale), 242, 178 + (78 - scale), 14, scale);
        }
    }

    private void renderProgressArrow(GuiGraphics graphics, int x, int y) {
        int progress = this.menu.getProgress();
        int maxProgress = this.menu.getMaxProgress();

        if (maxProgress > 0 && progress > 0) {
            int scale = (int) (((float) progress / maxProgress) * 22);

            // Рисуем заполненную стрелку слева направо.
            // X: 176, Y: 50 - это координаты белой стрелки на твоей картинке .png
            graphics.blit(TEXTURE, x + 107, y + 49, 234, 1, scale, 17);
        }
    }

    private void renderEnergyTooltip(GuiGraphics graphics, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        // Проверяем область: X от 11 до 25 (11+14), Y от 17 до 95 (17+78)
        if (mouseX >= x + 11 && mouseX <= x + 25 && mouseY >= y + 17 && mouseY <= y + 95) {
            Component text = Component.literal(this.menu.getEnergy() + " / " + this.menu.getMaxEnergy() + " FE");
            graphics.renderTooltip(this.font, text, mouseX, mouseY);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(this.font, this.title, this.titleLabelX, this.titleLabelY, 0x404040, false);
        graphics.drawString(this.font, this.playerInventoryTitle, this.inventoryLabelX, this.inventoryLabelY, 0x404040, false);
    }
}
