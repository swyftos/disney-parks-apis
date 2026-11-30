package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements jm0.e<androidx.lifecycle.r1> {
    private final jm0.j<com.disney.wdpro.facilityui.manager.p> facilityUIManagerProvider;
    private final jm0.j<com.disney.wdpro.facilityui.util.p> fdsFacilityAvailabilityCheckerProvider;
    private final d module;

    private o(d dVar, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar, jm0.j<com.disney.wdpro.facilityui.util.p> jVar2) {
        this.module = dVar;
        this.facilityUIManagerProvider = jVar;
        this.fdsFacilityAvailabilityCheckerProvider = jVar2;
    }

    public static o a(d dVar, jm0.j<com.disney.wdpro.facilityui.manager.p> jVar, jm0.j<com.disney.wdpro.facilityui.util.p> jVar2) {
        return new o(dVar, jVar, jVar2);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.manager.p pVar, com.disney.wdpro.facilityui.util.p pVar2) {
        return (androidx.lifecycle.r1) jm0.i.e(dVar.l(pVar, pVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.manager.p) this.facilityUIManagerProvider.get(), (com.disney.wdpro.facilityui.util.p) this.fdsFacilityAvailabilityCheckerProvider.get());
    }
}
