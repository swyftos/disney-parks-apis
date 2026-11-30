package com.disney.wdpro.beaconservices.model;

/* JADX INFO: loaded from: classes34.dex */
public class ScanConfig {
    private Long backgroundBetweenScanPeriod = 300000L;
    private Long backgroundScanPeriod = 10000L;
    private Long foregroundBetweenScanPeriod = 0L;
    private Long foregroundScanPeriod = 1100L;

    public long getBackgroundBetweenScanPeriod() {
        return this.backgroundBetweenScanPeriod.longValue();
    }

    public long getBackgroundScanPeriod() {
        return this.backgroundScanPeriod.longValue();
    }

    public long getForegroundBetweenScanPeriod() {
        return this.foregroundBetweenScanPeriod.longValue();
    }

    public long getForegroundScanPeriod() {
        return this.foregroundScanPeriod.longValue();
    }
}
