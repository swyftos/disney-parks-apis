package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.LocationServicesDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class WalkUpListFragmentModule_ProvideLocationServicesDAFactory implements e<c<?, ?>> {
    private final j<LocationServicesDA> delegateAdapterProvider;
    private final WalkUpListFragmentModule module;

    private WalkUpListFragmentModule_ProvideLocationServicesDAFactory(WalkUpListFragmentModule walkUpListFragmentModule, j<LocationServicesDA> jVar) {
        this.module = walkUpListFragmentModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WalkUpListFragmentModule_ProvideLocationServicesDAFactory create(WalkUpListFragmentModule walkUpListFragmentModule, j<LocationServicesDA> jVar) {
        return new WalkUpListFragmentModule_ProvideLocationServicesDAFactory(walkUpListFragmentModule, jVar);
    }

    public static c<?, ?> provideLocationServicesDA(WalkUpListFragmentModule walkUpListFragmentModule, LocationServicesDA locationServicesDA) {
        return (c) i.e(walkUpListFragmentModule.provideLocationServicesDA(locationServicesDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m197get() {
        return provideLocationServicesDA(this.module, (LocationServicesDA) this.delegateAdapterProvider.get());
    }
}
