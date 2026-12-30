package noobanidus.mods.brh;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;

public class BiggerHitboxes {
  public static final String MODID = "brh";

  private static final EntityDimensions DEFAULT_SILVERFISH = EntityTypes.SILVERFISH.getDimensions();

  public static void updateDimensions() {
    EntityTypes.RABBIT.dimensions = EntityDimensions.scalable(ConfigManager.rabbitWidth.get().floatValue(), ConfigManager.rabbitHeight.get().floatValue());
    if (ConfigManager.modifySilverfish.get()) {
      EntityTypes.SILVERFISH.dimensions = EntityDimensions.scalable(ConfigManager.silverfishWidth.get().floatValue(), ConfigManager.silverfishHeight.get().floatValue())
          .withEyeHeight(DEFAULT_SILVERFISH.eyeHeight());
    } else {
      EntityTypes.SILVERFISH.dimensions = DEFAULT_SILVERFISH;
    }
  }
}
