package com.go.disney.disneycruise.di;

import com.disney.wdpro.analytics.products.ProductsConfiguration;
import com.disney.wdpro.analytics.products.ProductsCustomFormattingUtil;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclPaymentsModule_ProvideProductsCustomFormattingUtilFactory implements Factory<ProductsCustomFormattingUtil> {
    private final DclPaymentsModule module;
    private final Provider<ProductsConfiguration> productsConfigurationProvider;

    private DclPaymentsModule_ProvideProductsCustomFormattingUtilFactory(DclPaymentsModule dclPaymentsModule, Provider<ProductsConfiguration> provider) {
        this.module = dclPaymentsModule;
        this.productsConfigurationProvider = provider;
    }

    @Override // javax.inject.Provider
    public ProductsCustomFormattingUtil get() {
        return provideProductsCustomFormattingUtil(this.module, this.productsConfigurationProvider.get());
    }

    public static DclPaymentsModule_ProvideProductsCustomFormattingUtilFactory create(DclPaymentsModule dclPaymentsModule, Provider<ProductsConfiguration> provider) {
        return new DclPaymentsModule_ProvideProductsCustomFormattingUtilFactory(dclPaymentsModule, provider);
    }

    public static ProductsCustomFormattingUtil provideProductsCustomFormattingUtil(DclPaymentsModule dclPaymentsModule, ProductsConfiguration productsConfiguration) {
        return (ProductsCustomFormattingUtil) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideProductsCustomFormattingUtil(productsConfiguration));
    }
}
