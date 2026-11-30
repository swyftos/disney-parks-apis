package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class FacilityUtils_Factory implements tk0.e<FacilityUtils> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<yn.l> facilityRepositoryProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private FacilityUtils_Factory(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<yn.l> jVar3) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
    }

    public static FacilityUtils_Factory create(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<yn.l> jVar3) {
        return new FacilityUtils_Factory(jVar, jVar2, jVar3);
    }

    public static FacilityUtils newInstance(Context context, com.disney.wdpro.commons.n nVar, yn.l lVar) {
        return new FacilityUtils(context, nVar, lVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacilityUtils m228get() {
        return newInstance((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (yn.l) this.facilityRepositoryProvider.get());
    }
}
