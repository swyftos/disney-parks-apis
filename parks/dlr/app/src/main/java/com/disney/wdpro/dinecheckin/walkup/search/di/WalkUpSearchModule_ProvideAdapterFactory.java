package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultsAdapter;
import java.util.Map;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpSearchModule_ProvideAdapterFactory implements e<WalkUpSearchResultsAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final WalkUpSearchModule module;

    private WalkUpSearchModule_ProvideAdapterFactory(WalkUpSearchModule walkUpSearchModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = walkUpSearchModule;
        this.mapProvider = jVar;
    }

    public static WalkUpSearchModule_ProvideAdapterFactory create(WalkUpSearchModule walkUpSearchModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new WalkUpSearchModule_ProvideAdapterFactory(walkUpSearchModule, jVar);
    }

    public static WalkUpSearchResultsAdapter provideAdapter(WalkUpSearchModule walkUpSearchModule, Map<Integer, c<?, ?>> map) {
        return (WalkUpSearchResultsAdapter) i.e(walkUpSearchModule.provideAdapter(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpSearchResultsAdapter m210get() {
        return provideAdapter(this.module, (Map) this.mapProvider.get());
    }
}
