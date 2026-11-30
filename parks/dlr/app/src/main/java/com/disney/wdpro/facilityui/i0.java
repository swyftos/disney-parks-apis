package com.disney.wdpro.facilityui;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class i0 implements tk0.e<com.disney.wdpro.commons.adapter.c> {
    private final tk0.j<com.disney.wdpro.facilityui.adapters.parkhours.b> disclaimerDelegateAdapterProvider;
    private final d module;

    public static com.disney.wdpro.commons.adapter.c b(d dVar, com.disney.wdpro.facilityui.adapters.parkhours.b bVar) {
        return (com.disney.wdpro.commons.adapter.c) tk0.i.e(dVar.F(bVar));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.adapter.c get() {
        return b(this.module, (com.disney.wdpro.facilityui.adapters.parkhours.b) this.disclaimerDelegateAdapterProvider.get());
    }
}
