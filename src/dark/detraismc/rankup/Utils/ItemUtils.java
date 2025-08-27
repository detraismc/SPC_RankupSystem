package dark.detraismc.rankup.Utils;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;

import dark.detraismc.rankup.RankupMain;

public class ItemUtils {
	
	RankupMain plugin = RankupMain.getInstance();

	public ItemStack itemBuilder(final Material material, final String name, final String... lore) {
        final ItemStack item = new ItemStack(material, 1);
        final ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(Arrays.asList(lore));
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        item.setItemMeta(meta);
        return item;
    }
	
	public ItemStack itemBuilder(final Material material, final String name, final List<String> lore) {
        final ItemStack item = new ItemStack(material, 1);
        final ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(lore);
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        item.setItemMeta(meta);
        return item;
    }
	
	public ItemStack itemBuilder(final Material material, final String name
			, final List<String> lore, boolean isenchant, int model, String texture) {
        final ItemStack item;
        if (material.equals(Material.PLAYER_HEAD)) {
        	item = getCustomSkull(texture);
        } else {
        	item = new ItemStack(material, 1);
        }
        final ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(lore);
        meta.setCustomModelData(model);
        if (isenchant) meta.addEnchant(Enchantment.DURABILITY, 1, false);
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        item.setItemMeta(meta);
        
        return item;
    }
	
	public ItemStack itemBuilder(final Material material, boolean isenchant, int model, String texture) {
        final ItemStack item;
        if (material.equals(Material.PLAYER_HEAD)) {
        	item = getCustomSkull(texture);
        } else {
        	item = new ItemStack(material, 1);
        }
        final ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(" ");
        meta.setCustomModelData(model);
        if (isenchant) meta.addEnchant(Enchantment.DURABILITY, 1, false);
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        item.setItemMeta(meta);
        
        return item;
    }
	
	public ItemStack getCustomSkull(String base64) {

        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        if (base64.isEmpty()) return head;

        SkullMeta skullMeta = (SkullMeta) head.getItemMeta();
        GameProfile profile = new GameProfile(UUID.randomUUID(), null);

        profile.getProperties().put("textures", new Property("textures", base64));

        try {
            Method mtd = skullMeta.getClass().getDeclaredMethod("setProfile", GameProfile.class);
            mtd.setAccessible(true);
            mtd.invoke(skullMeta, profile);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException ex) {
            ex.printStackTrace();
        }

        head.setItemMeta(skullMeta);
        return head;
    }
	
	
	public Material configGetMaterial(final String input) {
		String hasil = plugin.getConfig().getString(input);
		try {
			return Material.getMaterial(hasil);
		} catch (Exception e) {
			plugin.msg.log(plugin.lang.prefix + "&4ERROR: Config Material Error: " + input);
			return Material.STONE;
		}
        
    }
	
	public Material rankupGetMaterial(final String input) {
		String hasil = plugin.getRankupConfig().getString(input);
		try {
			return Material.getMaterial(hasil);
		} catch (Exception e) {
			plugin.msg.log(plugin.lang.prefix + "&4ERROR: Config Material Error: " + input);
			return Material.STONE;
		}
        
    }
}
