package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final d module;
    private final jm0.j<com.disney.wdpro.facilityui.adapters.parkhours.i> parkHoursHeaderClosedDelegateAdapterProvider;

    public static com.disney.wdpro.commons.adapter.c b(d dVar, com.disney.wdpro.facilityui.adapters.parkhours.i iVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(dVar.s(iVar));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return b(this.module, (com.disney.wdpro.facilityui.adapters.parkhours.i) this.parkHoursHeaderClosedDelegateAdapterProvider.get());
    }
}
