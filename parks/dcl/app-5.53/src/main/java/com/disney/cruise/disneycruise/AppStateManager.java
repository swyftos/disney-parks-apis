package com.disney.cruise.disneycruise;

import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateCalculator;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateRepository;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AppStateManager extends VoyageStateManager {
    private static AppStateManager INSTANCE;

    private AppStateManager(DclBaseApplication application) {
        this(application.getDclOnBoardCommonsComponent().provideOnBoardMetricsAnalyticsHelper(), application.getDclOnBoardCommonsComponent().provideDclOnBoardAnalyticsHelper(), application.getDclOnBoardCommonsComponent().provideVoyageStateRepository(), application.getDclOnBoardCommonsComponent().provideVoyageStateCalculator());
    }

    public AppStateManager(OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, VoyageStateRepository voyageStateRepository, VoyageStateCalculator voyageStateCalculator) {
        super(onBoardMetricsAnalyticsHelper, dclOnBoardAnalyticsHelper, voyageStateRepository, voyageStateCalculator);
    }

    @Deprecated
    public static AppStateManager getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new AppStateManager(DclApplication.getInstance());
        }
        return INSTANCE;
    }

    public AppVoyageState calculateState() {
        return calculateNextState();
    }
}
