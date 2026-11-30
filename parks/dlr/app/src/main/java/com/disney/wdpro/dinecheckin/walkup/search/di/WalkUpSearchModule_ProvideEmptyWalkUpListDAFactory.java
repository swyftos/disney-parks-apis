package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.EmptyWalkUpListDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpSearchModule_ProvideEmptyWalkUpListDAFactory implements e<c<?, ?>> {
    private final j<EmptyWalkUpListDA> delegateAdapterProvider;
    private final WalkUpSearchModule module;

    private WalkUpSearchModule_ProvideEmptyWalkUpListDAFactory(WalkUpSearchModule walkUpSearchModule, j<EmptyWalkUpListDA> jVar) {
        this.module = walkUpSearchModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WalkUpSearchModule_ProvideEmptyWalkUpListDAFactory create(WalkUpSearchModule walkUpSearchModule, j<EmptyWalkUpListDA> jVar) {
        return new WalkUpSearchModule_ProvideEmptyWalkUpListDAFactory(walkUpSearchModule, jVar);
    }

    public static c<?, ?> provideEmptyWalkUpListDA(WalkUpSearchModule walkUpSearchModule, EmptyWalkUpListDA emptyWalkUpListDA) {
        return (c) i.e(walkUpSearchModule.provideEmptyWalkUpListDA(emptyWalkUpListDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m211get() {
        return provideEmptyWalkUpListDA(this.module, (EmptyWalkUpListDA) this.delegateAdapterProvider.get());
    }
}
