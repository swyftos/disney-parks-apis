package com.disney.wdpro.dine.di;

import com.disney.wdpro.facilityui.manager.g0;
import com.disney.wdpro.facilityui.manager.p;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineBookingModule_ProvideSynchronousFacilityUIManagerFactory implements e<p> {
    private final j<g0> implProvider;
    private final DineBookingModule module;

    private DineBookingModule_ProvideSynchronousFacilityUIManagerFactory(DineBookingModule dineBookingModule, j<g0> jVar) {
        this.module = dineBookingModule;
        this.implProvider = jVar;
    }

    public static DineBookingModule_ProvideSynchronousFacilityUIManagerFactory create(DineBookingModule dineBookingModule, j<g0> jVar) {
        return new DineBookingModule_ProvideSynchronousFacilityUIManagerFactory(dineBookingModule, jVar);
    }

    public static p provideSynchronousFacilityUIManager(DineBookingModule dineBookingModule, g0 g0Var) {
        return (p) i.e(dineBookingModule.provideSynchronousFacilityUIManager(g0Var));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public p m120get() {
        return provideSynchronousFacilityUIManager(this.module, (g0) this.implProvider.get());
    }
}
