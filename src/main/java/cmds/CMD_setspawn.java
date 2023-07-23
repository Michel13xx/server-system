package cmds;

import java.io.File;
import java.io.IOException;

import de.michel13xx.serversystem.ServerSystem.Main;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

public class CMD_setspawn implements CommandExecutor {
    public CMD_setspawn() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            System.out.println(Main.prefix + "§cDu musst ein Spieler sein!");
            return true;
        } else {
            Player p = (Player)sender;
            if (!p.hasPermission("serversystem.setspawn")) {
                p.sendMessage(Main.prefix + Main.noperms);
                return true;
            } else {
                File ordner = new File("plugins//serversystem");
                File file = new File("plugins//serversystem//spawn.yml");
                if (!ordner.exists()) {
                    ordner.mkdir();
                }

                if (!file.exists()) {
                    try {
                        file.createNewFile();
                    } catch (IOException var23) {
                        p.sendMessage(Main.prefix + "§cDer Ordner konnte nicht erstellt werden");
                    }
                }

                YamlConfiguration cfg = YamlConfiguration.loadConfiguration(file);
                Location loc = p.getLocation();
                double x = loc.getX();
                double y = loc.getY();
                double z = loc.getZ();
                double yaw = (double)loc.getYaw();
                double pitch = (double)loc.getPitch();
                String worldname = loc.getWorld().getName();
                cfg.set("X", x);
                cfg.set("Y", y);
                cfg.set("Z", z);
                cfg.set("Yaw", yaw);
                cfg.set("Pitch", pitch);
                cfg.set("Worldname", worldname);

                try {
                    cfg.save(file);
                } catch (IOException var22) {
                    var22.printStackTrace();
                }

                p.playSound(p.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 3.0F, 2.0F);
                p.sendMessage(Main.prefix + "§6Du hast erfolgreich den Spawn punkt gesetzt!");
                return true;
            }
        }
    }
}
