package com.go.disney.disneycruise.onboard.app.state;

import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VoyageStateManager {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;
    private final OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper;
    private final VoyageStateCalculator voyageStateCalculator;
    private final VoyageStateRepository voyageStateRepository;

    public VoyageStateManager(OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, VoyageStateRepository voyageStateRepository, VoyageStateCalculator voyageStateCalculator) {
        this.onBoardMetricsAnalyticsHelper = onBoardMetricsAnalyticsHelper;
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
        this.voyageStateRepository = voyageStateRepository;
        this.voyageStateCalculator = voyageStateCalculator;
    }

    public AppVoyageState getState() {
        return this.voyageStateRepository.getVoyageState();
    }

    public void setState(AppVoyageState voyageState) {
        this.voyageStateRepository.setVoyageState(voyageState);
        this.onBoardMetricsAnalyticsHelper.setVoyageStateAttr(voyageState);
        this.dclOnBoardAnalyticsHelper.setAppState(voyageState);
    }

    public void setDefaultState() {
        setState(AppVoyageState.PRE_VOYAGE);
    }

    public AppVoyageState calculateNextState() {
        AppVoyageState appVoyageStateCalculateNextState = this.voyageStateCalculator.calculateNextState(getState());
        setState(appVoyageStateCalculateNextState);
        return appVoyageStateCalculateNextState;
    }

    public boolean isStatePreVoyage() {
        return this.voyageStateRepository.isStatePreVoyage();
    }

    public boolean isStateRollover() {
        return this.voyageStateRepository.isStateRollover();
    }

    public boolean isStateInVoyage() {
        return this.voyageStateRepository.isStateInVoyage();
    }

    public boolean isStatePostVoyage() {
        return this.voyageStateRepository.isStatePostVoyage();
    }
}
