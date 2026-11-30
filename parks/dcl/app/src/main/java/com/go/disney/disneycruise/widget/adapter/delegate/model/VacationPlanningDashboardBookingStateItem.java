package com.go.disney.disneycruise.widget.adapter.delegate.model;

/* JADX INFO: loaded from: classes5.dex */
public class VacationPlanningDashboardBookingStateItem {
    private final String ctaText;
    private final String description;
    private final String icon;
    private final String status;
    private final String title;

    public VacationPlanningDashboardBookingStateItem(String str, String str2, String str3, String str4, String str5) {
        this.title = str;
        this.status = str2;
        this.description = str3;
        this.icon = str4;
        this.ctaText = str5;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getStatus() {
        return this.status;
    }

    public String getCtaText() {
        return this.ctaText;
    }
}
