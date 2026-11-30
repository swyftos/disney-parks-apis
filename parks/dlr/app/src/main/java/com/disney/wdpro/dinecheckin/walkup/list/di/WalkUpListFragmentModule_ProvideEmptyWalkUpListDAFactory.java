package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.EmptyWalkUpListDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListFragmentModule_ProvideEmptyWalkUpListDAFactory implements e<c<?, ?>> {
    private final j<EmptyWalkUpListDA> adapterProvider;
    private final WalkUpListFragmentModule module;

    private WalkUpListFragmentModule_ProvideEmptyWalkUpListDAFactory(WalkUpListFragmentModule walkUpListFragmentModule, j<EmptyWalkUpListDA> jVar) {
        this.module = walkUpListFragmentModule;
        this.adapterProvider = jVar;
    }

    public static WalkUpListFragmentModule_ProvideEmptyWalkUpListDAFactory create(WalkUpListFragmentModule walkUpListFragmentModule, j<EmptyWalkUpListDA> jVar) {
        return new WalkUpListFragmentModule_ProvideEmptyWalkUpListDAFactory(walkUpListFragmentModule, jVar);
    }

    public static c<?, ?> provideEmptyWalkUpListDA(WalkUpListFragmentModule walkUpListFragmentModule, EmptyWalkUpListDA emptyWalkUpListDA) {
        return (c) i.e(walkUpListFragmentModule.provideEmptyWalkUpListDA(emptyWalkUpListDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m195get() {
        return provideEmptyWalkUpListDA(this.module, (EmptyWalkUpListDA) this.adapterProvider.get());
    }
}
