package com.disney.wdpro.opp.dine.common.data.config.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MobileOrderConfiguration implements Serializable {
    private MobileOrderGlobalConfiguration globalConfiguration;
    private MobileOrderScreenConfiguration screenConfigurations;

    public MobileOrderGlobalConfiguration getGlobalConfiguration() {
        return this.globalConfiguration;
    }

    public MobileOrderScreenConfiguration getScreenConfigurations() {
        return this.screenConfigurations;
    }
}
