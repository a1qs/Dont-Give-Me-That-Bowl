package io.github.alyx.dgmtb;

import com.mojang.logging.LogUtils;
import io.github.alyx.dgmtb.event.OnItemUseFinish;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;


@Mod(DontGiveMeThatBowl.MODID)
public class DontGiveMeThatBowl {
    public static final String MODID = "dgmtb";
    public static final Logger LOGGER = LogUtils.getLogger();


    public DontGiveMeThatBowl() {
        MinecraftForge.EVENT_BUS.register(OnItemUseFinish.class);
    }

    public static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(MODID, name);
    }
}
