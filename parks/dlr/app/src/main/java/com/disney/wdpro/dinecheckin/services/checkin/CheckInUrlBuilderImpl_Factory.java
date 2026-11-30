package com.disney.wdpro.dinecheckin.services.checkin;

import com.disney.wdpro.dinecheckin.services.checkin.model.DineCheckInServiceEnvironment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInUrlBuilderImpl_Factory implements e<CheckInUrlBuilderImpl> {
    private final j<DineCheckInServiceEnvironment> environmentProvider;

    private CheckInUrlBuilderImpl_Factory(j<DineCheckInServiceEnvironment> jVar) {
        this.environmentProvider = jVar;
    }

    public static CheckInUrlBuilderImpl_Factory create(j<DineCheckInServiceEnvironment> jVar) {
        return new CheckInUrlBuilderImpl_Factory(jVar);
    }

    public static CheckInUrlBuilderImpl newInstance(DineCheckInServiceEnvironment dineCheckInServiceEnvironment) {
        return new CheckInUrlBuilderImpl(dineCheckInServiceEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInUrlBuilderImpl m169get() {
        return newInstance((DineCheckInServiceEnvironment) this.environmentProvider.get());
    }
}
