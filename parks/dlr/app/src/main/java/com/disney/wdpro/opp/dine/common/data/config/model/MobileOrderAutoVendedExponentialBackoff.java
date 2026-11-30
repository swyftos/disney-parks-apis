package com.disney.wdpro.opp.dine.common.data.config.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MobileOrderAutoVendedExponentialBackoff implements Serializable {
    private Double baseDelay;
    private Double jitter;
    private Double maxDelay;
    private Double multiplier;

    public Double getBaseDelay() {
        return this.baseDelay;
    }

    public Double getJitter() {
        return this.jitter;
    }

    public Double getMaxDelay() {
        return this.maxDelay;
    }

    public Double getMultiplier() {
        return this.multiplier;
    }
}
