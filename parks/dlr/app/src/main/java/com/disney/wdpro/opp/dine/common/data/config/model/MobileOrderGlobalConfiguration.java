package com.disney.wdpro.opp.dine.common.data.config.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MobileOrderGlobalConfiguration implements Serializable {
    private MobileOrderItemBase arrivalWindows;
    private MobileOrderItemBase dinePlans;
    private MobileOrderHybridMenuConfig hybridMenu;
    private boolean isThreatMetrixEnabled;
    private MobileOrderItemBase jwt;
    private String mobileOrderMinAppVersion;
    private MobileOrderNewRelicLogging newRelicLogging;
    private OrderHistoryNavigationConfig orderHistoryNavigationConfig;
    private MobileOrderPromosAndDiscounts promosAndDiscounts;
    private ThreatMetrixConfig threatMetrix;

    public MobileOrderItemBase getArrivalWindows() {
        return this.arrivalWindows;
    }

    public MobileOrderItemBase getDinePlans() {
        return this.dinePlans;
    }

    public MobileOrderHybridMenuConfig getHybridMenu() {
        return this.hybridMenu;
    }

    public MobileOrderItemBase getJwt() {
        return this.jwt;
    }

    public String getMobileOrderMinAppVersion() {
        return this.mobileOrderMinAppVersion;
    }

    public MobileOrderNewRelicLogging getNewRelicLogging() {
        return this.newRelicLogging;
    }

    public OrderHistoryNavigationConfig getOrderHistoryNavigationConfig() {
        return this.orderHistoryNavigationConfig;
    }

    public MobileOrderPromosAndDiscounts getPromosAndDiscounts() {
        return this.promosAndDiscounts;
    }

    public ThreatMetrixConfig getThreatMetrixConfig() {
        return this.threatMetrix;
    }

    public boolean isThreatMetrixEnabled() {
        return this.isThreatMetrixEnabled;
    }
}
