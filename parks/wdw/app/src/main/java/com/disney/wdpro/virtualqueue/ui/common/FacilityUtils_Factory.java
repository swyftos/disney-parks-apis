package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;

/* JADX INFO: loaded from: classes30.dex */
public final class FacilityUtils_Factory implements jm0.e<FacilityUtils> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private FacilityUtils_Factory(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2, jm0.j<oo.m> jVar3) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
    }

    public static FacilityUtils_Factory create(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2, jm0.j<oo.m> jVar3) {
        return new FacilityUtils_Factory(jVar, jVar2, jVar3);
    }

    public static FacilityUtils newInstance(Context context, com.disney.wdpro.commons.n nVar, oo.m mVar) {
        return new FacilityUtils(context, nVar, mVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityUtils m131get() {
        return newInstance((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (oo.m) this.facilityRepositoryProvider.get());
    }
}
