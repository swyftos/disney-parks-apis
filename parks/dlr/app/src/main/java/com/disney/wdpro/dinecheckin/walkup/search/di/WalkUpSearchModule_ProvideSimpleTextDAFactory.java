package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.SimpleTextDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpSearchModule_ProvideSimpleTextDAFactory implements e<c<?, ?>> {
    private final j<SimpleTextDA> delegateAdapterProvider;
    private final WalkUpSearchModule module;

    private WalkUpSearchModule_ProvideSimpleTextDAFactory(WalkUpSearchModule walkUpSearchModule, j<SimpleTextDA> jVar) {
        this.module = walkUpSearchModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WalkUpSearchModule_ProvideSimpleTextDAFactory create(WalkUpSearchModule walkUpSearchModule, j<SimpleTextDA> jVar) {
        return new WalkUpSearchModule_ProvideSimpleTextDAFactory(walkUpSearchModule, jVar);
    }

    public static c<?, ?> provideSimpleTextDA(WalkUpSearchModule walkUpSearchModule, SimpleTextDA simpleTextDA) {
        return (c) i.e(walkUpSearchModule.provideSimpleTextDA(simpleTextDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m218get() {
        return provideSimpleTextDA(this.module, (SimpleTextDA) this.delegateAdapterProvider.get());
    }
}
