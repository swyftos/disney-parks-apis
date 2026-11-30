package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.data.services.util.UrlBuilder;
import com.disney.wdpro.opp.dine.data.services.util.UrlBuilderImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideUrlBuilderFactory implements tk0.e<UrlBuilder> {
    private final tk0.j<UrlBuilderImpl> implProvider;
    private final OppDineModule module;

    private OppDineModule_ProvideUrlBuilderFactory(OppDineModule oppDineModule, tk0.j<UrlBuilderImpl> jVar) {
        this.module = oppDineModule;
        this.implProvider = jVar;
    }

    public static OppDineModule_ProvideUrlBuilderFactory create(OppDineModule oppDineModule, tk0.j<UrlBuilderImpl> jVar) {
        return new OppDineModule_ProvideUrlBuilderFactory(oppDineModule, jVar);
    }

    public static UrlBuilder provideUrlBuilder(OppDineModule oppDineModule, UrlBuilderImpl urlBuilderImpl) {
        return (UrlBuilder) tk0.i.e(oppDineModule.provideUrlBuilder(urlBuilderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UrlBuilder m1271get() {
        return provideUrlBuilder(this.module, (UrlBuilderImpl) this.implProvider.get());
    }
}
