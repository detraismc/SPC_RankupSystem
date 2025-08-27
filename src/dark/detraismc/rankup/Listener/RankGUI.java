package dark.detraismc.rankup.Listener;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import dark.detraismc.rankup.RankupMain;
import dark.detraismc.rankup.RankupObject;
import net.md_5.bungee.api.ChatColor;
import net.milkbowl.vault.economy.Economy;

public class RankGUI implements Listener {

	RankupMain plugin = RankupMain.getInstance();
	
	public void RankupGUI(Player p) {
		
		Inventory GUI = Bukkit.createInventory(null, 45, plugin.rank_conf.gui_name);
		
		ItemStack Item_None = plugin.item_u.itemBuilder(plugin.rank_conf.item_none
				, false, plugin.rank_conf.item_none_model, "None");
    	for (int i=0;i<45;i++) {
    		GUI.setItem(i, Item_None);
    	}
    	
    	for (RankupObject rankups : plugin.rank_conf.rankupobject) {
    		ItemStack rankupsitem;
    		rankupsitem = plugin.item_u.itemBuilder(rankups.getMaterial(), rankups.getItemname(), rankups.getItemLore()
    				, rankups.getGlowing(), rankups.getModel(), rankups.getTexture());
    		GUI.setItem(rankups.getSlot(), rankupsitem);
    	}
    	
    	p.openInventory(GUI);
    	
	}
	
	
	@EventHandler
    public void onInventoryClick(final InventoryClickEvent e) {
    	if (e.getView().getTitle().contains(plugin.rank_conf.gui_name)) {
            e.setCancelled(true);
            if (e.getCurrentItem() == null) return;
            if (plugin.rank_conf.slot.contains(e.getSlot())) {
            	Player p = (Player) e.getWhoClicked();
            	RankupObject objek = new RankupObject();
            	Economy eco = plugin.econ.getEconomy();
            	for (RankupObject obb : plugin.rank_conf.rankupobject) {
            		if (obb.getSlot() == e.getSlot()) objek = obb;
            	}
            	if (eco.getBalance(p) >= objek.getMoneycost()) {
	            	if (plugin.plugin_u.getPlaytime(p) >= objek.getPlaytimecost()) {
	            		boolean masuk = false;
	            		if (objek.getPerm().contains("None")) masuk = true;
	            		if (p.hasPermission(objek.getPerm())) masuk = true;
	            		if (masuk) {
	            			ConsoleCommandSender console = Bukkit.getServer().getConsoleSender();
	            			eco.withdrawPlayer(p, objek.getMoneycost());
	            			p.sendMessage(ChatColor.RED + "- " + objek.getMoneycost() + " SPD");
	            			for (String cmd : objek.getCmd()) {
	            				if (cmd.contains("[delay]")) {
	            					Bukkit.getScheduler().runTaskLater(plugin, () -> {
	            						Bukkit.dispatchCommand(console, cmd.replace("%player%", p.getName()).replace("[delay]", ""));
	            		            }, 20L);
	            				} else if (cmd.contains("[delay2]")) {
	            					Bukkit.getScheduler().runTaskLater(plugin, () -> {
	            						Bukkit.dispatchCommand(console, cmd.replace("%player%", p.getName()).replace("[delay2]", ""));
	            		            }, 40L);
	            				} else if (cmd.contains("[delay3]")) {
	            					Bukkit.getScheduler().runTaskLater(plugin, () -> {
	            						Bukkit.dispatchCommand(console, cmd.replace("%player%", p.getName()).replace("[delay3]", ""));
	            		            }, 60L);
	            				} else {
	            					Bukkit.dispatchCommand(console, cmd.replace("%player%", p.getName()));
	            				}
	            			}
	            			Bukkit.broadcastMessage(plugin.lang.lang_rankup_broadcast
	            					.replace("%player%", p.getName()).replace("%rank%", objek.getItemname()));
	            			plugin.gui_rankup.RankupGUI((Player) e.getWhoClicked());
	            			p.getWorld().playSound(p.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1, 1);
	            		} else {
	            			p.sendMessage(plugin.rank_conf.lang_noperm);
	            			p.getWorld().playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO, 1, 1);
	            		}
	            	} else {
	            		p.sendMessage(plugin.rank_conf.lang_noplaytime);
	            		p.getWorld().playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO, 1, 1);
	            	}
            	} else {
            		p.sendMessage(plugin.rank_conf.lang_nomoney);
            		p.getWorld().playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO, 1, 1);
            	}
            	
            }
    	}
    }
	
}
