package cmds;


import java.io.File;
import java.io.IOException;
import java.util.Iterator;

import de.michel13xx.serversystem.ServerSystem.Main;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

public class CMD_Warp implements CommandExecutor {
    private File file = new File("plugins/serversystem", "warps.yml");
    private FileConfiguration cfg;

    public CMD_Warp() {
        this.cfg = YamlConfiguration.loadConfiguration(this.file);
    }

    public boolean onCommand(CommandSender cs, Command cmd, String label, String[] args) {
        Player player = null;
        if (cs instanceof Player) {
            player = (Player)cs;
        }

        String str;
        if (label.equalsIgnoreCase("warp")) {
            if (player != null) {
                if (player.hasPermission("serversystem.warp")) {
                    if (args.length == 1) {
                        str = "warps." + args[0].toLowerCase() + ".";

                        try {
                            World w = Bukkit.getWorld(this.cfg.getString(str + "world"));
                            if (w == null) {
                                player.sendMessage(Main.prefix + "§cDiese Welt existiert nicht");
                                return true;
                            }

                            double x = this.cfg.getDouble(str + "x");
                            double y = this.cfg.getDouble(str + "y");
                            double z = this.cfg.getDouble(str + "z");
                            double yaw = this.cfg.getDouble(str + "yaw");
                            double pitch = this.cfg.getDouble(str + "pitch");
                            Location loc = new Location(w, x, y, z, (float)yaw, (float)pitch);
                            player.teleport(loc);
                            player.sendMessage(Main.prefix + "§2Du hast dich zum Warp §6" + args[0].toLowerCase() + "§2teleportiert");
                            player.playSound(player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 3.0F, 2.0F);
                        } catch (NullPointerException var21) {
                            cs.sendMessage(Main.prefix + "§7Der warp: §c" + args[0].toLowerCase() + " §7existiert nicht");
                        }
                    } else {
                        player.sendMessage(Main.prefix + "§cBitte benutze /warp <warpname>");
                    }
                } else {
                    player.sendMessage(Main.prefix + Main.noperms);
                }
            } else {
                cs.sendMessage(Main.prefix + "§cDu musst ein Spieler sein");
            }
        } else {
            String warp;
            if (label.equalsIgnoreCase("setwarp")) {
                if (player != null) {
                    if (player.hasPermission("serversystem.setwarp")) {
                        if (args.length == 1) {
                            Location loc = player.getLocation();
                            warp = "warps." + args[0].toLowerCase() + ".";
                            this.cfg.set(warp + "world", loc.getWorld().getName());
                            this.cfg.set(warp + "x", loc.getX());
                            this.cfg.set(warp + "y", loc.getY());
                            this.cfg.set(warp + "z", loc.getZ());
                            this.cfg.set(warp + "yaw", loc.getYaw());
                            this.cfg.set(warp + "pitch", loc.getPitch());

                            try {
                                this.cfg.save(this.file);
                                cs.sendMessage(Main.prefix + "§2Der Warp: §e" + args[0].toLowerCase() + " §2ist erfolgreich gesetzt worden");
                            } catch (IOException var20) {
                                var20.printStackTrace();
                            }
                        } else {
                            player.sendMessage(Main.prefix + "§cBitte benutze /setwarp <warpname>");
                        }
                    } else {
                        player.sendMessage(Main.prefix + Main.noperms);
                    }
                } else {
                    cs.sendMessage(Main.prefix + "§cDu musst ein Spieler sein!");
                }
            } else if (label.equalsIgnoreCase("delwarp")) {
                if (player.hasPermission("serversystem.delwarp")) {
                    if (args.length == 1) {
                        this.cfg.set("warps." + args[0].toLowerCase(), (Object)null);

                        try {
                            this.cfg.save(this.file);
                            cs.sendMessage(Main.prefix + "§2Der Warp: §e" + args[0].toLowerCase() + " §2wurde erfolgreich gelöscht");
                        } catch (IOException var19) {
                            var19.printStackTrace();
                        }
                    } else {
                        player.sendMessage(Main.prefix + "§cBitte benutze /delwarp <warpname>");
                    }
                } else {
                    player.sendMessage(Main.prefix + Main.noperms);
                }
            } else if (label.equalsIgnoreCase("warps") && player.hasPermission("serversystem.warps")) {
                str = "warps: ";

                for(Iterator var24 = this.cfg.getConfigurationSection("warps.").getKeys(false).iterator(); var24.hasNext(); str = str + warp + " ") {
                    warp = (String)var24.next();
                }

                cs.sendMessage(str);
            }
        }

        return false;
    }
}
