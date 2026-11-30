package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.data.services.util.UrlBuilder;
import com.disney.wdpro.opp.dine.data.services.util.UrlBuilderImpl;

/* JADX INFO: loaded from: classes14.dex */
public final class OppDineModule_ProvideUrlBuilderFactory implements jm0.e<UrlBuilder> {
    private final jm0.j<UrlBuilderImpl> implProvider;
    private final OppDineModule module;

    private OppDineModule_ProvideUrlBuilderFactory(OppDineModule oppDineModule, jm0.j<UrlBuilderImpl> jVar) {
        this.module = oppDineModule;
        this.implProvider = jVar;
    }

    public static OppDineModule_ProvideUrlBuilderFactory create(OppDineModule oppDineModule, jm0.j<UrlBuilderImpl> jVar) {
        return new OppDineModule_ProvideUrlBuilderFactory(oppDineModule, jVar);
    }

    public static UrlBuilder provideUrlBuilder(OppDineModule oppDineModule, UrlBuilderImpl urlBuilderImpl) {
        return (UrlBuilder) jm0.i.e(oppDineModule.provideUrlBuilder(urlBuilderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UrlBuilder m1271get() {
        return provideUrlBuilder(this.module, (UrlBuilderImpl) this.implProvider.get());
    }
}
