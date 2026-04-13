package org.prag.mc.plugins.explosionProtector.Config;

public class ExplosionProtectorConfig {
    private final double startDelaySeconds;
    private final double intervalSeconds;

    public ExplosionProtectorConfig(double startDelaySeconds, double intervalSeconds) {
        this.startDelaySeconds = startDelaySeconds;
        this.intervalSeconds = intervalSeconds;
    }

    public long getStartDelayTicks() {
        return (long) (startDelaySeconds * 20);
    }

    public long getIntervalTicks() {
        return (long) (intervalSeconds * 20);
    }
}