package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.WiredDelegateAdapter;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.ConflictWalkUpCardViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideConflictCardViewBinderFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<ConflictWalkUpCardViewBinder, ConflictWalkUpCardViewBinder.Model>> adapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideConflictCardViewBinderFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<ConflictWalkUpCardViewBinder, ConflictWalkUpCardViewBinder.Model>> jVar) {
        this.module = waitTimeFragmentModule;
        this.adapterProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideConflictCardViewBinderFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<WiredDelegateAdapter<ConflictWalkUpCardViewBinder, ConflictWalkUpCardViewBinder.Model>> jVar) {
        return new WaitTimeFragmentModule_ProvideConflictCardViewBinderFactory(waitTimeFragmentModule, jVar);
    }

    public static c<?, ?> provideConflictCardViewBinder(WaitTimeFragmentModule waitTimeFragmentModule, WiredDelegateAdapter<ConflictWalkUpCardViewBinder, ConflictWalkUpCardViewBinder.Model> wiredDelegateAdapter) {
        return (c) i.e(waitTimeFragmentModule.provideConflictCardViewBinder(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m246get() {
        return provideConflictCardViewBinder(this.module, (WiredDelegateAdapter) this.adapterProvider.get());
    }
}
