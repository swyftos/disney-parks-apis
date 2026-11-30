package com.go.disney.disneycruise.onboard.feature.dashboard.data;

import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DashboardRepository_Factory implements Factory<DashboardRepository> {
    private final Provider<RemoteConfig> remoteConfigProvider;

    private DashboardRepository_Factory(Provider<RemoteConfig> remoteConfigProvider) {
        this.remoteConfigProvider = remoteConfigProvider;
    }

    @Override // javax.inject.Provider
    public DashboardRepository get() {
        return newInstance(this.remoteConfigProvider.get());
    }

    public static DashboardRepository_Factory create(Provider<RemoteConfig> remoteConfigProvider) {
        return new DashboardRepository_Factory(remoteConfigProvider);
    }

    public static DashboardRepository newInstance(RemoteConfig remoteConfig) {
        return new DashboardRepository(remoteConfig);
    }
}
