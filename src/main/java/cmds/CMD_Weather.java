package cmds;

import de.michel13xx.serversystem.ServerSystem.Main;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CMD_Weather implements CommandExecutor {
    public CMD_Weather() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player p = (Player)sender;
        if (p.hasPermission("serversystem.weather")) {
            if (args.length == 1) {
                if (args[0].equalsIgnoreCase("sun")) {
                    p.getWorld().setStorm(false);
                    p.getWorld().setThundering(false);
                    p.sendMessage(Main.prefix + "§6Das Wetter ist jetzt sonnig");
                } else if (args[0].equalsIgnoreCase("rain")) {
                    p.getWorld().setStorm(true);
                    p.getWorld().setThundering(false);
                    p.sendMessage(Main.prefix + "§6Das Wetter ist jetzt regnerisch");
                } else {
                    p.sendMessage(Main.prefix + "§cBitte benutze /weather <sun/rain>");
                }
            } else {
                p.sendMessage(Main.prefix + "§cBitte benutze /weather <sun/rain>");
            }
        } else {
            p.sendMessage(Main.prefix + Main.noperms);
        }

        return true;
    }
}
