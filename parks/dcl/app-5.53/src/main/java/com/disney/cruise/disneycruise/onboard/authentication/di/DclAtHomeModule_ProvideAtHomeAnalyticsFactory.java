package com.disney.cruise.disneycruise.onboard.authentication.di;

import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DclAtHomeModule_ProvideAtHomeAnalyticsFactory implements Factory<AtHomeAnalytics> {
    private final DclAtHomeModule module;

    private DclAtHomeModule_ProvideAtHomeAnalyticsFactory(DclAtHomeModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public AtHomeAnalytics get() {
        return provideAtHomeAnalytics(this.module);
    }

    public static DclAtHomeModule_ProvideAtHomeAnalyticsFactory create(DclAtHomeModule module) {
        return new DclAtHomeModule_ProvideAtHomeAnalyticsFactory(module);
    }

    public static AtHomeAnalytics provideAtHomeAnalytics(DclAtHomeModule instance) {
        return (AtHomeAnalytics) Preconditions.checkNotNullFromProvides(instance.getAtHomeAnalytics());
    }
}
