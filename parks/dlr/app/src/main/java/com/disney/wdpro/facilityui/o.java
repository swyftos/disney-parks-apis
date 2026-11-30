package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class o implements tk0.e<androidx.lifecycle.r1> {
    private final tk0.j<com.disney.wdpro.facilityui.manager.n> facilityUIManagerProvider;
    private final tk0.j<com.disney.wdpro.facilityui.util.p> fdsFacilityAvailabilityCheckerProvider;
    private final d module;

    private o(d dVar, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<com.disney.wdpro.facilityui.util.p> jVar2) {
        this.module = dVar;
        this.facilityUIManagerProvider = jVar;
        this.fdsFacilityAvailabilityCheckerProvider = jVar2;
    }

    public static o a(d dVar, tk0.j<com.disney.wdpro.facilityui.manager.n> jVar, tk0.j<com.disney.wdpro.facilityui.util.p> jVar2) {
        return new o(dVar, jVar, jVar2);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.manager.n nVar, com.disney.wdpro.facilityui.util.p pVar) {
        return (androidx.lifecycle.r1) tk0.i.e(dVar.l(nVar, pVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.manager.n) this.facilityUIManagerProvider.get(), (com.disney.wdpro.facilityui.util.p) this.fdsFacilityAvailabilityCheckerProvider.get());
    }
}
