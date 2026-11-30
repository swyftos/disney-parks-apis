package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final d module;
    private final jm0.j<com.disney.wdpro.facilityui.adapters.parkhours.l> parkHoursHeaderDelegateAdapterProvider;

    public static com.disney.wdpro.commons.adapter.c b(d dVar, com.disney.wdpro.facilityui.adapters.parkhours.l lVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(dVar.w(lVar));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return b(this.module, (com.disney.wdpro.facilityui.adapters.parkhours.l) this.parkHoursHeaderDelegateAdapterProvider.get());
    }
}
