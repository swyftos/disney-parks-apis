package com.go.disney.disneycruise.onboard.feature.dashboard.data;

import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DashboardRepository_Factory implements Factory<DashboardRepository> {
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DashboardRepository_Factory(Provider<RemoteConfig> remoteConfigProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DashboardRepository m1430get() {
        return newInstance((RemoteConfig) this.remoteConfigProvider.get());
    }

    public static DashboardRepository_Factory create(Provider<RemoteConfig> remoteConfigProvider) {
        return new DashboardRepository_Factory(remoteConfigProvider);
    }

    public static DashboardRepository newInstance(RemoteConfig remoteConfig) {
        return new DashboardRepository(remoteConfig);
    }
}
