package dark.detraismc.rankup.Command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import dark.detraismc.rankup.RankupMain;
import net.md_5.bungee.api.ChatColor;

public class CommandRankup implements CommandExecutor {

	RankupMain plugin;

	public CommandRankup(RankupMain plugin) {
		this.plugin = plugin;
	}
	
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		final Player p;
		if (args.length == 0) {
			if (sender instanceof Player) {
				p = (Player) sender;
				plugin.gui_rankup.RankupGUI(p);
				return true;
			} else {
				p = null;
				sender.sendMessage(plugin.lang.lang_only_player);
				return true;
			}
		} else {
			if (args[0].contains("reload")) {
				plugin.configUpdate();
				sender.sendMessage(plugin.lang.lang_config_reload);
				return true;
			} else {
				sender.sendMessage(ChatColor.RED + "Unknown command");
			}
		}
		return true;
	}
}
