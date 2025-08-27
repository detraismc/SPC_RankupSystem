package dark.detraismc.rankup;

import java.io.File;
import java.io.IOException;

import org.bukkit.Bukkit;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import dark.detraismc.rankup.Command.CommandRankup;
import dark.detraismc.rankup.Listener.RankGUI;
import dark.detraismc.rankup.PluginHook.VaultEconomy;
import dark.detraismc.rankup.Utils.ItemUtils;
import dark.detraismc.rankup.Utils.MessageUtils;
import dark.detraismc.rankup.Utils.OtherPluginUtils;
public class RankupMain extends JavaPlugin {
	
	private static RankupMain instance;
	
	// Custom File Config
	private File rankupConfigFile;
    private FileConfiguration rankupConfig;
	
	//Deklarasi Kelas
	public MessageUtils msg;
	public ItemUtils item_u;
	public RankupLang lang;
	public RankupConfig rank_conf;
	public RankGUI gui_rankup;
	public OtherPluginUtils plugin_u;
	
	//Deklarasi plugin lain
	public VaultEconomy econ;
	
	@Override
	public void onEnable()
	{
		instance = this;
		this.saveDefaultConfig();
		createRankupConfig();
		
		//Register Class
		msg = new MessageUtils();
		item_u = new ItemUtils();
		lang = new RankupLang(this);
		rank_conf = new RankupConfig(this);
		gui_rankup = new RankGUI();
		plugin_u = new OtherPluginUtils();
		
		econ = new VaultEconomy(this);
		
		
		//Register Other Plugin
		
		if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") == null) {
            getLogger().warning("Could not find PlaceholderAPI! This plugin is required.");
            Bukkit.getPluginManager().disablePlugin(this);
        }
		if (!econ.setupEconomy()) {
            this.getLogger().severe("Disabled due to no Vault dependency found!");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }
		
		//Register Event
		this.registerEvents();
		
		//Register Command
		this.registerCommands();
		
	}
	
	@Override
	public void onDisable()
	{
		getLogger().info("Rankup has been disable!");
	}
	
	
	public static RankupMain getInstance() {
	      return instance;
	   }
	
	
	private void registerEvents() {
	      Bukkit.getPluginManager().registerEvents(gui_rankup, this);
	   }
	
	private void registerCommands() {
		this.getCommand("rankup").setExecutor(new CommandRankup(this));
	}
	
	
	// Update Config
	public void configUpdate() {
		this.reloadConfig();
		rankupConfig= new YamlConfiguration();
		try {
			rankupConfig.load(rankupConfigFile);
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
		
		lang = new RankupLang(this);
		rank_conf = new RankupConfig(this);
		gui_rankup = new RankGUI();
		
		
	}
	
	
	// Custom Config
	public FileConfiguration getRankupConfig() {
        return this.rankupConfig;
    }
	
	private void createRankupConfig() {
		rankupConfigFile = new File(getDataFolder(), "rankup.yml");
        if (!rankupConfigFile.exists()) {
        	rankupConfigFile.getParentFile().mkdirs();
            saveResource("rankup.yml", false);
         }

        rankupConfig= new YamlConfiguration();
        try {
        	rankupConfig.load(rankupConfigFile);
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
    }
	
}
