package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListStickyHeaderDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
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
