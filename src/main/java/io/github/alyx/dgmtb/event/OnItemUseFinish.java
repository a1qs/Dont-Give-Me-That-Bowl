package io.github.alyx.dgmtb.event;

import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;


public class OnItemUseFinish {

    @SubscribeEvent
    public static void onEatFood(LivingEntityUseItemEvent.Finish event) {
        if (event.getResultStack().getItem() == Items.BOWL) {
            event.setResultStack(Items.AIR.getDefaultInstance());
        }
    }
}
