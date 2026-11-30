package com.disney.wdpro.secommerce.di;

import android.content.Context;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.SpecialEventCommerceLocalContext;
import com.google.gson.Gson;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventCommerceUIModule_ProvideSpecialEventCommerceLocalContextFactory implements e<SpecialEventCommerceLocalContext> {
    private final j<SpecialEventCommerceConfiguration> apCommerceConfigurationProvider;
    private final j<Context> contextProvider;
    private final j<Gson> gsonProvider;
    private final SpecialEventCommerceUIModule module;

    private SpecialEventCommerceUIModule_ProvideSpecialEventCommerceLocalContextFactory(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<Context> jVar, j<SpecialEventCommerceConfiguration> jVar2, j<Gson> jVar3) {
        this.module = specialEventCommerceUIModule;
        this.contextProvider = jVar;
        this.apCommerceConfigurationProvider = jVar2;
        this.gsonProvider = jVar3;
    }

    public static SpecialEventCommerceUIModule_ProvideSpecialEventCommerceLocalContextFactory create(SpecialEventCommerceUIModule specialEventCommerceUIModule, j<Context> jVar, j<SpecialEventCommerceConfiguration> jVar2, j<Gson> jVar3) {
        return new SpecialEventCommerceUIModule_ProvideSpecialEventCommerceLocalContextFactory(specialEventCommerceUIModule, jVar, jVar2, jVar3);
    }

    public static SpecialEventCommerceLocalContext provideSpecialEventCommerceLocalContext(SpecialEventCommerceUIModule specialEventCommerceUIModule, Context context, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, Gson gson) {
        return (SpecialEventCommerceLocalContext) i.e(specialEventCommerceUIModule.provideSpecialEventCommerceLocalContext(context, specialEventCommerceConfiguration, gson));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventCommerceLocalContext m11get() {
        return provideSpecialEventCommerceLocalContext(this.module, (Context) this.contextProvider.get(), (SpecialEventCommerceConfiguration) this.apCommerceConfigurationProvider.get(), (Gson) this.gsonProvider.get());
    }
}
