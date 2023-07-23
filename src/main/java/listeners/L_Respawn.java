package listeners;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerRespawnEvent;

import java.io.File;

public class L_Respawn implements Listener {
    public L_Respawn() {
    }

    @EventHandler
    public void onSpawn(PlayerRespawnEvent e) {
        Player p = e.getPlayer();
        File file = new File("plugins//serversystem//spawn.yml");
        if (file.exists()) {
            YamlConfiguration cfg = YamlConfiguration.loadConfiguration(file);
            Location loc = p.getLocation();
            double x = cfg.getDouble("X");
            double y = cfg.getDouble("Y");
            double z = cfg.getDouble("Z");
            double yaw = cfg.getDouble("Yaw");
            double pitch = cfg.getDouble("Pitch");
            String worldname = cfg.getString("Worldname");
            World welt = Bukkit.getWorld(worldname);
            loc.setX(x);
            loc.setY(y);
            loc.setZ(z);
            loc.setYaw((float)yaw);
            loc.setPitch((float)pitch);
            loc.setWorld(welt);
            e.setRespawnLocation(loc);
        }
    }
}
