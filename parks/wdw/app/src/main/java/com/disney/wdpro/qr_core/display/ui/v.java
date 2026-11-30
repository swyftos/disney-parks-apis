package com.disney.wdpro.qr_core.display.ui;

/* JADX INFO: loaded from: classes23.dex */
public final class v implements jm0.e<u> {
    private final jm0.j<com.disney.wdpro.qr_core.display.data.a> managerProvider;

    private v(jm0.j<com.disney.wdpro.qr_core.display.data.a> jVar) {
        this.managerProvider = jVar;
    }

    public static v a(jm0.j<com.disney.wdpro.qr_core.display.data.a> jVar) {
        return new v(jVar);
    }

    public static u c(com.disney.wdpro.qr_core.display.data.a aVar) {
        return new u(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((com.disney.wdpro.qr_core.display.data.a) this.managerProvider.get());
    }
}
