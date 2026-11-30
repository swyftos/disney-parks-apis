package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvideAnalyticsHelperFactory implements Factory<AnalyticsHelper> {
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideAnalyticsHelperFactory(DCLProfileModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public AnalyticsHelper get() {
        return provideAnalyticsHelper(this.module);
    }

    public static DCLProfileModule_ProvideAnalyticsHelperFactory create(DCLProfileModule module) {
        return new DCLProfileModule_ProvideAnalyticsHelperFactory(module);
    }

    public static AnalyticsHelper provideAnalyticsHelper(DCLProfileModule instance) {
        return (AnalyticsHelper) Preconditions.checkNotNullFromProvides(instance.provideAnalyticsHelper());
    }
}
