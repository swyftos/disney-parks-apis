package com.disney.wdpro.dinecheckin.services.walkup;

import com.disney.wdpro.dinecheckin.services.checkin.model.DineCheckInServiceEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpUrlBuilderImpl_Factory implements e<WalkUpUrlBuilderImpl> {
    private final j<DineCheckInServiceEnvironment> environmentProvider;

    private WalkUpUrlBuilderImpl_Factory(j<DineCheckInServiceEnvironment> jVar) {
        this.environmentProvider = jVar;
    }

    public static WalkUpUrlBuilderImpl_Factory create(j<DineCheckInServiceEnvironment> jVar) {
        return new WalkUpUrlBuilderImpl_Factory(jVar);
    }

    public static WalkUpUrlBuilderImpl newInstance(DineCheckInServiceEnvironment dineCheckInServiceEnvironment) {
        return new WalkUpUrlBuilderImpl(dineCheckInServiceEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpUrlBuilderImpl m171get() {
        return newInstance((DineCheckInServiceEnvironment) this.environmentProvider.get());
    }
}
