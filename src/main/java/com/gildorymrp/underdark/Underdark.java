package com.gildorymrp.underdark;
import org.bukkit.generator.ChunkGenerator;
import org.bukkit.plugin.java.JavaPlugin;
public class Underdark extends JavaPlugin {
    @Override public void onEnable() { this.saveDefaultConfig(); }
    @Override public ChunkGenerator getDefaultWorldGenerator(String worldName, String id) {
        return new UnderdarkGenerator(this);
    }
}
