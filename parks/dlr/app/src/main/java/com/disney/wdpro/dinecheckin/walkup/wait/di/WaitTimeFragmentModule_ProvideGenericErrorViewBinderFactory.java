package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeGenericErrorDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideGenericErrorViewBinderFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<WaitTimeGenericErrorDA, WaitTimeGenericErrorDA.Model>> adapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideGenericErrorViewBinderFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<WaitTimeGenericErrorDA, WaitTimeGenericErrorDA.Model>> jVar) {
        this.module = waitTimeFragmentModule;
        this.adapterProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideGenericErrorViewBinderFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<WaitTimeGenericErrorDA, WaitTimeGenericErrorDA.Model>> jVar) {
        return new WaitTimeFragmentModule_ProvideGenericErrorViewBinderFactory(waitTimeFragmentModule, jVar);
    }

    public static c<?, ?> provideGenericErrorViewBinder(WaitTimeFragmentModule waitTimeFragmentModule, WiredDelegateAdapter<WaitTimeGenericErrorDA, WaitTimeGenericErrorDA.Model> wiredDelegateAdapter) {
        return (c) i.e(waitTimeFragmentModule.provideGenericErrorViewBinder(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m250get() {
        return provideGenericErrorViewBinder(this.module, (WiredDelegateAdapter) this.adapterProvider.get());
    }
}
