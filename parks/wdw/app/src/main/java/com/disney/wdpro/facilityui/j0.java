package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements jm0.e<com.disney.wdpro.commons.adapter.c> {
    private final d module;
    private final jm0.j<com.disney.wdpro.facilityui.adapters.parkhours.p> todayEventRefurbDelegateAdapterProvider;

    public static com.disney.wdpro.commons.adapter.c b(d dVar, com.disney.wdpro.facilityui.adapters.parkhours.p pVar) {
        return (com.disney.wdpro.commons.adapter.c) jm0.i.e(dVar.G(pVar));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return b(this.module, (com.disney.wdpro.facilityui.adapters.parkhours.p) this.todayEventRefurbDelegateAdapterProvider.get());
    }
}
