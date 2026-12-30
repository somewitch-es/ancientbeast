package com.ancientbeast;

import com.mojang.logging.LogUtils;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import org.slf4j.Logger;

/**
 * 古兽肉排（Ancient Beast Steak）模组入口。
 */
@Mod(AncientBeastMod.MODID)
public class AncientBeastMod {
    public static final String MODID = "ancientbeast";
    public static final Logger LOGGER = LogUtils.getLogger();

    /** 物品注册表 */
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    /**
     * 古兽肉排：恢复 4 点饥饿值、3 点饱和度。
     * 饱和度换算公式：饱和度 = 饥饿值 × saturationModifier × 2，
     * 所以 4 × 0.375 × 2 = 3。
     */
    public static final DeferredItem<Item> ANCIENT_BEAST_STEAK = ITEMS.registerSimpleItem(
            "ancient_beast_steak",
            properties -> properties.food(new FoodProperties.Builder()
                    .nutrition(4)
                    .saturationModifier(0.375F)
                    .build()));

    public AncientBeastMod(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        modEventBus.addListener(this::addCreative);
    }

    /** 把古兽肉排放进原版的「食物与饮品」创造模式物品栏 */
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ANCIENT_BEAST_STEAK);
        }
    }
}
