package notacommodore64.coldboot.blocks;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import notacommodore64.coldboot.ColdBoot;
import notacommodore64.coldboot.GenericComputerMenu;
import notacommodore64.coldboot.GenericComputerScreen;

public class GenericComputerBlock extends Block implements EntityBlock {
    public GenericComputerBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new GenericComputer(pos, state);
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && player instanceof ServerPlayer playerS) {
            playerS.openMenu(new SimpleMenuProvider(
                    (containerId, playerInventory, playerL) -> new GenericComputerMenu(containerId, playerInventory), Component.translatable("menu.title.coldboot.generic_computer")
            ));
        }
        return InteractionResult.SUCCESS;
    }
}
