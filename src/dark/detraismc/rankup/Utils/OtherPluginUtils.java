package dark.detraismc.rankup.Utils;

import org.bukkit.entity.Player;

import dark.detraismc.rankup.RankupMain;
import me.clip.placeholderapi.PlaceholderAPI;

public class OtherPluginUtils {

	RankupMain plugin = RankupMain.getInstance();
	
	
	public int getPlaytime(Player p) {
		return Integer.parseInt(PlaceholderAPI.setPlaceholders(p, "%cmi_user_playtime_hoursf%")); 
	}
	
	public String getRank(Player p) {
		return PlaceholderAPI.setPlaceholders(p, "%luckperms_primary_group_name%");
	}
	
	public int getGPClaim(Player p) {
		return Integer.parseInt(PlaceholderAPI.setPlaceholders(p, "%griefprevention_bonusclaims%")); 
	}
	
}
