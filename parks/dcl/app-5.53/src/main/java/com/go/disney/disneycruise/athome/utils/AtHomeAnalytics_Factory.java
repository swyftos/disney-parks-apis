package com.go.disney.disneycruise.athome.utils;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeAnalytics_Factory implements Factory<AtHomeAnalytics> {
    private final Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider;
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<AtHomeAnalyticsUtils> atHomeAnalyticsUtilsProvider;
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private AtHomeAnalytics_Factory(Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<AtHomeAnalyticsUtils> atHomeAnalyticsUtilsProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<VoyageShipData> voyageShipDataProvider) {
        this.adobeAnalyticsHelperProvider = adobeAnalyticsHelperProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.atHomeAnalyticsUtilsProvider = atHomeAnalyticsUtilsProvider;
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeAnalytics m480get() {
        return newInstance((AdobeAnalyticsHelper) this.adobeAnalyticsHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (AppMetricsHelper) this.appMetricsHelperProvider.get(), (AtHomeAnalyticsUtils) this.atHomeAnalyticsUtilsProvider.get(), (AtHomeGuestData) this.atHomeGuestDataProvider.get(), (VoyageShipData) this.voyageShipDataProvider.get());
    }

    public static AtHomeAnalytics_Factory create(Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<AtHomeAnalyticsUtils> atHomeAnalyticsUtilsProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<VoyageShipData> voyageShipDataProvider) {
        return new AtHomeAnalytics_Factory(adobeAnalyticsHelperProvider, authenticationManagerProvider, appMetricsHelperProvider, atHomeAnalyticsUtilsProvider, atHomeGuestDataProvider, voyageShipDataProvider);
    }

    public static AtHomeAnalytics newInstance(AdobeAnalyticsHelper adobeAnalyticsHelper, AuthenticationManager authenticationManager, AppMetricsHelper appMetricsHelper, AtHomeAnalyticsUtils atHomeAnalyticsUtils, AtHomeGuestData atHomeGuestData, VoyageShipData voyageShipData) {
        return new AtHomeAnalytics(adobeAnalyticsHelper, authenticationManager, appMetricsHelper, atHomeAnalyticsUtils, atHomeGuestData, voyageShipData);
    }
}
