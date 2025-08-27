package dark.detraismc.rankup;

public class RankupLang {

	RankupMain plugin;
	
	public String prefix;
	public String lang_config_reload;
	public String lang_rankup_broadcast;
	public String lang_only_player;
	
	public RankupLang(RankupMain plugin){
		this.plugin = plugin;
		prefix = plugin.getConfig().getString("Prefix").replace("&", "§");
		lang_config_reload = plugin.getConfig().getString("Config-Reload").replace("&", "§").replace("%prefix%", prefix);
		lang_only_player = plugin.getConfig().getString("Only-Player").replace("&", "§").replace("%prefix%", prefix);
		lang_rankup_broadcast = plugin.getConfig().getString("Rankup-Broadcast").replace("&", "§").replace("%prefix%", prefix);
		
	}
	
	
	
	
}
