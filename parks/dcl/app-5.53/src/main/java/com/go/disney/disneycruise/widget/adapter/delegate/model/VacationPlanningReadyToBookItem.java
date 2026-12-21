package com.go.disney.disneycruise.widget.adapter.delegate.model;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VacationPlanningReadyToBookItem {
    private final String ctaText;
    private final String description;
    private final List<VacationPlanningReadyToBookListItem> items;
    private final boolean shouldShowCta;
    private final String title;

    public VacationPlanningReadyToBookItem(String str, String str2, List<VacationPlanningReadyToBookListItem> list, String str3, boolean z) {
        this.title = str;
        this.description = str2;
        this.items = list;
        this.ctaText = str3;
        this.shouldShowCta = z;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public List<VacationPlanningReadyToBookListItem> getItems() {
        return this.items;
    }

    public String getCtaText() {
        return this.ctaText;
    }

    public boolean isShouldShowCta() {
        return this.shouldShowCta;
    }
}
