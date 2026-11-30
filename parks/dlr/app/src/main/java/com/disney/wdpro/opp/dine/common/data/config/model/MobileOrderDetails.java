package com.disney.wdpro.opp.dine.common.data.config.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MobileOrderDetails implements Serializable {
    private MobileOrderAutoVendedSettings autoVended;
    private String minAppVersionDoubleConfirmEnabled;
    private String minAppVersionForDisneyVisaComplianceArtUpdate;
    private MobileOrderPullToRefresh pullToRefresh;
    private String pushNotificationWarningStates;

    public MobileOrderAutoVendedSettings getAutoVended() {
        return this.autoVended;
    }

    public String getMinAppVersionDoubleConfirmEnabled() {
        return this.minAppVersionDoubleConfirmEnabled;
    }

    public String getMinAppVersionForDisneyVisaComplianceArtUpdate() {
        return this.minAppVersionForDisneyVisaComplianceArtUpdate;
    }

    public MobileOrderPullToRefresh getPullToRefresh() {
        return this.pullToRefresh;
    }

    public String getPushNotificationWarningStates() {
        return this.pushNotificationWarningStates;
    }
}
