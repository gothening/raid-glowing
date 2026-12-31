package studio.raidglowing;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

final class RaidGlow {
    static void joined(Object level, Object entity) {
        if (!(level instanceof ServerLevel) || !(entity instanceof Raider e) || !e.isAlive()) return;
        var raid = e.getCurrentRaid();
        if (raid == null || !raid.isActive() || raid.isStopped() || raid.isOver()) return;
        if (e.getWave() != raid.getGroupsSpawned() + 1) return;
        if (!raid.getAllRaiders().contains(e)) return;
        var old = e.getEffect(MobEffects.GLOWING);
        if (old != null && old.isInfiniteDuration()) return;
        e.addEffect(new MobEffectInstance(MobEffects.GLOWING, -1,
                old == null ? 0 : old.getAmplifier(), false, false, false));
    }
}
