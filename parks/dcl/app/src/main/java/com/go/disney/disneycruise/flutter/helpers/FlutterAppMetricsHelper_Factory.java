package com.go.disney.disneycruise.flutter.helpers;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.flutter.utils.FlutterUtils;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterAppMetricsHelper_Factory implements Factory<FlutterAppMetricsHelper> {
    private final Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider;
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<FlutterUtils> flutterUtilsProvider;

    private FlutterAppMetricsHelper_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider, Provider<FlutterUtils> flutterUtilsProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.adobeAnalyticsHelperProvider = adobeAnalyticsHelperProvider;
        this.flutterUtilsProvider = flutterUtilsProvider;
    }

    @Override // javax.inject.Provider
    public FlutterAppMetricsHelper get() {
        return newInstance(this.appMetricsHelperProvider.get(), this.adobeAnalyticsHelperProvider.get(), this.flutterUtilsProvider.get());
    }

    public static FlutterAppMetricsHelper_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider, Provider<FlutterUtils> flutterUtilsProvider) {
        return new FlutterAppMetricsHelper_Factory(appMetricsHelperProvider, adobeAnalyticsHelperProvider, flutterUtilsProvider);
    }

    public static FlutterAppMetricsHelper newInstance(AppMetricsHelper appMetricsHelper, AdobeAnalyticsHelper adobeAnalyticsHelper, FlutterUtils flutterUtils) {
        return new FlutterAppMetricsHelper(appMetricsHelper, adobeAnalyticsHelper, flutterUtils);
    }
}
