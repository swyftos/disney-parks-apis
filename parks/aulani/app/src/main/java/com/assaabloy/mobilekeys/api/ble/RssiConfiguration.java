package com.assaabloy.mobilekeys.api.ble;

import com.android.tools.r8.GeneratedOutlineSupport;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
        return GeneratedOutlineSupport.outline1("RssiConfiguration{proximity=").append(this.proximity).append(", motion=").append(this.motion).append(", seamless=").append(this.seamless).append(", applicationSpecific=").append(this.applicationSpecific).append('}').toString();
    }
}
