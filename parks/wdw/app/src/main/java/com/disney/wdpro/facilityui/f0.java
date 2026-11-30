package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements jm0.e<androidx.lifecycle.r1> {
    private final jm0.j<com.disney.wdpro.facilityui.manager.i> calendarSchedulesFacilityManagerProvider;
    private final d module;

    private f0(d dVar, jm0.j<com.disney.wdpro.facilityui.manager.i> jVar) {
        this.module = dVar;
        this.calendarSchedulesFacilityManagerProvider = jVar;
    }

    public static f0 a(d dVar, jm0.j<com.disney.wdpro.facilityui.manager.i> jVar) {
        return new f0(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, com.disney.wdpro.facilityui.manager.i iVar) {
        return (androidx.lifecycle.r1) jm0.i.e(dVar.C(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (com.disney.wdpro.facilityui.manager.i) this.calendarSchedulesFacilityManagerProvider.get());
    }
}
