package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvideAnalyticsHelperFactory implements Factory<AnalyticsHelper> {
    private final DCLProfileModule module;

    private DCLProfileModule_ProvideAnalyticsHelperFactory(DCLProfileModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsHelper m425get() {
        return provideAnalyticsHelper(this.module);
    }

    public static DCLProfileModule_ProvideAnalyticsHelperFactory create(DCLProfileModule module) {
        return new DCLProfileModule_ProvideAnalyticsHelperFactory(module);
    }

    public static AnalyticsHelper provideAnalyticsHelper(DCLProfileModule instance) {
        return (AnalyticsHelper) Preconditions.checkNotNullFromProvides(instance.provideAnalyticsHelper());
    }
}
