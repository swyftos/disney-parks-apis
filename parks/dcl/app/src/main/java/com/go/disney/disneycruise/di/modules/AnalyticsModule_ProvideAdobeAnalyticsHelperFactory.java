package com.go.disney.disneycruise.di.modules;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AnalyticsModule_ProvideAdobeAnalyticsHelperFactory implements Factory<AdobeAnalyticsHelper> {
    private final AnalyticsModule module;

    private AnalyticsModule_ProvideAdobeAnalyticsHelperFactory(AnalyticsModule analyticsModule) {
        this.module = analyticsModule;
    }

    @Override // javax.inject.Provider
    public AdobeAnalyticsHelper get() {
        return provideAdobeAnalyticsHelper(this.module);
    }

    public static AnalyticsModule_ProvideAdobeAnalyticsHelperFactory create(AnalyticsModule analyticsModule) {
        return new AnalyticsModule_ProvideAdobeAnalyticsHelperFactory(analyticsModule);
    }

    public static AdobeAnalyticsHelper provideAdobeAnalyticsHelper(AnalyticsModule analyticsModule) {
        return (AdobeAnalyticsHelper) Preconditions.checkNotNullFromProvides(analyticsModule.getAdobeAnalyticsHelper());
    }
}
