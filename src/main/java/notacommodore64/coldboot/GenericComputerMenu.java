package notacommodore64.coldboot;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

public class GenericComputerMenu extends AbstractContainerMenu {
    public GenericComputerMenu(int containerId, Inventory playerInv) {
        super(Register.GENERIC_COMPUTER_MENU.get(), containerId);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return null;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }


}
