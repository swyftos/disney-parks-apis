package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.ResultsHeaderDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class WalkUpSearchModule_ProvideResultsHeaderDAFactory implements e<c<?, ?>> {
    private final j<ResultsHeaderDA> delegateAdapterProvider;
    private final WalkUpSearchModule module;

    private WalkUpSearchModule_ProvideResultsHeaderDAFactory(WalkUpSearchModule walkUpSearchModule, j<ResultsHeaderDA> jVar) {
        this.module = walkUpSearchModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WalkUpSearchModule_ProvideResultsHeaderDAFactory create(WalkUpSearchModule walkUpSearchModule, j<ResultsHeaderDA> jVar) {
        return new WalkUpSearchModule_ProvideResultsHeaderDAFactory(walkUpSearchModule, jVar);
    }

    public static c<?, ?> provideResultsHeaderDA(WalkUpSearchModule walkUpSearchModule, ResultsHeaderDA resultsHeaderDA) {
        return (c) i.e(walkUpSearchModule.provideResultsHeaderDA(resultsHeaderDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m216get() {
        return provideResultsHeaderDA(this.module, (ResultsHeaderDA) this.delegateAdapterProvider.get());
    }
}
