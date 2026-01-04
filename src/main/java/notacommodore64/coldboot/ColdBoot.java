package notacommodore64.coldboot;

import net.minecraft.world.level.block.Blocks;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(ColdBoot.MODID)
public class ColdBoot {
    public static final String MODID = "coldboot";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ColdBoot(IEventBus modBus, ModContainer modContainer) {
        LOGGER.info("r");
        Register.BLOCKS.register(modBus);
        Register.ITEMS.register(modBus);
        Register.BLOCK_ENTITY_TYPES.register(modBus);
    }
}
