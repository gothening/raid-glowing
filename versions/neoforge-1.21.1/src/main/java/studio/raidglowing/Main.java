package studio.raidglowing;

import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

@Mod("raidglowing")
public final class Main {
    public Main() { NeoForge.EVENT_BUS.addListener(this::join); }
    private void join(EntityJoinLevelEvent event) {
        RaidGlow.joined(event.getLevel(), event.getEntity());
    }
}
