package com.disney.wdpro.mobileorder.model;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MobileOrderPullToRefresh extends MobileOrderItemBase {
    private int refreshIntervalInMilliseconds;
    private int uiRefreshIntervalInMilliseconds;

    @Nullable
    public int getUiRefreshIntervalInMilliseconds() {
        return this.uiRefreshIntervalInMilliseconds;
    }

    @Nullable
    public int getRefreshIntervalInMilliseconds() {
        return this.refreshIntervalInMilliseconds;
    }
}
