package com.go.disney.disneycruise.widget.adapter.delegate.model;

/* JADX INFO: loaded from: classes5.dex */
public class VacationPlanningBookingConfirmedItem {
    private final String description;
    private final String price;
    private final String title;

    public VacationPlanningBookingConfirmedItem(String str, String str2, String str3) {
        this.title = str;
        this.description = str3;
        this.price = str2;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public String getPrice() {
        return this.price;
    }
}
