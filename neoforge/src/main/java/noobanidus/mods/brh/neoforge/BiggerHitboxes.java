package noobanidus.mods.brh.neoforge;

import net.neoforged.fml.common.Mod;
import noobanidus.mods.brh.ConfigManager;

@Mod(noobanidus.mods.brh.BiggerHitboxes.MODID)
public class BiggerHitboxes {
  public BiggerHitboxes() {
    ConfigManager.register();
  }
}
