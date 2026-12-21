package com.go.disney.disneycruise.widget.adapter.delegate.model;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VacationPlanningBookingConfirmed {
    private final String description;
    private final String icon;
    private boolean infoShowed;
    private final List<VacationPlanningBookingConfirmedItem> items;
    private final String stateroomTitle;
    private final String title;
    private final String totalDescription;
    private final String totalPrice;
    private final String totalTitle;

    public VacationPlanningBookingConfirmed(String str, String str2, String str3, String str4, List<VacationPlanningBookingConfirmedItem> list, String str5, String str6, String str7) {
        this.title = str;
        this.description = str2;
        this.icon = str3;
        this.stateroomTitle = str4;
        this.items = list;
        this.totalTitle = str5;
        this.totalPrice = str6;
        this.totalDescription = str7;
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

    public String getStateroomTitle() {
        return this.stateroomTitle;
    }

    public List<VacationPlanningBookingConfirmedItem> getItems() {
        return this.items;
    }

    public String getTotalTitle() {
        return this.totalTitle;
    }

    public String getTotalPrice() {
        return this.totalPrice;
    }

    public String getTotalDescription() {
        return this.totalDescription;
    }

    public boolean isInfoShowed() {
        return this.infoShowed;
    }

    public void setInfoShowed(boolean z) {
        this.infoShowed = z;
    }
}
