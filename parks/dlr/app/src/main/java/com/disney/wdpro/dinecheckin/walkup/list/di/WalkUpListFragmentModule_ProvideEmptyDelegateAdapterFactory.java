package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.EmptyViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListFragmentModule_ProvideEmptyDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model>> delegateAdapterProvider;
    private final WalkUpListFragmentModule module;

    private WalkUpListFragmentModule_ProvideEmptyDelegateAdapterFactory(WalkUpListFragmentModule walkUpListFragmentModule, j<WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model>> jVar) {
        this.module = walkUpListFragmentModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WalkUpListFragmentModule_ProvideEmptyDelegateAdapterFactory create(WalkUpListFragmentModule walkUpListFragmentModule, j<WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model>> jVar) {
        return new WalkUpListFragmentModule_ProvideEmptyDelegateAdapterFactory(walkUpListFragmentModule, jVar);
    }

    public static c<?, ?> provideEmptyDelegateAdapter(WalkUpListFragmentModule walkUpListFragmentModule, WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(walkUpListFragmentModule.provideEmptyDelegateAdapter(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m194get() {
        return provideEmptyDelegateAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
