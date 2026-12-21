package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.cache.CacheControl;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.legacyfolio.analytics.FolioMetricsAnalytics;
import com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.legacyfolio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.onboard.legacyfolio.data.remote.FolioApiClient;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioViewModelFactory;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.FolioAdapter;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Module
public class DclOnBoardFolioModule {
    @Provides
    @DclOnBoardFolioScope
    FolioApiClient provideFolioApiClient(RemoteConfig remoteConfig, GuestData guestData, RetrofitHelper retrofitHelper) {
        return new FolioApiClient(remoteConfig, guestData, retrofitHelper);
    }

    @Provides
    @DclOnBoardFolioScope
    FolioRepository provideFolioRepository(RemoteConfig remoteConfig, CacheControl cacheControl, FolioApiClient folioApiClient, AssemblyServiceApiClient assemblyServiceApiClient) {
        return new FolioRepository(remoteConfig, cacheControl, folioApiClient, assemblyServiceApiClient);
    }

    @Provides
    FolioViewModelFactory provideFolioViewModelFactory(FolioRepository folioRepository, ShipConnectivityLiveData shipConnectivityLiveData, FolioMetricsAnalytics folioMetricsAnalytics) {
        return new FolioViewModelFactory(folioRepository, shipConnectivityLiveData, folioMetricsAnalytics);
    }

    @Provides
    FolioAdapter provideFolioAdapter() {
        return new FolioAdapter();
    }

    @Provides
    @DclOnBoardFolioScope
    FolioAnalytics provideFolioAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return new FolioAnalytics(dclOnBoardAnalyticsHelper);
    }

    @Provides
    @DclOnBoardFolioScope
    FolioMetricsAnalytics provideFolioMetricsAnalytics(AppMetricsHelper appMetricsHelper) {
        return new FolioMetricsAnalytics(appMetricsHelper);
    }
}
