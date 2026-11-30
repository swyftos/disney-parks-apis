package com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo;

/* JADX INFO: loaded from: classes5.dex */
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
