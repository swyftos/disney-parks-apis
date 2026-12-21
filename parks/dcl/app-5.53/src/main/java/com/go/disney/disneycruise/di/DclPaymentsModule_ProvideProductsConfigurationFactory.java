package com.go.disney.disneycruise.di;

import com.disney.wdpro.analytics.products.ProductsConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideProductsConfigurationFactory implements Factory<ProductsConfiguration> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideProductsConfigurationFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductsConfiguration m1109get() {
        return provideProductsConfiguration(this.module);
    }

    public static DclPaymentsModule_ProvideProductsConfigurationFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvideProductsConfigurationFactory(dclPaymentsModule);
    }

    public static ProductsConfiguration provideProductsConfiguration(DclPaymentsModule dclPaymentsModule) {
        return (ProductsConfiguration) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideProductsConfiguration());
    }
}
