package net.funkpla.dontspawnonme;


import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class DontSpawnOnMeMod {

    public DontSpawnOnMeMod(IEventBus eventBus) {
        CommonClass.init();

    }
}