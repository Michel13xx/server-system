package cmds;

import de.michel13xx.serversystem.ServerSystem.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class CMD_Hat implements CommandExecutor {
    public CMD_Hat() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player p = (Player)sender;
        if (p.hasPermission("serversystem.hat")) {
            if (args.length == 0) {
                ItemStack item = p.getItemInHand();
                p.getInventory().setHelmet(item);
                p.sendMessage(Main.prefix + "§6Dein Kopf wurde verändert");
            } else {
                p.sendMessage(Main.prefix + "§cBitte benutze nur /hat");
            }
        } else {
            p.sendMessage(Main.prefix + Main.noperms);
        }

        return true;
    }
}
