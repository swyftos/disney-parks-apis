package com.disney.cruise.disneycruise.viewmodels;

import android.content.SharedPreferences;
import androidx.work.WorkManager;
import com.disney.cruise.disneycruise.analytics.ConfirmationScreenAnalytics;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ConfirmationScreenViewModel_Factory implements Factory<ConfirmationScreenViewModel> {
    private final Provider<ConfirmationScreenAnalytics> analyticsProvider;
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<SharedPreferences> carryOverPrefsProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;
    private final Provider<VoyageStateManager> voyageStateManagerProvider;
    private final Provider<WorkManager> workManagerProvider;

    private ConfirmationScreenViewModel_Factory(Provider<WorkManager> workManagerProvider, Provider<VoyageStateManager> voyageStateManagerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<ConfirmationScreenAnalytics> analyticsProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<SharedPreferences> carryOverPrefsProvider) {
        this.workManagerProvider = workManagerProvider;
        this.voyageStateManagerProvider = voyageStateManagerProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.analyticsProvider = analyticsProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.carryOverPrefsProvider = carryOverPrefsProvider;
    }

    @Override // javax.inject.Provider
    public ConfirmationScreenViewModel get() {
        return newInstance(this.workManagerProvider.get(), this.voyageStateManagerProvider.get(), this.voyageShipDataProvider.get(), this.analyticsProvider.get(), this.appMetricsHelperProvider.get(), this.carryOverPrefsProvider.get());
    }

    public static ConfirmationScreenViewModel_Factory create(Provider<WorkManager> workManagerProvider, Provider<VoyageStateManager> voyageStateManagerProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<ConfirmationScreenAnalytics> analyticsProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<SharedPreferences> carryOverPrefsProvider) {
        return new ConfirmationScreenViewModel_Factory(workManagerProvider, voyageStateManagerProvider, voyageShipDataProvider, analyticsProvider, appMetricsHelperProvider, carryOverPrefsProvider);
    }

    public static ConfirmationScreenViewModel newInstance(WorkManager workManager, VoyageStateManager voyageStateManager, VoyageShipData voyageShipData, ConfirmationScreenAnalytics analytics, AppMetricsHelper appMetricsHelper, SharedPreferences carryOverPrefs) {
        return new ConfirmationScreenViewModel(workManager, voyageStateManager, voyageShipData, analytics, appMetricsHelper, carryOverPrefs);
    }
}
