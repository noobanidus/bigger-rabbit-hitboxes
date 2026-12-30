package noobanidus.mods.brh;

import com.teamresourceful.resourcefulconfig.api.annotations.Comment;
import com.teamresourceful.resourcefulconfig.api.annotations.Config;
import com.teamresourceful.resourcefulconfig.api.annotations.ConfigEntry;
import com.teamresourceful.resourcefulconfig.api.annotations.ConfigInfo;
import com.teamresourceful.resourcefulconfig.api.annotations.ConfigOption;
import com.teamresourceful.resourcefulconfig.api.loader.Configurator;
import com.teamresourceful.resourcefulconfig.api.types.entries.Observable;

@Config("brh-common")
@ConfigInfo(
    title = "Bigger Rabbit Hitboxes",
    titleTranslation = "brh.config.title",
    description = "Options relating to rabbit and silverfish hitboxes",
    descriptionTranslation = "brh.config.desc"
)
public final class ConfigManager {
  private static final Configurator CONFIGURATOR = new Configurator(BiggerHitboxes.MODID);

  @ConfigEntry(id = "rabbit_width", translation = "brh.config.rabbit_width")
  @Comment(value = "Width of the rabbit hitbox. [default: 0.8]", translation = "brh.config.rabbit_width.desc")
  @ConfigOption.Range(min = 0, max = 10)
  public static Observable<Double> rabbitWidth = Observable.of(0.8);

  @ConfigEntry(id = "rabbit_height", translation = "brh.config.rabbit_height")
  @Comment(value = "Height of the rabbit hitbox. [default: 1.0]", translation = "brh.config.rabbit_height.desc")
  @ConfigOption.Range(min = 0, max = 10)
  public static Observable<Double> rabbitHeight = Observable.of(1.0);

  @ConfigEntry(id = "modify_silverfish", translation = "brh.config.modify_silverfish")
  @Comment(value = "Whether or not silverfish should also be affected. [default: true]", translation = "brh.config.modify_silverfish.desc")
  public static Observable<Boolean> modifySilverfish = Observable.of(true);

  @ConfigEntry(id = "silverfish_width", translation = "brh.config.silverfish_width")
  @Comment(value = "Width of the silverfish hitbox. [default: 1.3]", translation = "brh.config.silverfish_width.desc")
  @ConfigOption.Range(min = 0, max = 10)
  public static Observable<Double> silverfishWidth = Observable.of(1.3);

  @ConfigEntry(id = "silverfish_height", translation = "brh.config.silverfish_height")
  @Comment(value = "Height of the silverfish hitbox. [default: 1.0]", translation = "brh.config.silverfish_height.desc")
  @ConfigOption.Range(min = 0, max = 10)
  public static Observable<Double> silverfishHeight = Observable.of(1.0);

  public static void register() {
    CONFIGURATOR.register(ConfigManager.class);
    rabbitWidth.addListener((previous, value) -> BiggerHitboxes.updateDimensions());
    rabbitHeight.addListener((previous, value) -> BiggerHitboxes.updateDimensions());
    modifySilverfish.addListener((previous, value) -> BiggerHitboxes.updateDimensions());
    silverfishWidth.addListener((previous, value) -> BiggerHitboxes.updateDimensions());
    silverfishHeight.addListener((previous, value) -> BiggerHitboxes.updateDimensions());
    BiggerHitboxes.updateDimensions();
  }
}
