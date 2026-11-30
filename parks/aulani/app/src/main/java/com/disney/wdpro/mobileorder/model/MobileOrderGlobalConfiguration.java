package com.disney.wdpro.mobileorder.model;

import java.io.Serializable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MobileOrderGlobalConfiguration implements Serializable {
    private MobileOrderItemBase arrivalWindows;
    private MobileOrderItemBase dinePlans;
    private MobileOrderItemBase jwt;
    private String mobileOrderMinAppVersion;
    private MobileOrderPromosAndDiscounts promosAndDiscounts;

    @Nullable
    public MobileOrderItemBase getArrivalWindows() {
        return this.arrivalWindows;
    }

    @Nullable
    public MobileOrderItemBase getDinePlans() {
        return this.dinePlans;
    }

    @Nullable
    public MobileOrderItemBase getJwt() {
        return this.jwt;
    }

    @Nullable
    public String getMobileOrderMinAppVersion() {
        return this.mobileOrderMinAppVersion;
    }

    @Nullable
    public MobileOrderPromosAndDiscounts getPromosAndDiscounts() {
        return this.promosAndDiscounts;
    }
}
