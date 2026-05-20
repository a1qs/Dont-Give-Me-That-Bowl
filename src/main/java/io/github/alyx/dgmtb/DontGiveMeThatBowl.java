package io.github.alyx.dgmtb;

import com.mojang.logging.LogUtils;
import io.github.alyx.dgmtb.event.OnItemUseFinish;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;



@Mod(DontGiveMeThatBowl.MODID)
public class DontGiveMeThatBowl {
    public static final String MODID = "dgmtb";
    public static final Logger LOGGER = LogUtils.getLogger();


    public DontGiveMeThatBowl(IEventBus modEventBus, ModContainer modContainer) {
        NeoForge.EVENT_BUS.register(OnItemUseFinish.class);
    }

    public static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(MODID, name);
    }
}
