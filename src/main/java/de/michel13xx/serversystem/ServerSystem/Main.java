package de.michel13xx.serversystem.ServerSystem;

import cmds.*;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    public static String prefix = "§4[§3System§4]§7";
    public static String noperms = "§cJa Klar,als  ob du das könntest 0,o";

    @Override
    public void onEnable() {
        // Plugin startup logic
        Bukkit.getConsoleSender().sendMessage("§1------------------------------");
        Bukkit.getConsoleSender().sendMessage("§2Server System Von Michel ");
        Bukkit.getConsoleSender().sendMessage("§2Wurde geladen ...");
        Bukkit.getConsoleSender().sendMessage("§2");
        Bukkit.getConsoleSender().sendMessage("§1------------------------------")   ;

    }
    public void registerCMD() {
        this.getCommand("heal").setExecutor(new CMD_Heal());
        this.getCommand("feed").setExecutor(new CMD_Feed());
        this.getCommand("gamemode").setExecutor(new CMD_Gamemode());
        this.getCommand("invsee").setExecutor(new CMD_Invsee());
        this.getCommand("repair").setExecutor(new CMD_Repair());
        this.getCommand("weather").setExecutor(new CMD_Weather());
        this.getCommand("spawn").setExecutor(new CMD_Spawn());
        this.getCommand("setspawn").setExecutor(new CMD_setspawn());
        this.getCommand("warp").setExecutor(new CMD_Warp());
        this.getCommand("gm").setExecutor(new CMD_Gamemode());
        this.getCommand("gamemode").setExecutor(new CMD_Gamemode());
        getServer().getPluginManager().registerEvents(new ConectionListener(),this);
        this.getCommand("gamemode").setExecutor(new GamemodeCommand());
        Bukkit.getPluginManager().registerEvents(this,this);
        Bukkit.getPluginManager().registerEvents(new chatEvent() , this);
        getCommand("essen").setExecutor(new CMD_Feed(();
        getCommand("Kopf").setExecutor(new Kopf());
        getCommand("Food").setExecutor(new CMD_Feed(());
        getCommand("fly").setExecutor(new FlyCommand());
        getCommand("night").setExecutor(new night());
        getCommand("Tag").setExecutor(new Tag());
        getCommand("System").setExecutor(new system());
        getCommand("day").setExecutor(new day());
        getCommand("banid").setExecutor(new BanId());
        getCommand("Tell").setExecutor(new Tell());
        getCommand("msg").setExecutor(new Tell());
        getCommand("unterstützung").setExecutor(new spenden());
        getCommand("dc").setExecutor(new Discord());
        getCommand("discord").setExecutor(new Discord());
        getCommand("Spenden").setExecutor(new spenden());
        getCommand("Server").setExecutor(new Server());

        new Broadcaster(this).startBroadcast();
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
