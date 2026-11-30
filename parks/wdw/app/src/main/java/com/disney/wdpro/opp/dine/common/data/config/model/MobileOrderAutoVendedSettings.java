package com.disney.wdpro.opp.dine.common.data.config.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes14.dex */
public class MobileOrderAutoVendedSettings implements Serializable {
    private MobileOrderAutoVendedExponentialBackoff exponentialBackoff;
    private MobileOrderAutoVendedLinearBackoff linearBackoff;
    private Integer maxRetries;

    public MobileOrderAutoVendedExponentialBackoff getExponentialBackoff() {
        return this.exponentialBackoff;
    }

    public MobileOrderAutoVendedLinearBackoff getLinearBackoff() {
        return this.linearBackoff;
    }

    public Integer getMaxRetries() {
        return this.maxRetries;
    }
}
