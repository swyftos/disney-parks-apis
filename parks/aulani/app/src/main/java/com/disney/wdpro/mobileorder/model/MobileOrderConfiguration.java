package com.disney.wdpro.mobileorder.model;

import java.io.Serializable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MobileOrderConfiguration implements Serializable {
    private MobileOrderGlobalConfiguration globalConfiguration;
    private MobileOrderScreenConfiguration screenConfigurations;

    @Nullable
    public MobileOrderScreenConfiguration getScreenConfigurations() {
        return this.screenConfigurations;
    }

    @Nullable
    public MobileOrderGlobalConfiguration getGlobalConfiguration() {
        return this.globalConfiguration;
    }
}
