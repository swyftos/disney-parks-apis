package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.services.walkup.WalkUpUrlBuilder;
import com.disney.wdpro.dinecheckin.services.walkup.WalkUpUrlBuilderImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvideWalkUpUrlBuilderFactory implements tk0.e<WalkUpUrlBuilder> {
    private final j<WalkUpUrlBuilderImpl> implProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvideWalkUpUrlBuilderFactory(DineCheckInModule dineCheckInModule, j<WalkUpUrlBuilderImpl> jVar) {
        this.module = dineCheckInModule;
        this.implProvider = jVar;
    }

    public static DineCheckInModule_ProvideWalkUpUrlBuilderFactory create(DineCheckInModule dineCheckInModule, j<WalkUpUrlBuilderImpl> jVar) {
        return new DineCheckInModule_ProvideWalkUpUrlBuilderFactory(dineCheckInModule, jVar);
    }

    public static WalkUpUrlBuilder provideWalkUpUrlBuilder(DineCheckInModule dineCheckInModule, WalkUpUrlBuilderImpl walkUpUrlBuilderImpl) {
        return (WalkUpUrlBuilder) i.e(dineCheckInModule.provideWalkUpUrlBuilder(walkUpUrlBuilderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpUrlBuilder m112get() {
        return provideWalkUpUrlBuilder(this.module, (WalkUpUrlBuilderImpl) this.implProvider.get());
    }
}
