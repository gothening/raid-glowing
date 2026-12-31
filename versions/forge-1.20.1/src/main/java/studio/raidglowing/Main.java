package studio.raidglowing;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;

@Mod("raidglowing")
public final class Main {
    public Main() { MinecraftForge.EVENT_BUS.addListener(this::join); }
    private void join(EntityJoinLevelEvent event) {
        RaidGlow.joined(event.getLevel(), event.getEntity());
    }
}
