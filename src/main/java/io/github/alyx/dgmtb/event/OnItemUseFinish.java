package io.github.alyx.dgmtb.event;

import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;


public class OnItemUseFinish {

    @SubscribeEvent
    public static void onEatFood(LivingEntityUseItemEvent.Finish event) {
        if (event.getResultStack().getItem() == Items.BOWL) {
            event.setResultStack(Items.AIR.getDefaultInstance());
        }
    }
}
