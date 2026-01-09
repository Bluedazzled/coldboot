package notacommodore64.coldboot;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@Mod(value = ColdBoot.MODID, dist = Dist.CLIENT)
@EventBusSubscriber
public class ColdBootClient {
    public ColdBootClient(IEventBus bus) {

    }
    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(Register.GENERIC_COMPUTER_MENU.get(), GenericComputerScreen::new);
    }
}
