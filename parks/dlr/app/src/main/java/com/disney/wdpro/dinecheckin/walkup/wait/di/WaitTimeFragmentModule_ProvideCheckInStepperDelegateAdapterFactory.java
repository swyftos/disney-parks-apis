package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimePartySizeViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideCheckInStepperDelegateAdapterFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<WaitTimePartySizeViewBinder, WaitTimePartySizeViewBinder.Model>> adapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideCheckInStepperDelegateAdapterFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<WaitTimePartySizeViewBinder, WaitTimePartySizeViewBinder.Model>> jVar) {
        this.module = waitTimeFragmentModule;
        this.adapterProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideCheckInStepperDelegateAdapterFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<WaitTimePartySizeViewBinder, WaitTimePartySizeViewBinder.Model>> jVar) {
        return new WaitTimeFragmentModule_ProvideCheckInStepperDelegateAdapterFactory(waitTimeFragmentModule, jVar);
    }

    public static c<?, ?> provideCheckInStepperDelegateAdapter(WaitTimeFragmentModule waitTimeFragmentModule, WiredDelegateAdapter<WaitTimePartySizeViewBinder, WaitTimePartySizeViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(waitTimeFragmentModule.provideCheckInStepperDelegateAdapter(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m244get() {
        return provideCheckInStepperDelegateAdapter(this.module, (WiredDelegateAdapter) this.adapterProvider.get());
    }
}
