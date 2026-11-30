package com.disney.wdpro.dinecheckin.walkup.list.di;

import com.disney.wdpro.dinecheckin.analytics.ParkContextServiceImpl;
import jp.c;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpListFragmentModule_ProvideParkContextServiceFactory implements e<c> {
    private final j<ParkContextServiceImpl> implProvider;
    private final WalkUpListFragmentModule module;

    private WalkUpListFragmentModule_ProvideParkContextServiceFactory(WalkUpListFragmentModule walkUpListFragmentModule, j<ParkContextServiceImpl> jVar) {
        this.module = walkUpListFragmentModule;
        this.implProvider = jVar;
    }

    public static WalkUpListFragmentModule_ProvideParkContextServiceFactory create(WalkUpListFragmentModule walkUpListFragmentModule, j<ParkContextServiceImpl> jVar) {
        return new WalkUpListFragmentModule_ProvideParkContextServiceFactory(walkUpListFragmentModule, jVar);
    }

    public static c provideParkContextService(WalkUpListFragmentModule walkUpListFragmentModule, ParkContextServiceImpl parkContextServiceImpl) {
        return (c) i.e(walkUpListFragmentModule.provideParkContextService(parkContextServiceImpl));
    }

    public c get() {
        return provideParkContextService(this.module, (ParkContextServiceImpl) this.implProvider.get());
    }
}
