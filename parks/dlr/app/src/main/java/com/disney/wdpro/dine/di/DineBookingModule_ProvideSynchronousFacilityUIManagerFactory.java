package com.disney.wdpro.dine.di;

import com.disney.wdpro.facilityui.manager.e0;
import com.disney.wdpro.facilityui.manager.n;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineBookingModule_ProvideSynchronousFacilityUIManagerFactory implements e<n> {
    private final j<e0> implProvider;
    private final DineBookingModule module;

    private DineBookingModule_ProvideSynchronousFacilityUIManagerFactory(DineBookingModule dineBookingModule, j<e0> jVar) {
        this.module = dineBookingModule;
        this.implProvider = jVar;
    }

    public static DineBookingModule_ProvideSynchronousFacilityUIManagerFactory create(DineBookingModule dineBookingModule, j<e0> jVar) {
        return new DineBookingModule_ProvideSynchronousFacilityUIManagerFactory(dineBookingModule, jVar);
    }

    public static n provideSynchronousFacilityUIManager(DineBookingModule dineBookingModule, e0 e0Var) {
        return (n) i.e(dineBookingModule.provideSynchronousFacilityUIManager(e0Var));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public n m84get() {
        return provideSynchronousFacilityUIManager(this.module, (e0) this.implProvider.get());
    }
}
