package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: classes3.dex */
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
