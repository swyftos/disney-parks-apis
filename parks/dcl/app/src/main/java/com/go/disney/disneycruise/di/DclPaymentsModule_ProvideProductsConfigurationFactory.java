package com.go.disney.disneycruise.di;

import com.disney.wdpro.analytics.products.ProductsConfiguration;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvideProductsConfigurationFactory implements Factory<ProductsConfiguration> {
    private final DclPaymentsModule module;

    private DclPaymentsModule_ProvideProductsConfigurationFactory(DclPaymentsModule dclPaymentsModule) {
        this.module = dclPaymentsModule;
    }

    @Override // javax.inject.Provider
    public ProductsConfiguration get() {
        return provideProductsConfiguration(this.module);
    }

    public static DclPaymentsModule_ProvideProductsConfigurationFactory create(DclPaymentsModule dclPaymentsModule) {
        return new DclPaymentsModule_ProvideProductsConfigurationFactory(dclPaymentsModule);
    }

    public static ProductsConfiguration provideProductsConfiguration(DclPaymentsModule dclPaymentsModule) {
        return (ProductsConfiguration) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideProductsConfiguration());
    }
}
