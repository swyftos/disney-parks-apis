package com.go.disney.disneycruise.flutter.helpers;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterSettingsHelper_Factory implements Factory<FlutterSettingsHelper> {
    private final Provider<FlutterAppMetricsHelper> flutterAppMetricsHelperProvider;

    private FlutterSettingsHelper_Factory(Provider<FlutterAppMetricsHelper> flutterAppMetricsHelperProvider) {
        this.flutterAppMetricsHelperProvider = flutterAppMetricsHelperProvider;
    }

    @Override // javax.inject.Provider
    public FlutterSettingsHelper get() {
        return newInstance(this.flutterAppMetricsHelperProvider.get());
    }

    public static FlutterSettingsHelper_Factory create(Provider<FlutterAppMetricsHelper> flutterAppMetricsHelperProvider) {
        return new FlutterSettingsHelper_Factory(flutterAppMetricsHelperProvider);
    }

    public static FlutterSettingsHelper newInstance(FlutterAppMetricsHelper flutterAppMetricsHelper) {
        return new FlutterSettingsHelper(flutterAppMetricsHelper);
    }
}
