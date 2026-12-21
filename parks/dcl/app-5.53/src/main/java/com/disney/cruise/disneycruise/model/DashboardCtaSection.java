package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo.CruiseInfoSectionCtaLabels;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DashboardCtaSection implements RecyclerViewType {
    private CruiseInfoSectionCtaLabels cruiseInfoSectionCtaLabels;
    private boolean futureCruiseEnabled;

    public DashboardCtaSection() {
        this(false);
    }

    public DashboardCtaSection(boolean futureCruiseEnabled) {
        this(futureCruiseEnabled, new CruiseInfoSectionCtaLabels());
    }

    public DashboardCtaSection(boolean futureCruiseEnabled, CruiseInfoSectionCtaLabels labels) {
        this.futureCruiseEnabled = futureCruiseEnabled;
        this.cruiseInfoSectionCtaLabels = labels;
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

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.CTA_SECTION_ITEM.ordinal();
    }
}
