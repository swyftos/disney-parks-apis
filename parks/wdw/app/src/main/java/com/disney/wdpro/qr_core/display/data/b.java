package com.disney.wdpro.qr_core.display.data;

import jm0.e;
import jm0.j;
import p50.d;
import p50.f;

/* JADX INFO: loaded from: classes23.dex */
public final class b implements e<a> {
    private final j<d> envProvider;
    private final j<com.disney.wdpro.qr_core.display.rest.b> qrClientProvider;
    private final j<f> swidProvider;

    private b(j<com.disney.wdpro.qr_core.display.rest.b> jVar, j<f> jVar2, j<d> jVar3) {
        this.qrClientProvider = jVar;
        this.swidProvider = jVar2;
        this.envProvider = jVar3;
    }

    public static b a(j<com.disney.wdpro.qr_core.display.rest.b> jVar, j<f> jVar2, j<d> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(com.disney.wdpro.qr_core.display.rest.b bVar, f fVar, d dVar) {
        return new a(bVar, fVar, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.qr_core.display.rest.b) this.qrClientProvider.get(), (f) this.swidProvider.get(), (d) this.envProvider.get());
    }
}
