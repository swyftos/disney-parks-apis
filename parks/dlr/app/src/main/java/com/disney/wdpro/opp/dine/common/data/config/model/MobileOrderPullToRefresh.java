package com.disney.wdpro.opp.dine.common.data.config.model;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MobileOrderPullToRefresh extends MobileOrderItemBase {
    private int refreshIntervalInMilliseconds;
    private int uiRefreshIntervalInMilliseconds;

    public int getRefreshIntervalInMilliseconds() {
        return this.refreshIntervalInMilliseconds;
    }

    public int getUiRefreshIntervalInMilliseconds() {
        return this.uiRefreshIntervalInMilliseconds;
    }
}
