package com.disney.wdpro.commerce_hybrid_ui.dine.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.dine.utils.ForbiddenCountriesHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class DineHybridUIModule_ProvideForbiddenCountriesHelperFactory implements e<ForbiddenCountriesHelper> {
    private final j<CommerceHybridConfiguration> commerceHybridConfigurationProvider;
    private final j<Context> contextProvider;
    private final DineHybridUIModule module;

    private DineHybridUIModule_ProvideForbiddenCountriesHelperFactory(DineHybridUIModule dineHybridUIModule, j<Context> jVar, j<CommerceHybridConfiguration> jVar2) {
        this.module = dineHybridUIModule;
        this.contextProvider = jVar;
        this.commerceHybridConfigurationProvider = jVar2;
    }

    public static DineHybridUIModule_ProvideForbiddenCountriesHelperFactory create(DineHybridUIModule dineHybridUIModule, j<Context> jVar, j<CommerceHybridConfiguration> jVar2) {
        return new DineHybridUIModule_ProvideForbiddenCountriesHelperFactory(dineHybridUIModule, jVar, jVar2);
    }

    public static ForbiddenCountriesHelper provideForbiddenCountriesHelper(DineHybridUIModule dineHybridUIModule, Context context, CommerceHybridConfiguration commerceHybridConfiguration) {
        return (ForbiddenCountriesHelper) i.e(dineHybridUIModule.provideForbiddenCountriesHelper(context, commerceHybridConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ForbiddenCountriesHelper m36get() {
        return provideForbiddenCountriesHelper(this.module, (Context) this.contextProvider.get(), (CommerceHybridConfiguration) this.commerceHybridConfigurationProvider.get());
    }
}
