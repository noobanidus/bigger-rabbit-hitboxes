package noobanidus.mods.brh.fabric;

import net.fabricmc.api.ModInitializer;
import noobanidus.mods.brh.ConfigManager;

public class BiggerHitboxes implements ModInitializer {
  @Override
  public void onInitialize() {
    ConfigManager.register();
  }
}
