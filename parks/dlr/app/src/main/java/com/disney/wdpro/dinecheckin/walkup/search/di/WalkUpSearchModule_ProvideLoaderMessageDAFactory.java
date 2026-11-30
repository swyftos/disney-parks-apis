package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.LoaderMessageDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpSearchModule_ProvideLoaderMessageDAFactory implements e<c<?, ?>> {
    private final j<LoaderMessageDA> delegateAdapterProvider;
    private final WalkUpSearchModule module;

    private WalkUpSearchModule_ProvideLoaderMessageDAFactory(WalkUpSearchModule walkUpSearchModule, j<LoaderMessageDA> jVar) {
        this.module = walkUpSearchModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WalkUpSearchModule_ProvideLoaderMessageDAFactory create(WalkUpSearchModule walkUpSearchModule, j<LoaderMessageDA> jVar) {
        return new WalkUpSearchModule_ProvideLoaderMessageDAFactory(walkUpSearchModule, jVar);
    }

    public static c<?, ?> provideLoaderMessageDA(WalkUpSearchModule walkUpSearchModule, LoaderMessageDA loaderMessageDA) {
        return (c) i.e(walkUpSearchModule.provideLoaderMessageDA(loaderMessageDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m213get() {
        return provideLoaderMessageDA(this.module, (LoaderMessageDA) this.delegateAdapterProvider.get());
    }
}
