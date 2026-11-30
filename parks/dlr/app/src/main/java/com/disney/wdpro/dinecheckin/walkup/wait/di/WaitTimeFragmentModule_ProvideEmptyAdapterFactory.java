package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.EmptyViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideEmptyAdapterFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model>> delegateAdapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideEmptyAdapterFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model>> jVar) {
        this.module = waitTimeFragmentModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideEmptyAdapterFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model>> jVar) {
        return new WaitTimeFragmentModule_ProvideEmptyAdapterFactory(waitTimeFragmentModule, jVar);
    }

    public static c<?, ?> provideEmptyAdapter(WaitTimeFragmentModule waitTimeFragmentModule, WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(waitTimeFragmentModule.provideEmptyAdapter(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m247get() {
        return provideEmptyAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
