package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.LocationServicesDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideLocationServicesDAFactory implements e<c<?, ?>> {
    private final j<LocationServicesDA> delegateAdapterProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideLocationServicesDAFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<LocationServicesDA> jVar) {
        this.module = waitTimeFragmentModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideLocationServicesDAFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<LocationServicesDA> jVar) {
        return new WaitTimeFragmentModule_ProvideLocationServicesDAFactory(waitTimeFragmentModule, jVar);
    }

    public static c<?, ?> provideLocationServicesDA(WaitTimeFragmentModule waitTimeFragmentModule, LocationServicesDA locationServicesDA) {
        return (c) i.e(waitTimeFragmentModule.provideLocationServicesDA(locationServicesDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m255get() {
        return provideLocationServicesDA(this.module, (LocationServicesDA) this.delegateAdapterProvider.get());
    }
}
