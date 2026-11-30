package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.EstimatedWaitTimeViewBinder;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class WaitTimeFragmentModule_ProvideWaitTimeAdapterFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<EstimatedWaitTimeViewBinder, EstimatedWaitTimeViewBinder.Model>> adapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideWaitTimeAdapterFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<EstimatedWaitTimeViewBinder, EstimatedWaitTimeViewBinder.Model>> jVar) {
        this.module = waitTimeFragmentModule;
        this.adapterProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideWaitTimeAdapterFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<EstimatedWaitTimeViewBinder, EstimatedWaitTimeViewBinder.Model>> jVar) {
        return new WaitTimeFragmentModule_ProvideWaitTimeAdapterFactory(waitTimeFragmentModule, jVar);
    }

    public static c<?, ?> provideWaitTimeAdapter(WaitTimeFragmentModule waitTimeFragmentModule, WiredDelegateAdapter<EstimatedWaitTimeViewBinder, EstimatedWaitTimeViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(waitTimeFragmentModule.provideWaitTimeAdapter(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m256get() {
        return provideWaitTimeAdapter(this.module, (WiredDelegateAdapter) this.adapterProvider.get());
    }
}
