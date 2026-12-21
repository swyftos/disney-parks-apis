package com.go.disney.disneycruise.flutter.helpers;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FlutterSettingsHelper_Factory implements Factory<FlutterSettingsHelper> {
    private final Provider<FlutterAppMetricsHelper> flutterAppMetricsHelperProvider;

    private FlutterSettingsHelper_Factory(Provider<FlutterAppMetricsHelper> flutterAppMetricsHelperProvider) {
        this.flutterAppMetricsHelperProvider = flutterAppMetricsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FlutterSettingsHelper m1131get() {
        return newInstance((FlutterAppMetricsHelper) this.flutterAppMetricsHelperProvider.get());
    }

    public static FlutterSettingsHelper_Factory create(Provider<FlutterAppMetricsHelper> flutterAppMetricsHelperProvider) {
        return new FlutterSettingsHelper_Factory(flutterAppMetricsHelperProvider);
    }

    public static FlutterSettingsHelper newInstance(FlutterAppMetricsHelper flutterAppMetricsHelper) {
        return new FlutterSettingsHelper(flutterAppMetricsHelper);
    }
}
