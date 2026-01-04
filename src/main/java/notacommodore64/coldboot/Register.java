package notacommodore64.coldboot;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class Register {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ColdBoot.MODID);
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ColdBoot.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ColdBoot.MODID);

    public static final DeferredBlock<Block> GENERIC_COMPUTER_BLOCK = BLOCKS.register("generic_computer_block", () -> new Block(
            BlockBehaviour.Properties.of()
    ));
    public static final Supplier<BlockItem> GENERIC_COMPUTER_ITEM = ITEMS.registerSimpleBlockItem("generic_computer_item", GENERIC_COMPUTER_BLOCK);

    public static final Supplier<BlockEntityType<GenericComputer>> GENERIC_COMPUTER = BLOCK_ENTITY_TYPES.register(
            "generic_computer",
            () -> BlockEntityType.Builder.of(
                    GenericComputer::new,
                    GENERIC_COMPUTER_BLOCK.get()
            ).build(null)
    );
}
