package com.go.disney.disneycruise.di;

import com.disney.wdpro.analytics.AdobeAnalyticsHelper;
import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideAnalyticsHelperFactory implements Factory<AnalyticsHelper> {
    private final Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideAnalyticsHelperFactory(DclPaymentsModule dclPaymentsModule, Provider<AdobeAnalyticsHelper> provider) {
        this.module = dclPaymentsModule;
        this.adobeAnalyticsHelperProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsHelper m1097get() {
        return provideAnalyticsHelper(this.module, (AdobeAnalyticsHelper) this.adobeAnalyticsHelperProvider.get());
    }

    public static DclPaymentsModule_ProvideAnalyticsHelperFactory create(DclPaymentsModule dclPaymentsModule, Provider<AdobeAnalyticsHelper> provider) {
        return new DclPaymentsModule_ProvideAnalyticsHelperFactory(dclPaymentsModule, provider);
    }

    public static AnalyticsHelper provideAnalyticsHelper(DclPaymentsModule dclPaymentsModule, AdobeAnalyticsHelper adobeAnalyticsHelper) {
        return (AnalyticsHelper) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideAnalyticsHelper(adobeAnalyticsHelper));
    }
}
