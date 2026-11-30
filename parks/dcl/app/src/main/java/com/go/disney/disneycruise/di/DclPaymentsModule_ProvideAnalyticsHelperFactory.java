package com.go.disney.disneycruise.di;

import com.disney.wdpro.analytics.AdobeAnalyticsHelper;
import com.disney.wdpro.analytics.AnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvideAnalyticsHelperFactory implements Factory<AnalyticsHelper> {
    private final Provider<AdobeAnalyticsHelper> adobeAnalyticsHelperProvider;
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideAnalyticsHelperFactory(DclPaymentsModule dclPaymentsModule, Provider<AdobeAnalyticsHelper> provider) {
        this.module = dclPaymentsModule;
        this.adobeAnalyticsHelperProvider = provider;
    }

    @Override // javax.inject.Provider
    public AnalyticsHelper get() {
        return provideAnalyticsHelper(this.module, this.adobeAnalyticsHelperProvider.get());
    }

    public static DclPaymentsModule_ProvideAnalyticsHelperFactory create(DclPaymentsModule dclPaymentsModule, Provider<AdobeAnalyticsHelper> provider) {
        return new DclPaymentsModule_ProvideAnalyticsHelperFactory(dclPaymentsModule, provider);
    }

    public static AnalyticsHelper provideAnalyticsHelper(DclPaymentsModule dclPaymentsModule, AdobeAnalyticsHelper adobeAnalyticsHelper) {
        return (AnalyticsHelper) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideAnalyticsHelper(adobeAnalyticsHelper));
    }
}
