package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.api.UrlBuilder;
import com.disney.wdpro.mblecore.api.UrlBuilderImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes20.dex */
public final class MbleCoreModule_ProvideUrlBuilderFactory implements e<UrlBuilder> {
    private final j<UrlBuilderImpl> implProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideUrlBuilderFactory(MbleCoreModule mbleCoreModule, j<UrlBuilderImpl> jVar) {
        this.module = mbleCoreModule;
        this.implProvider = jVar;
    }

    public static MbleCoreModule_ProvideUrlBuilderFactory create(MbleCoreModule mbleCoreModule, j<UrlBuilderImpl> jVar) {
        return new MbleCoreModule_ProvideUrlBuilderFactory(mbleCoreModule, jVar);
    }

    public static UrlBuilder provideUrlBuilder(MbleCoreModule mbleCoreModule, UrlBuilderImpl urlBuilderImpl) {
        return (UrlBuilder) i.e(mbleCoreModule.provideUrlBuilder(urlBuilderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UrlBuilder m53get() {
        return provideUrlBuilder(this.module, (UrlBuilderImpl) this.implProvider.get());
    }
}
