package noobanidus.mods.brh;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;

public class BiggerHitboxes {
  public static final String MODID = "brh";

  private static final EntityDimensions DEFAULT_SILVERFISH = EntityType.SILVERFISH.getDimensions();

  public static void updateDimensions() {
    EntityType.RABBIT.dimensions = EntityDimensions.scalable(ConfigManager.rabbitWidth.get().floatValue(), ConfigManager.rabbitHeight.get().floatValue());
    if (ConfigManager.modifySilverfish.get()) {
      EntityType.SILVERFISH.dimensions = EntityDimensions.scalable(ConfigManager.silverfishWidth.get().floatValue(), ConfigManager.silverfishHeight.get().floatValue())
          .withEyeHeight(DEFAULT_SILVERFISH.eyeHeight());
    } else {
      EntityType.SILVERFISH.dimensions = DEFAULT_SILVERFISH;
    }
  }
}
