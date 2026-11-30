package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.PreciseLocationServiceDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpSearchModule_ProvidePreciseLocationServiceDAFactory implements e<c<?, ?>> {
    private final j<PreciseLocationServiceDA> delegateAdapterProvider;
    private final WalkUpSearchModule module;

    private WalkUpSearchModule_ProvidePreciseLocationServiceDAFactory(WalkUpSearchModule walkUpSearchModule, j<PreciseLocationServiceDA> jVar) {
        this.module = walkUpSearchModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WalkUpSearchModule_ProvidePreciseLocationServiceDAFactory create(WalkUpSearchModule walkUpSearchModule, j<PreciseLocationServiceDA> jVar) {
        return new WalkUpSearchModule_ProvidePreciseLocationServiceDAFactory(walkUpSearchModule, jVar);
    }

    public static c<?, ?> providePreciseLocationServiceDA(WalkUpSearchModule walkUpSearchModule, PreciseLocationServiceDA preciseLocationServiceDA) {
        return (c) i.e(walkUpSearchModule.providePreciseLocationServiceDA(preciseLocationServiceDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m215get() {
        return providePreciseLocationServiceDA(this.module, (PreciseLocationServiceDA) this.delegateAdapterProvider.get());
    }
}
