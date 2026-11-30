package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeContinueCtaViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideWaitTimeCtaAdapterFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<WaitTimeContinueCtaViewBinder, WaitTimeContinueCtaViewBinder.Model>> adapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideWaitTimeCtaAdapterFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<WaitTimeContinueCtaViewBinder, WaitTimeContinueCtaViewBinder.Model>> jVar) {
        this.module = waitTimeFragmentModule;
        this.adapterProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideWaitTimeCtaAdapterFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<WaitTimeContinueCtaViewBinder, WaitTimeContinueCtaViewBinder.Model>> jVar) {
        return new WaitTimeFragmentModule_ProvideWaitTimeCtaAdapterFactory(waitTimeFragmentModule, jVar);
    }

    public static c<?, ?> provideWaitTimeCtaAdapter(WaitTimeFragmentModule waitTimeFragmentModule, WiredDelegateAdapter<WaitTimeContinueCtaViewBinder, WaitTimeContinueCtaViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(waitTimeFragmentModule.provideWaitTimeCtaAdapter(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m257get() {
        return provideWaitTimeCtaAdapter(this.module, (WiredDelegateAdapter) this.adapterProvider.get());
    }
}
