package com.go.disney.disneycruise.widget.adapter.delegate.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VacationPlanningOperationHoursItem {
    private final String displayHour;
    private final String periodName;

    public VacationPlanningOperationHoursItem(String str, String str2) {
        this.periodName = str;
        this.displayHour = str2;
    }

    public String getPeriodName() {
        return this.periodName;
    }

    public String getDisplayHour() {
        return this.displayHour;
    }
}
