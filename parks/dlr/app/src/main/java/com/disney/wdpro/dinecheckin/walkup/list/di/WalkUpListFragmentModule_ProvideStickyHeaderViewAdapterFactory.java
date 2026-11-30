package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListAdapter;
import java.util.Map;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListFragmentModule_ProvideStickyHeaderViewAdapterFactory implements e<WalkUpListAdapter> {
    private final j<Map<Integer, c<?, ?>>> delegateAdaptersProvider;
    private final WalkUpListFragmentModule module;
    private final j<c<?, ?>> stickyHeaderDelegateAdapterProvider;

    private WalkUpListFragmentModule_ProvideStickyHeaderViewAdapterFactory(WalkUpListFragmentModule walkUpListFragmentModule, j<Map<Integer, c<?, ?>>> jVar, j<c<?, ?>> jVar2) {
        this.module = walkUpListFragmentModule;
        this.delegateAdaptersProvider = jVar;
        this.stickyHeaderDelegateAdapterProvider = jVar2;
    }

    public static WalkUpListFragmentModule_ProvideStickyHeaderViewAdapterFactory create(WalkUpListFragmentModule walkUpListFragmentModule, j<Map<Integer, c<?, ?>>> jVar, j<c<?, ?>> jVar2) {
        return new WalkUpListFragmentModule_ProvideStickyHeaderViewAdapterFactory(walkUpListFragmentModule, jVar, jVar2);
    }

    public static WalkUpListAdapter provideStickyHeaderViewAdapter(WalkUpListFragmentModule walkUpListFragmentModule, Map<Integer, c<?, ?>> map, c<?, ?> cVar) {
        return (WalkUpListAdapter) i.e(walkUpListFragmentModule.provideStickyHeaderViewAdapter(map, cVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListAdapter m199get() {
        return provideStickyHeaderViewAdapter(this.module, (Map) this.delegateAdaptersProvider.get(), (c) this.stickyHeaderDelegateAdapterProvider.get());
    }
}
