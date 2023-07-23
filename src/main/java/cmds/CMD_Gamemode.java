package cmds;

import de.michel13xx.serversystem.ServerSystem.Main;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CMD_Gamemode implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender s, Command cmd, String l, String[] args) {
        if (s instanceof Player) {
            Player p = (Player) s;
            if (p.hasPermission("serversystem.gamemode")) {
                if (args.length == 0) {
                    p.sendMessage(Main.prefix + "§3  /gamemode 0 | 1 | 2 | 3 <Spieler>");
                } else if (args.length == 1) {

                    if (args[0].equalsIgnoreCase("0")) {
                        p.sendMessage(Main.prefix + "§3 Du bist nun im Gamemode§c: §c0");
                        p.setGameMode(GameMode.SURVIVAL);
                    } else if (args[0].equalsIgnoreCase("1")) {
                        if (p.hasPermission("serversystem.gamemode.1")){
                            p.sendMessage(Main.prefix + "§3 Du bist nun im Gamemode§c: §c1");
                            p.setGameMode(GameMode.CREATIVE);}
                    } else if (args[0].equalsIgnoreCase("2")){
                        if (p.hasPermission("serversystem.gamemode.2")){;
                            p.sendMessage(Main.prefix + "§3 Du bist nun im Gamemode§c: §c2");
                            p.setGameMode(GameMode.ADVENTURE);}
                    } else if (args[0].equalsIgnoreCase("3")){
                        if (p.hasPermission("serversystem.gamemode.3")){;
                            p.sendMessage(Main.prefix + "§3 Du bist nun im Gamemode§c: §c3");
                            p.setGameMode(GameMode.SPECTATOR);}
                    } else {
                        p.sendMessage(Main.prefix + "§3  /gamemode 0 | 1 | 2 | 3");
                    }

                    if (p.hasPermission("serversystem.gamemode.oder"));
                } else if (args.length == 2) {
                    Player t = Bukkit.getPlayer(args[1]);
                    if (t != null) {
                        if (args[0].equalsIgnoreCase("0")) {
                            p.sendMessage(Main.prefix + "§c Du hast §c" + args[1] + "§c Gamemode§c: §e0 §cgegeben!");
                            t.sendMessage(Main.prefix + "§3 Du bist nun im Gamemode§c: §c0");
                            t.setGameMode(GameMode.SURVIVAL);
                        } else if (args[0].equalsIgnoreCase("1")) {
                            p.sendMessage(Main.prefix + "§c Du hast §c" + args[1] + "§c Gamemode§c: §e1 §cgegeben!");
                            t.sendMessage(Main.prefix + "§3 Du bist nun im Gamemode§c: §c1");
                            t.setGameMode(GameMode.CREATIVE);
                        } else if (args[0].equalsIgnoreCase("2")) {
                            p.sendMessage(Main.prefix + "§c Du hast §c" + args[1] + "§c Gamemode§c: §e2 §cgegeben!");
                            t.sendMessage(Main.prefix + "§3 Du bist nun im Gamemode§c: §c2");
                            t.setGameMode(GameMode.ADVENTURE);
                        } else if (args[0].equalsIgnoreCase("3")) {
                            if (p.hasPermission("serversystem.gamemode.oder.3"));
                            p.sendMessage(Main.prefix + "§c Du hast §c" + args[1] + "§c Gamemode§c: §e3 §cgegeben!");
                            t.sendMessage(Main.prefix + "§3 Du bist nun im Gamemode§c: §c3");
                            t.setGameMode(GameMode.SPECTATOR);
                        } else {
                            p.sendMessage(Main.prefix + "§3  /gamemode 0 | 1 | 2 | 3");
                        }
                    } else {
                        p.sendMessage(Main.prefix + "§c Der Spieler ist leider nicht Online!");
                    }
                } else {
                    p.sendMessage(Main.prefix + "§3  /gamemode 0 | 1 | 2 | 3 <Spieler>");
                }
            } else {
                p.sendMessage(Main.prefix + "§cJa Klar,als  ob du das könntest 0,o");
            }
        }
        return false;
    }
}