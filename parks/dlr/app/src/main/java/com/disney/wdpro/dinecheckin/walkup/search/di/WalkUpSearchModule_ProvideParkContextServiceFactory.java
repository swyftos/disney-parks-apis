package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.dinecheckin.analytics.ParkContextServiceImpl;
import jp.c;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpSearchModule_ProvideParkContextServiceFactory implements e<c> {
    private final j<ParkContextServiceImpl> implProvider;
    private final WalkUpSearchModule module;

    private WalkUpSearchModule_ProvideParkContextServiceFactory(WalkUpSearchModule walkUpSearchModule, j<ParkContextServiceImpl> jVar) {
        this.module = walkUpSearchModule;
        this.implProvider = jVar;
    }

    public static WalkUpSearchModule_ProvideParkContextServiceFactory create(WalkUpSearchModule walkUpSearchModule, j<ParkContextServiceImpl> jVar) {
        return new WalkUpSearchModule_ProvideParkContextServiceFactory(walkUpSearchModule, jVar);
    }

    public static c provideParkContextService(WalkUpSearchModule walkUpSearchModule, ParkContextServiceImpl parkContextServiceImpl) {
        return (c) i.e(walkUpSearchModule.provideParkContextService(parkContextServiceImpl));
    }

    public c get() {
        return provideParkContextService(this.module, (ParkContextServiceImpl) this.implProvider.get());
    }
}
