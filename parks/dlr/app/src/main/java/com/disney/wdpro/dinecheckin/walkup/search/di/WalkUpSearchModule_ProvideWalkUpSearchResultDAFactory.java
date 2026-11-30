package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpSearchModule_ProvideWalkUpSearchResultDAFactory implements e<c<?, ?>> {
    private final j<WalkUpSearchResultDA> delegateAdapterProvider;
    private final WalkUpSearchModule module;

    private WalkUpSearchModule_ProvideWalkUpSearchResultDAFactory(WalkUpSearchModule walkUpSearchModule, j<WalkUpSearchResultDA> jVar) {
        this.module = walkUpSearchModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WalkUpSearchModule_ProvideWalkUpSearchResultDAFactory create(WalkUpSearchModule walkUpSearchModule, j<WalkUpSearchResultDA> jVar) {
        return new WalkUpSearchModule_ProvideWalkUpSearchResultDAFactory(walkUpSearchModule, jVar);
    }

    public static c<?, ?> provideWalkUpSearchResultDA(WalkUpSearchModule walkUpSearchModule, WalkUpSearchResultDA walkUpSearchResultDA) {
        return (c) i.e(walkUpSearchModule.provideWalkUpSearchResultDA(walkUpSearchResultDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m219get() {
        return provideWalkUpSearchResultDA(this.module, (WalkUpSearchResultDA) this.delegateAdapterProvider.get());
    }
}
