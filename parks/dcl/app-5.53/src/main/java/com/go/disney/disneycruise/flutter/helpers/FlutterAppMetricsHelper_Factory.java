package com.go.disney.disneycruise.flutter.helpers;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.flutter.utils.FlutterUtils;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FlutterAppMetricsHelper_Factory implements Factory<FlutterAppMetricsHelper> {
    private final Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider;
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;
    private final Provider<FlutterUtils> flutterUtilsProvider;

    private FlutterAppMetricsHelper_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider, Provider<FlutterUtils> flutterUtilsProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
        this.adobeAnalyticsHelperProvider = adobeAnalyticsHelperProvider;
        this.flutterUtilsProvider = flutterUtilsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlutterAppMetricsHelper m1130get() {
        return newInstance((AppMetricsHelper) this.appMetricsHelperProvider.get(), (AdobeAnalyticsHelper) this.adobeAnalyticsHelperProvider.get(), (FlutterUtils) this.flutterUtilsProvider.get());
    }

    public static FlutterAppMetricsHelper_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider, Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider, Provider<FlutterUtils> flutterUtilsProvider) {
        return new FlutterAppMetricsHelper_Factory(appMetricsHelperProvider, adobeAnalyticsHelperProvider, flutterUtilsProvider);
    }

    public static FlutterAppMetricsHelper newInstance(AppMetricsHelper appMetricsHelper, AdobeAnalyticsHelper adobeAnalyticsHelper, FlutterUtils flutterUtils) {
        return new FlutterAppMetricsHelper(appMetricsHelper, adobeAnalyticsHelper, flutterUtils);
    }
}
