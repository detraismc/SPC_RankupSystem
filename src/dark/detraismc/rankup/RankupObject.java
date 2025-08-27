package dark.detraismc.rankup;

import java.util.List;

import org.bukkit.Material;

public class RankupObject {

	private int slot;
	private Material material;
	private int model;
	private String texture;
	private boolean glowing;
	private String itemname;
	private List<String> itemlore;
	private int moneycost;
	private int playtimecost;
	private String perm;
	private List<String> cmd;
	
	public RankupObject () {}
	
	public RankupObject (int I_slot, Material I_material, int I_model, String I_texture, boolean I_glowing, String I_itemname, List<String> I_itemlore
			, int I_moneycost, String I_perm
			, List<String> I_cmd, int I_playtimecost) {
		this.slot = I_slot;
		this.material = I_material;
		this.model = I_model;
		this.texture = I_texture;
		this.glowing = I_glowing;
		this.itemname = I_itemname;
		this.itemlore = I_itemlore;
		this.moneycost = I_moneycost;
		this.perm = I_perm;
		this.cmd = I_cmd;
		this.playtimecost = I_playtimecost;
	}
	
	
	public int getSlot() {
		return this.slot;
	}
	
	public Material getMaterial() {
		return this.material;
	}
	
	public int getModel() {
		return this.model;
	}
	
	public String getTexture() {
		return this.texture;
	}
	
	public boolean getGlowing() {
		return this.glowing;
	}
	
	public String getItemname() {
		return this.itemname;
	}
	
	public List<String> getItemLore() {
		return this.itemlore;
	}
	
	public int getMoneycost() {
		return this.moneycost;
	}
	
	public int getPlaytimecost() {
		return this.playtimecost;
	}
	
	public String getPerm() {
		return this.perm;
	}
	
	public List<String> getCmd() {
		return this.cmd;
	}
	
	
	
	
	
	
	public void setSlot(int I_slot) {
		this.slot = I_slot;
	}
	
	public void setMaterial(Material I_material) {
		this.material = I_material;
	}
	
	public void setModel(int I_model) {
		this.model = I_model;
	}
	
	public void setTexture(String I_texture) {
		this.texture = I_texture;
	}
	
	public void setGlowing(boolean I_glowing) {
		this.glowing = I_glowing;
	}
	
	public void setItemname(String I_itemname) {
		this.itemname = I_itemname;
	}
	
	public void setItemlore(List<String> I_itemlore) {
		this.itemlore = I_itemlore;
	}
	
	public void setMoneycost(int I_moneycost) {
		this.moneycost = I_moneycost;
	}
	
	public void setPlaytimecost(int I_playtimecost) {
		this.playtimecost = I_playtimecost;
	}
	
	public void setPerm(String I_perm) {
		this.perm = I_perm;
	}
	
	public void setCmd(List<String> I_cmd) {
		this.cmd = I_cmd;
	}
	
	
	
}
