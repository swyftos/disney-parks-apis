package com.assaabloy.mobilekeys.api.ble;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class RssiConfiguration {
    private final int applicationSpecific;
    private final int motion;
    private final int proximity;
    private final int seamless;

    public RssiConfiguration(int i, int i2, int i3, int i4) {
        this.proximity = i;
        this.motion = i2;
        this.seamless = i3;
        this.applicationSpecific = i4;
    }

    public int applicationSpecific() {
        return this.applicationSpecific;
    }

    public int motion() {
        return this.motion;
    }

    public int proximity() {
        return this.proximity;
    }

    public int seamless() {
        return this.seamless;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RssiConfiguration{proximity=");
        sb.append(this.proximity);
        sb.append(", motion=");
        sb.append(this.motion);
        sb.append(", seamless=");
        sb.append(this.seamless);
        sb.append(", applicationSpecific=");
        sb.append(this.applicationSpecific);
        sb.append('}');
        return sb.toString();
    }
}
