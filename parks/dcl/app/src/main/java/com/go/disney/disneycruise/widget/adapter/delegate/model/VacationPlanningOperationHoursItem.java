package com.go.disney.disneycruise.widget.adapter.delegate.model;

/* JADX INFO: loaded from: classes5.dex */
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
