package com.go.disney.disneycruise.athome.profile;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCrashHelper_Factory implements Factory<DclCrashHelper> {
    private final Provider<AppMetricsHelper> appMetricsHelperProvider;

    private DclCrashHelper_Factory(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        this.appMetricsHelperProvider = appMetricsHelperProvider;
    }

    @Override // javax.inject.Provider
    public DclCrashHelper get() {
        return newInstance(this.appMetricsHelperProvider.get());
    }

    public static DclCrashHelper_Factory create(Provider<AppMetricsHelper> appMetricsHelperProvider) {
        return new DclCrashHelper_Factory(appMetricsHelperProvider);
    }

    public static DclCrashHelper newInstance(AppMetricsHelper appMetricsHelper) {
        return new DclCrashHelper(appMetricsHelper);
    }
}
