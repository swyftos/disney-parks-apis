package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListStickyHeaderDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListFragmentModule_ProvideWalkUpStickyHeaderDAFactory implements e<c<?, ?>> {
    private final j<WalkUpListStickyHeaderDA> adapterProvider;
    private final WalkUpListFragmentModule module;

    private WalkUpListFragmentModule_ProvideWalkUpStickyHeaderDAFactory(WalkUpListFragmentModule walkUpListFragmentModule, j<WalkUpListStickyHeaderDA> jVar) {
        this.module = walkUpListFragmentModule;
        this.adapterProvider = jVar;
    }

    public static WalkUpListFragmentModule_ProvideWalkUpStickyHeaderDAFactory create(WalkUpListFragmentModule walkUpListFragmentModule, j<WalkUpListStickyHeaderDA> jVar) {
        return new WalkUpListFragmentModule_ProvideWalkUpStickyHeaderDAFactory(walkUpListFragmentModule, jVar);
    }

    public static c<?, ?> provideWalkUpStickyHeaderDA(WalkUpListFragmentModule walkUpListFragmentModule, WalkUpListStickyHeaderDA walkUpListStickyHeaderDA) {
        return (c) i.e(walkUpListFragmentModule.provideWalkUpStickyHeaderDA(walkUpListStickyHeaderDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m201get() {
        return provideWalkUpStickyHeaderDA(this.module, (WalkUpListStickyHeaderDA) this.adapterProvider.get());
    }
}
