package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.DinePlanBannerStatus;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class DinePlanBannerRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    private final DinePlanBannerStatus status;

    public DinePlanBannerRecyclerModel(DinePlanBannerStatus dinePlanBannerStatus) {
        this.status = dinePlanBannerStatus;
    }

    public DinePlanBannerStatus getStatus() {
        return this.status;
    }

    public int getViewType() {
        return 2700;
    }
}
