package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WalkUpErrorViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideErrorViewBinderFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<WalkUpErrorViewBinder, WalkUpErrorViewBinder.Model>> adapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideErrorViewBinderFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<WalkUpErrorViewBinder, WalkUpErrorViewBinder.Model>> jVar) {
        this.module = waitTimeFragmentModule;
        this.adapterProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideErrorViewBinderFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<WalkUpErrorViewBinder, WalkUpErrorViewBinder.Model>> jVar) {
        return new WaitTimeFragmentModule_ProvideErrorViewBinderFactory(waitTimeFragmentModule, jVar);
    }

    public static c<?, ?> provideErrorViewBinder(WaitTimeFragmentModule waitTimeFragmentModule, WiredDelegateAdapter<WalkUpErrorViewBinder, WalkUpErrorViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(waitTimeFragmentModule.provideErrorViewBinder(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m248get() {
        return provideErrorViewBinder(this.module, (WiredDelegateAdapter) this.adapterProvider.get());
    }
}
