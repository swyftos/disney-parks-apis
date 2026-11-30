package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.LoaderViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideLoaderDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<LoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel>> delegateAdapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideLoaderDelegateAdapterFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<LoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel>> jVar) {
        this.module = waitTimeFragmentModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideLoaderDelegateAdapterFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<LoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel>> jVar) {
        return new WaitTimeFragmentModule_ProvideLoaderDelegateAdapterFactory(waitTimeFragmentModule, jVar);
    }

    public static c<?, ?> provideLoaderDelegateAdapter(WaitTimeFragmentModule waitTimeFragmentModule, WiredDelegateAdapter<LoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel> wiredDelegateAdapter) {
        return (c) i.e(waitTimeFragmentModule.provideLoaderDelegateAdapter(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m254get() {
        return provideLoaderDelegateAdapter(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
