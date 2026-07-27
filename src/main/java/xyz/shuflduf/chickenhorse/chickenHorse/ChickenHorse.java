package xyz.shuflduf.chickenhorse.chickenHorse;

import net.kyori.adventure.text.Component;

import java.util.Date;

import org.bukkit.Bukkit;
import org.bukkit.World.Environment;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.mvplugins.multiverse.core.MultiverseCoreApi;
import org.mvplugins.multiverse.core.world.options.CreateWorldOptions;

import com.mojang.brigadier.Command;

import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;

public class ChickenHorse extends JavaPlugin implements Listener {

  @Override
  public void onEnable() {
    Bukkit.getPluginManager().registerEvents(this, this);
    this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, commands -> {
      commands.registrar()
          .register(
              Commands.literal("chickenhorse")
                  .then(Commands.literal("start").executes(ctx -> {
                    MultiverseCoreApi.get().getWorldManager()
                        .createWorld(
                            CreateWorldOptions.worldName("test").environment(Environment.NORMAL)
                                .generator("VoidGen"));
                    ctx.getSource().getSender().sendMessage("made i hope");
                    return Command.SINGLE_SUCCESS;
                  }))
                  .then(Commands.literal("help").executes(ctx -> {
                    ctx.getSource().getSender().sendMessage("run start to start");
                    return Command.SINGLE_SUCCESS;
                  }))
                  .build());
    });
  }

  @EventHandler
  public void onPlayerJoin(PlayerJoinEvent event) {
    event.getPlayer().sendMessage(Component.text("Hello, " + event.getPlayer().getName() + "!"));
  }
}
// Plugin shutdown logic
