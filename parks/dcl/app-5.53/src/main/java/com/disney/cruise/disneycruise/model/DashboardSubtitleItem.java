package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DashboardSubtitleItem implements RecyclerViewType {
    private int backgroundColor;
    private final String dashboardSubtitle;

    public DashboardSubtitleItem(String dashboardSubtitle) {
        this.dashboardSubtitle = dashboardSubtitle;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.DASHBOARD_SUBTITLE_ITEM.ordinal();
    }

    public String getText() {
        return this.dashboardSubtitle;
    }

    public int getBackgroundColor() {
        return this.backgroundColor;
    }
}
