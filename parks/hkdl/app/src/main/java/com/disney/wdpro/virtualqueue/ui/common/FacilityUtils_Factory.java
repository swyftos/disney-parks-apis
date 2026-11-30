package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class FacilityUtils_Factory implements dl0.e<FacilityUtils> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<js.m> facilityRepositoryProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private FacilityUtils_Factory(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2, dl0.j<js.m> jVar3) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
    }

    public static FacilityUtils_Factory create(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2, dl0.j<js.m> jVar3) {
        return new FacilityUtils_Factory(jVar, jVar2, jVar3);
    }

    public static FacilityUtils newInstance(Context context, com.disney.wdpro.commons.n nVar, js.m mVar) {
        return new FacilityUtils(context, nVar, mVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityUtils m245get() {
        return newInstance((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (js.m) this.facilityRepositoryProvider.get());
    }
}
