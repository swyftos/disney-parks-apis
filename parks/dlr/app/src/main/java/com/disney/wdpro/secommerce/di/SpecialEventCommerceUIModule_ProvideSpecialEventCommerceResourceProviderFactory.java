package com.disney.wdpro.secommerce.di;

import android.content.Context;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceUIModule_ProvideSpecialEventCommerceResourceProviderFactory implements e<SpecialEventCommerceResourceProvider> {
    private final j<Context> contextProvider;
    private final SpecialEventCommerceUIModule module;
    private final j<SpecialEventCommerceConfiguration> specialEventCommerceConfigurationProvider;

    private SpecialEventCommerceUIModule_ProvideSpecialEventCommerceResourceProviderFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<Context> jVar, j<SpecialEventCommerceConfiguration> jVar2) {
        this.module = specialEventCommerceUIModule;
        this.contextProvider = jVar;
        this.specialEventCommerceConfigurationProvider = jVar2;
    }

    public static SpecialEventCommerceUIModule_ProvideSpecialEventCommerceResourceProviderFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<Context> jVar, j<SpecialEventCommerceConfiguration> jVar2) {
        return new SpecialEventCommerceUIModule_ProvideSpecialEventCommerceResourceProviderFactory(specialEventCommerceUIModule, jVar, jVar2);
    }

    public static SpecialEventCommerceResourceProvider provideSpecialEventCommerceResourceProvider(SpecialEventCommerceUIModule specialEventCommerceUIModule, Context context, SpecialEventCommerceConfiguration specialEventCommerceConfiguration) {
        return (SpecialEventCommerceResourceProvider) i.e(specialEventCommerceUIModule.provideSpecialEventCommerceResourceProvider(context, specialEventCommerceConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventCommerceResourceProvider m12get() {
        return provideSpecialEventCommerceResourceProvider(this.module, (Context) this.contextProvider.get(), (SpecialEventCommerceConfiguration) this.specialEventCommerceConfigurationProvider.get());
    }
}
