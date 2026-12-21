package com.go.disney.disneycruise.braze;

import com.braze.IBraze;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class BrazeManager_Factory implements Factory<BrazeManager> {
    private final Provider<BrazeNewRelicAnalytics> brazeNewRelicAnalyticsProvider;
    private final Provider<IBraze> iBrazeInstanceProvider;

    private BrazeManager_Factory(Provider<IBraze> provider, Provider<BrazeNewRelicAnalytics> provider2) {
        this.iBrazeInstanceProvider = provider;
        this.brazeNewRelicAnalyticsProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BrazeManager m560get() {
        return newInstance((IBraze) this.iBrazeInstanceProvider.get(), (BrazeNewRelicAnalytics) this.brazeNewRelicAnalyticsProvider.get());
    }

    public static BrazeManager_Factory create(Provider<IBraze> provider, Provider<BrazeNewRelicAnalytics> provider2) {
        return new BrazeManager_Factory(provider, provider2);
    }

    public static BrazeManager newInstance(IBraze iBraze, BrazeNewRelicAnalytics brazeNewRelicAnalytics) {
        return new BrazeManager(iBraze, brazeNewRelicAnalytics);
    }
}
