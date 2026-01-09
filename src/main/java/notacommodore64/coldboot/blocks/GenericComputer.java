package notacommodore64.coldboot.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import static notacommodore64.coldboot.Register.GENERIC_COMPUTER;

public class GenericComputer extends BlockEntity {
    public GenericComputer(BlockPos pos, BlockState state) {
        super(GENERIC_COMPUTER.get(), pos, state);
    }
}
