package com.disney.wdpro.analytics;

import com.disney.wdpro.analytics.products.ProductsCustomFormattingUtil;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AdobeAnalyticsHelper_Factory implements Factory<AdobeAnalyticsHelper> {
    private final Provider<AnalyticsEnvironment> p0Provider;
    private final Provider<CrashHelper> p1Provider;
    private final Provider<ProductsCustomFormattingUtil> p2Provider;

    private AdobeAnalyticsHelper_Factory(Provider<AnalyticsEnvironment> provider, Provider<CrashHelper> provider2, Provider<ProductsCustomFormattingUtil> provider3) {
        this.p0Provider = provider;
        this.p1Provider = provider2;
        this.p2Provider = provider3;
    }

    @Override // javax.inject.Provider
    public AdobeAnalyticsHelper get() {
        return newInstance(this.p0Provider.get(), this.p1Provider.get(), this.p2Provider.get());
    }

    public static AdobeAnalyticsHelper_Factory create(Provider<AnalyticsEnvironment> provider, Provider<CrashHelper> provider2, Provider<ProductsCustomFormattingUtil> provider3) {
        return new AdobeAnalyticsHelper_Factory(provider, provider2, provider3);
    }

    public static AdobeAnalyticsHelper newInstance(AnalyticsEnvironment analyticsEnvironment, CrashHelper crashHelper, ProductsCustomFormattingUtil productsCustomFormattingUtil) {
        return new AdobeAnalyticsHelper(analyticsEnvironment, crashHelper, productsCustomFormattingUtil);
    }
}
