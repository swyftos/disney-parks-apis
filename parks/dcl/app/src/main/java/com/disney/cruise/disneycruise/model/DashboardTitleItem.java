package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class DashboardTitleItem implements RecyclerViewType {
    private int backgroundColor;
    private final String dashboardTitle;
    boolean markTitleAsHeading;

    public DashboardTitleItem(String dashboardTitle) {
        this.markTitleAsHeading = false;
        this.dashboardTitle = dashboardTitle;
    }

    public DashboardTitleItem(String dashboardTitle, boolean markTitleAsHeading) {
        this.dashboardTitle = dashboardTitle;
        this.markTitleAsHeading = markTitleAsHeading;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.DASHBOARD_TITLE_ITEM.ordinal();
    }

    public String getText() {
        return this.dashboardTitle;
    }

    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    public boolean isMarkTitleAsHeading() {
        return this.markTitleAsHeading;
    }
}
