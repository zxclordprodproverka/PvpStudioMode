package studio.pvp;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class Studio implements ClientModInitializer {
 public void onInitializeClient(){
  var key=KeyBindingHelper.registerKeyBinding(new KeyMapping("key.pvpstudio.open",GLFW.GLFW_KEY_K,KeyMapping.Category.register(Identifier.fromNamespaceAndPath("pvpstudio","main"))));
  ClientTickEvents.END_CLIENT_TICK.register(client->{while(key.consumeClick()){if(client.screen==null) client.setScreen(new StudioScreen(client.gameDirectory.toPath().resolve("resourcepacks")));}});
 }
}
