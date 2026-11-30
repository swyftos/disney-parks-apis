package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class f0 implements tk0.e<androidx.lifecycle.r1> {
    private final tk0.j<com.disney.wdpro.facilityui.manager.g> calendarSchedulesFacilityManagerProvider;
    private final d module;

    private f0(d dVar, tk0.j<com.disney.wdpro.facilityui.manager.g> jVar) {
        this.module = dVar;
        this.calendarSchedulesFacilityManagerProvider = jVar;
    }

    public static f0 a(d dVar, tk0.j<com.disney.wdpro.facilityui.manager.g> jVar) {
        return new f0(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.manager.g gVar) {
        return (androidx.lifecycle.r1) tk0.i.e(dVar.C(gVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.manager.g) this.calendarSchedulesFacilityManagerProvider.get());
    }
}
