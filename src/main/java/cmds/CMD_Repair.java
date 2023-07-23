package cmds;


import de.michel13xx.serversystem.ServerSystem.Main;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class CMD_Repair implements CommandExecutor {
    public CMD_Repair() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player p = (Player)sender;
        if (p.hasPermission("essentials.repair")) {
            if (args.length == 0) {
                ItemStack item = p.getItemInHand();
                item.setDurability((short)0);
                p.getInventory().setItemInHand(item);
                p.playSound(p.getLocation(), Sound.BLOCK_ANVIL_USE, 3.0F, 2.0F);
                p.sendMessage(Main.prefix + "§6Dein Werkzeug/Waffe wurde repariert");
            } else {
                p.sendMessage(Main.prefix + "§cfalscher Syntax");
            }
        } else {
            p.sendMessage(Main.prefix + Main.noperms);
        }

        return true;
    }
}
