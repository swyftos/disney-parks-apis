package com.disney.wdpro.beaconservices.model;

import org.altbeacon.beacon.Beacon;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public enum BeaconProximity {
    UNKNOWN(0),
    IMMEDIATE(1),
    NEAR(2),
    FAR(3);

    private final int value;

    BeaconProximity(int i) {
        this.value = i;
    }

    public static BeaconProximity calculateFrom(Beacon beacon) {
        return calculateFrom(beacon.d());
    }

    public int getValue() {
        return this.value;
    }

    public static BeaconProximity calculateFrom(double d) {
        if (d < 0.0d) {
            return UNKNOWN;
        }
        if (d <= 0.3d) {
            return IMMEDIATE;
        }
        return d <= 3.0d ? NEAR : FAR;
    }
}
