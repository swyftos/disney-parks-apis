package com.go.disney.disneycruise.onboard.feature.dashboard.data;

import com.go.disney.disneycruise.onboard.feature.dashboard.ui.vo.CruiseInfoSectionCtaLabels;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class DashboardRepository {
    private final RemoteConfig remoteConfig;

    @Inject
    public DashboardRepository(RemoteConfig remoteConfig) {
        this.remoteConfig = remoteConfig;
    }

    public CruiseInfoSectionCtaLabels getCruiseInfoSectionCtaLabels() {
        CruiseInfoSectionCtaLabels cruiseInfoSectionCtaLabels = new CruiseInfoSectionCtaLabels();
        cruiseInfoSectionCtaLabels.setDiningLabel(this.remoteConfig.getDiningScheduleCtaLabel());
        cruiseInfoSectionCtaLabels.setItineraryLabel(this.remoteConfig.getMyItineraryCtaLabel());
        cruiseInfoSectionCtaLabels.setDebarkationLabel(this.remoteConfig.getDebarkationInformationCtaLabel());
        cruiseInfoSectionCtaLabels.setTipsLabel(this.remoteConfig.getShipTipsCtaLabel());
        cruiseInfoSectionCtaLabels.setConnectAtSeaLabel(this.remoteConfig.getConnectAtSeaCtaLabel());
        cruiseInfoSectionCtaLabels.setFutureCruiseLabel(this.remoteConfig.getFutureCruiseCtaLabel());
        return cruiseInfoSectionCtaLabels;
    }

    public boolean isOnboardBookableToggleEnabled() {
        return this.remoteConfig.isOnboardBookableToggleEnabled();
    }

    public String getOnboardBookableMinVersion() {
        return this.remoteConfig.getOnboardBookableMinVersion();
    }
}
