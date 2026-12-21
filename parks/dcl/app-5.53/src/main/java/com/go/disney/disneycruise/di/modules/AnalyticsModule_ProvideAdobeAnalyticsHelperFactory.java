package com.go.disney.disneycruise.di.modules;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AnalyticsModule_ProvideAdobeAnalyticsHelperFactory implements Factory<AdobeAnalyticsHelper> {
    private final AnalyticsModule module;

    private AnalyticsModule_ProvideAdobeAnalyticsHelperFactory(AnalyticsModule analyticsModule) {
        this.module = analyticsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdobeAnalyticsHelper m1115get() {
        return provideAdobeAnalyticsHelper(this.module);
    }

    public static AnalyticsModule_ProvideAdobeAnalyticsHelperFactory create(AnalyticsModule analyticsModule) {
        return new AnalyticsModule_ProvideAdobeAnalyticsHelperFactory(analyticsModule);
    }

    public static AdobeAnalyticsHelper provideAdobeAnalyticsHelper(AnalyticsModule analyticsModule) {
        return (AdobeAnalyticsHelper) Preconditions.checkNotNullFromProvides(analyticsModule.getAdobeAnalyticsHelper());
    }
}
