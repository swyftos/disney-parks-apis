package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class x implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final d module;
    private final tk0.j<com.disney.wdpro.facilityui.adapters.parkhours.e> parkHoursDelegateAdapterProvider;

    public static com.disney.wdpro.commons.adapter.c b(d dVar, com.disney.wdpro.facilityui.adapters.parkhours.e eVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(dVar.u(eVar));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return b(this.module, (com.disney.wdpro.facilityui.adapters.parkhours.e) this.parkHoursDelegateAdapterProvider.get());
    }
}
