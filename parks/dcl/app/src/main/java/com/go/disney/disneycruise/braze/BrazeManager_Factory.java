package com.go.disney.disneycruise.braze;

import com.braze.IBraze;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class BrazeManager_Factory implements Factory<BrazeManager> {
    private final Provider<BrazeNewRelicAnalytics> brazeNewRelicAnalyticsProvider;
    private final Provider<IBraze> iBrazeInstanceProvider;

    private BrazeManager_Factory(Provider<IBraze> provider, Provider<BrazeNewRelicAnalytics> provider2) {
        this.iBrazeInstanceProvider = provider;
        this.brazeNewRelicAnalyticsProvider = provider2;
    }

    @Override // javax.inject.Provider
    public BrazeManager get() {
        return newInstance(this.iBrazeInstanceProvider.get(), this.brazeNewRelicAnalyticsProvider.get());
    }

    public static BrazeManager_Factory create(Provider<IBraze> provider, Provider<BrazeNewRelicAnalytics> provider2) {
        return new BrazeManager_Factory(provider, provider2);
    }

    public static BrazeManager newInstance(IBraze iBraze, BrazeNewRelicAnalytics brazeNewRelicAnalytics) {
        return new BrazeManager(iBraze, brazeNewRelicAnalytics);
    }
}
