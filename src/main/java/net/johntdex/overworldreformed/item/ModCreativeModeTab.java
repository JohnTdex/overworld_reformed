package net.johntdex.overworldreformed.item;

import net.johntdex.overworldreformed.OverworldReformed;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, OverworldReformed.MODID);

    public static final Supplier<CreativeModeTab> OVERWORLD_REFORMED_TAB = CREATIVE_MODE_TABS.register("overworld_reformed", () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.RAW_TITANIUM.get()))
            .title(Component.translatable("creativetab.overworldreformed.overworld_reformed"))
            .displayItems(((itemDisplayParameters, output) -> {
                output.accept(ModItems.RAW_TITANIUM);
                output.accept(ModItems.RAW_SILVER);
                output.accept(ModItems.SILVER_INGOT);
                output.accept(ModItems.TITANIUM_INGOT);
            }))
            .build());

    public static void register(IEventBus bus) {
        CREATIVE_MODE_TABS.register(bus);
    }
}

