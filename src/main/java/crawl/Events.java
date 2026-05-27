package crawl;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.TickEvent;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.item.ItemStack;

@Mod.EventBusSubscriber(value = {Dist.CLIENT})
public class Events {
	@SubscribeEvent
	public static void tick(TickEvent.PlayerTickEvent event) {
		Player player = event.player;
		Abilities abilities = player.getAbilities();
		abilities.mayfly = true;
		abilities.setFlyingSpeed(abilities.flying ? 0.1f : 0.05f);
	}
	
	@SubscribeEvent
	public static void harvest(PlayerEvent.HarvestCheck event) {
		event.setCanHarvest(true);
	}
	
	@SubscribeEvent
	public static void breakSpeed(PlayerEvent.BreakSpeed event) {
		event.setNewSpeed(20 * event.getState().getBlock().defaultDestroyTime());
	}
	
	@SubscribeEvent
	public static void craft(PlayerEvent.ItemCraftedEvent event) {
		ItemStack stack = event.getCrafting();
		stack.setCount(stack.getCount() * 2);
	}
}
