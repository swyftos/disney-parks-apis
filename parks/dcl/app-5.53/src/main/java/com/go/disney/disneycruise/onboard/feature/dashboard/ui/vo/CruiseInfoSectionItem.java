package com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CruiseInfoSectionItem {
    private CruiseInfoSectionCtaLabels cruiseInfoSectionCtaLabels;
    private boolean futureCruiseEnabled;

    public CruiseInfoSectionItem() {
        this(false);
    }

    public CruiseInfoSectionItem(boolean futureCruiseEnabled) {
        this.futureCruiseEnabled = futureCruiseEnabled;
        this.cruiseInfoSectionCtaLabels = new CruiseInfoSectionCtaLabels();
    }

    public boolean isFutureCruiseEnabled() {
        return this.futureCruiseEnabled;
    }

    public void setFutureCruiseEnabled(boolean futureCruiseEnabled) {
        this.futureCruiseEnabled = futureCruiseEnabled;
    }

    public CruiseInfoSectionCtaLabels getCruiseInfoSectionCtaLabels() {
        return this.cruiseInfoSectionCtaLabels;
    }

    public void setCruiseInfoSectionCtaLabels(CruiseInfoSectionCtaLabels cruiseInfoSectionCtaLabels) {
        this.cruiseInfoSectionCtaLabels = cruiseInfoSectionCtaLabels;
    }
}
