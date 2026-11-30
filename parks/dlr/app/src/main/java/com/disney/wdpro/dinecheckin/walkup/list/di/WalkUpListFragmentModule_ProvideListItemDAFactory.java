package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListItemAccessibilityDA;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListItemDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListFragmentModule_ProvideListItemDAFactory implements e<c<?, ?>> {
    private final j<WalkUpListItemAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<WalkUpListItemDA> adapterProvider;
    private final WalkUpListFragmentModule module;

    private WalkUpListFragmentModule_ProvideListItemDAFactory(WalkUpListFragmentModule walkUpListFragmentModule, j<WalkUpListItemDA> jVar, j<WalkUpListItemAccessibilityDA> jVar2) {
        this.module = walkUpListFragmentModule;
        this.adapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static WalkUpListFragmentModule_ProvideListItemDAFactory create(WalkUpListFragmentModule walkUpListFragmentModule, j<WalkUpListItemDA> jVar, j<WalkUpListItemAccessibilityDA> jVar2) {
        return new WalkUpListFragmentModule_ProvideListItemDAFactory(walkUpListFragmentModule, jVar, jVar2);
    }

    public static c<?, ?> provideListItemDA(WalkUpListFragmentModule walkUpListFragmentModule, WalkUpListItemDA walkUpListItemDA, WalkUpListItemAccessibilityDA walkUpListItemAccessibilityDA) {
        return (c) i.e(walkUpListFragmentModule.provideListItemDA(walkUpListItemDA, walkUpListItemAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m196get() {
        return provideListItemDA(this.module, (WalkUpListItemDA) this.adapterProvider.get(), (WalkUpListItemAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
