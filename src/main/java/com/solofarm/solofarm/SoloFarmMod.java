package com.solofarm.solofarm;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredItem;
import net.minecraftforge.registries.DeferredRegister;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

/**
 * Punto de entrada del mod SoloFarm.
 * Por ahora: un item del Sistema y el comando /sistema para ver el estado.
 */
@Mod(SoloFarmMod.MOD_ID)
public class SoloFarmMod {

    public static final String MOD_ID = "solofarm";

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);

    /** Item de ejemplo: la Piedra del Sistema. */
    public static final DeferredItem<Item> PIEDRA_SISTEMA =
            ITEMS.registerSimpleItem("piedra_sistema");

    public SoloFarmMod(IEventBus modBus) {
        ITEMS.register(modBus);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                literal("sistema")
                        .executes(ctx -> {
                            ctx.getSource().sendSuccess(
                                    () -> Component.literal("[Sistema] Cazador registrado. Rango E."), false);
                            return 1;
                        })
                        .then(literal("saludo")
                                .then(argument("nombre", StringArgumentType.word())
                                        .executes(ctx -> {
                                            String nombre = StringArgumentType.getString(ctx, "nombre");
                                            ctx.getSource().sendSuccess(
                                                    () -> Component.literal("[Sistema] Bienvenido, " + nombre + "."), false);
                                            return 1;
                                        }))));
    }
}
