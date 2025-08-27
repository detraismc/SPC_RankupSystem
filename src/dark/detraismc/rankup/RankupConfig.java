package dark.detraismc.rankup;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Material;

public class RankupConfig {

	RankupMain plugin;
	
	public List<RankupObject> rankupobject;
	public Material item_none;
	public int item_none_model;
	public String gui_name;
	
	public String lang_nomoney;
	public String lang_noplaytime;
	public String lang_noperm;
	
	public List<Integer> slot;
	
	public RankupConfig (RankupMain plugin) {
		this.plugin = plugin;
		this.item_none = plugin.item_u.rankupGetMaterial("GUI-Item-None");
		this.item_none_model = plugin.getRankupConfig().getInt("GUI-Item-None-Model");
		this.gui_name = plugin.getRankupConfig().getString("GUI-Name").replace("&", "§")
				.replace("%prefix%", plugin.lang.prefix);
		this.lang_nomoney = plugin.getRankupConfig().getString("No-Money").replace("&", "§")
				.replace("%prefix%", plugin.lang.prefix);
		this.lang_noplaytime = plugin.getRankupConfig().getString("No-Playtime").replace("&", "§")
				.replace("%prefix%", plugin.lang.prefix);
		this.lang_noperm = plugin.getRankupConfig().getString("No-Perm").replace("&", "§")
				.replace("%prefix%", plugin.lang.prefix);
		
		this.rankupobject = new ArrayList<>();
		this.slot = new ArrayList<>();
		for(String path : plugin.getRankupConfig().getConfigurationSection("Rankup").getKeys(false)){
			
			int slot = Integer.parseInt(path);
			
			Material material = plugin.item_u.rankupGetMaterial("Rankup."+path+".Item-Material");
			
			int model = plugin.getRankupConfig().getInt("Rankup."+path+".Item-Model");
			
			String texture = plugin.getRankupConfig().getString("Rankup."+path+".Head-Texture");
			
			boolean glowing = plugin.getRankupConfig().getBoolean("Rankup."+path+".Glowing");
			
			String itemname = plugin.getRankupConfig().getString("Rankup."+path+".Item-Name")
					.replace("&", "§").replace("%prefix%", plugin.lang.prefix);
			
			List<String> itemlore = new ArrayList<>();
			for (String string : plugin.getRankupConfig().getStringList("Rankup."+path+".Lore")) {
				itemlore.add(string.replace("&", "§").replace("%prefix%", plugin.lang.prefix));
			}
			
			int moneycost = plugin.getRankupConfig().getInt("Rankup."+path+".Money-Cost");
			int playtimecost = plugin.getRankupConfig().getInt("Rankup."+path+".Playtime-Cost");
			
			String perm = plugin.getRankupConfig().getString("Rankup."+path+".Required-Permission");
			if (perm == null || perm == "") {
				perm = "None";
			}
			
			List<String> cmd = plugin.getRankupConfig().getStringList("Rankup."+path+".Command");
			
			
			RankupObject objek = new RankupObject();
			
			objek.setSlot(slot);
			objek.setMaterial(material);
			objek.setModel(model);
			objek.setTexture(texture);
			objek.setGlowing(glowing);
			objek.setItemname(itemname);
			objek.setItemlore(itemlore);
			objek.setMoneycost(moneycost);
			objek.setPerm(perm);
			objek.setCmd(cmd);
			objek.setPlaytimecost(playtimecost);
			
			
			this.rankupobject.add(objek);
			
			this.slot.add(slot);
			
			
		}
	}
	
}
