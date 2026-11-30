package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.SimpleHeaderDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class WalkUpSearchModule_ProvideSimpleHeaderDAFactory implements e<c<?, ?>> {
    private final j<SimpleHeaderDA> delegateAdapterProvider;
    private final WalkUpSearchModule module;

    private WalkUpSearchModule_ProvideSimpleHeaderDAFactory(WalkUpSearchModule walkUpSearchModule, j<SimpleHeaderDA> jVar) {
        this.module = walkUpSearchModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WalkUpSearchModule_ProvideSimpleHeaderDAFactory create(WalkUpSearchModule walkUpSearchModule, j<SimpleHeaderDA> jVar) {
        return new WalkUpSearchModule_ProvideSimpleHeaderDAFactory(walkUpSearchModule, jVar);
    }

    public static c<?, ?> provideSimpleHeaderDA(WalkUpSearchModule walkUpSearchModule, SimpleHeaderDA simpleHeaderDA) {
        return (c) i.e(walkUpSearchModule.provideSimpleHeaderDA(simpleHeaderDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m217get() {
        return provideSimpleHeaderDA(this.module, (SimpleHeaderDA) this.delegateAdapterProvider.get());
    }
}
