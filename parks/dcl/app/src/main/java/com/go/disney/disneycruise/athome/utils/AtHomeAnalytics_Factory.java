package com.go.disney.disneycruise.athome.utils;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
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

    @Override // javax.inject.Provider
    public AtHomeAnalytics get() {
        return newInstance(this.adobeAnalyticsHelperProvider.get(), this.authenticationManagerProvider.get(), this.appMetricsHelperProvider.get(), this.atHomeAnalyticsUtilsProvider.get(), this.atHomeGuestDataProvider.get(), this.voyageShipDataProvider.get());
    }

    public static AtHomeAnalytics_Factory create(Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<AtHomeAnalyticsUtils> atHomeAnalyticsUtilsProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider, Provider<VoyageShipData> voyageShipDataProvider) {
        return new AtHomeAnalytics_Factory(adobeAnalyticsHelperProvider, authenticationManagerProvider, appMetricsHelperProvider, atHomeAnalyticsUtilsProvider, atHomeGuestDataProvider, voyageShipDataProvider);
    }

    public static AtHomeAnalytics newInstance(AdobeAnalyticsHelper adobeAnalyticsHelper, AuthenticationManager authenticationManager, AppMetricsHelper appMetricsHelper, AtHomeAnalyticsUtils atHomeAnalyticsUtils, AtHomeGuestData atHomeGuestData, VoyageShipData voyageShipData) {
        return new AtHomeAnalytics(adobeAnalyticsHelper, authenticationManager, appMetricsHelper, atHomeAnalyticsUtils, atHomeGuestData, voyageShipData);
    }
}
