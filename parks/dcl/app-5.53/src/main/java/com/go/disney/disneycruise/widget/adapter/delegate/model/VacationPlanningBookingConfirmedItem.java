package com.go.disney.disneycruise.widget.adapter.delegate.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
