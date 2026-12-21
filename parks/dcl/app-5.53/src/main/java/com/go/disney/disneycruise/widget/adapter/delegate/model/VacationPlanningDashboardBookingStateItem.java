package com.go.disney.disneycruise.widget.adapter.delegate.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
