package com.go.disney.disneycruise.di;

import com.disney.wdpro.analytics.products.ProductsConfiguration;
import com.disney.wdpro.analytics.products.ProductsCustomFormattingUtil;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclPaymentsModule_ProvideProductsCustomFormattingUtilFactory implements Factory<ProductsCustomFormattingUtil> {
    private final DclPaymentsModule module;
    private final Provider<ProductsConfiguration> productsConfigurationProvider;

    private DclPaymentsModule_ProvideProductsCustomFormattingUtilFactory(DclPaymentsModule dclPaymentsModule, Provider<ProductsConfiguration> provider) {
        this.module = dclPaymentsModule;
        this.productsConfigurationProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductsCustomFormattingUtil m1110get() {
        return provideProductsCustomFormattingUtil(this.module, (ProductsConfiguration) this.productsConfigurationProvider.get());
    }

    public static DclPaymentsModule_ProvideProductsCustomFormattingUtilFactory create(DclPaymentsModule dclPaymentsModule, Provider<ProductsConfiguration> provider) {
        return new DclPaymentsModule_ProvideProductsCustomFormattingUtilFactory(dclPaymentsModule, provider);
    }

    public static ProductsCustomFormattingUtil provideProductsCustomFormattingUtil(DclPaymentsModule dclPaymentsModule, ProductsConfiguration productsConfiguration) {
        return (ProductsCustomFormattingUtil) Preconditions.checkNotNullFromProvides(dclPaymentsModule.provideProductsCustomFormattingUtil(productsConfiguration));
    }
}
