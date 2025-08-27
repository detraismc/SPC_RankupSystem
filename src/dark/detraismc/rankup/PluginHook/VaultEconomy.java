package dark.detraismc.rankup.PluginHook;

import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;

import dark.detraismc.rankup.RankupMain;
import net.milkbowl.vault.economy.Economy;

public class VaultEconomy {
	
	RankupMain plugin;
	
	public VaultEconomy(RankupMain plugin){
		this.plugin = plugin;
	}
	
	private Economy econ;
	
	
	public boolean setupEconomy() {
        if (Bukkit.getPluginManager().getPlugin("Vault") == null) {
            return false;
        }

        RegisteredServiceProvider<Economy> rsp = plugin.getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        } else {
        	this.econ = rsp.getProvider();
            return true;
        }
    }
	
	public Economy getEconomy() {
        return this.econ;
    }

}
