package com.disney.wdpro.android.mdx.application.di;

/* JADX INFO: loaded from: classes32.dex */
public final class vd implements jm0.e<t90.c> {
    private final jm0.j<com.disney.wdpro.wayfindingui.maps.provider.google.c> mapProvider;
    private final td module;

    public static t90.c b(td tdVar, com.disney.wdpro.wayfindingui.maps.provider.google.c cVar) {
        return (t90.c) jm0.i.e(tdVar.b(cVar));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public t90.c get() {
        return b(this.module, (com.disney.wdpro.wayfindingui.maps.provider.google.c) this.mapProvider.get());
    }
}
