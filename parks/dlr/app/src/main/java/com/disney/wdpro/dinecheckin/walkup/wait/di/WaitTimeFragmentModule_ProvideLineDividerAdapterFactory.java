package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.DineLineDividerViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideLineDividerAdapterFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<DineLineDividerViewBinder, DineLineDividerViewBinder.Model>> adapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideLineDividerAdapterFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<DineLineDividerViewBinder, DineLineDividerViewBinder.Model>> jVar) {
        this.module = waitTimeFragmentModule;
        this.adapterProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideLineDividerAdapterFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<DineLineDividerViewBinder, DineLineDividerViewBinder.Model>> jVar) {
        return new WaitTimeFragmentModule_ProvideLineDividerAdapterFactory(waitTimeFragmentModule, jVar);
    }

    public static c<?, ?> provideLineDividerAdapter(WaitTimeFragmentModule waitTimeFragmentModule, WiredDelegateAdapter<DineLineDividerViewBinder, DineLineDividerViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(waitTimeFragmentModule.provideLineDividerAdapter(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m253get() {
        return provideLineDividerAdapter(this.module, (WiredDelegateAdapter) this.adapterProvider.get());
    }
}
