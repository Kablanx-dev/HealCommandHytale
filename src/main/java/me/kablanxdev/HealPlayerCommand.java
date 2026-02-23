package me.kablanxdev;

import java.util.logging.Level;

import javax.annotation.Nullable;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import static com.hypixel.hytale.logger.HytaleLogger.getLogger;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractTargetPlayerCommand;
import com.hypixel.hytale.server.core.modules.entitystats.EntityStatMap;
import com.hypixel.hytale.server.core.modules.entitystats.EntityStatValue;
import com.hypixel.hytale.server.core.modules.entitystats.asset.DefaultEntityStatTypes;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

public class HealPlayerCommand extends AbstractTargetPlayerCommand {

    public HealPlayerCommand() {
        super("healplayer", "Cura al jugador objetivo.");
    }

    @Override
    protected void execute(CommandContext context, @Nullable Ref<EntityStore> sourceRef, Ref<EntityStore> targetRef,
            PlayerRef targetPlayer, World world, Store<EntityStore> store) {

        String senderName = "Consola";
        if (sourceRef != null) {
            Store<EntityStore> sourceStore = sourceRef.getStore();
            PlayerRef senderPlayer = sourceStore.getComponent(sourceRef, PlayerRef.getComponentType());

            if (senderPlayer != null) {
                senderName = senderPlayer.getUsername();
            }
        }
        EntityStatMap stats = store.getComponent(targetRef, EntityStatMap.getComponentType());
        if (stats == null) {
            context.sendMessage(Message.raw("El objetivo no existe."));
            return;
        }

        int healthIdx = DefaultEntityStatTypes.getHealth();
        EntityStatValue health = stats.get(healthIdx);
        if (health == null) {
            context.sendMessage(Message.raw("El objetivo no existe."));
            return;
        }

        stats.addStatValue(healthIdx, health.getMax() - health.get());

        // Notify the target

        targetPlayer.sendMessage(Message.raw("Has sido curado por " + senderName + "!"));
        getLogger().at(Level.INFO)
                .log("El jugador " + targetPlayer + " ha sido curado por " + senderName + "!");
    }
}
