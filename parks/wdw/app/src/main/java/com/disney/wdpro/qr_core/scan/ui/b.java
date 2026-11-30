package com.disney.wdpro.qr_core.scan.ui;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class b implements e<a> {
    private final j<com.disney.wdpro.qr_core.scan.a> qrScanManagerProvider;

    private b(j<com.disney.wdpro.qr_core.scan.a> jVar) {
        this.qrScanManagerProvider = jVar;
    }

    public static b a(j<com.disney.wdpro.qr_core.scan.a> jVar) {
        return new b(jVar);
    }

    public static a c(com.disney.wdpro.qr_core.scan.a aVar) {
        return new a(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.qr_core.scan.a) this.qrScanManagerProvider.get());
    }
}
