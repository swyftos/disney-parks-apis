package com.disney.wdpro.qr_core.scan;

import jm0.e;
import jm0.j;
import p50.d;
import p50.f;

/* JADX INFO: loaded from: classes23.dex */
public final class b implements e<a> {
    private final j<d> envProvider;
    private final j<u50.a> qrClientProvider;
    private final j<f> swidProvider;

    private b(j<u50.a> jVar, j<f> jVar2, j<d> jVar3) {
        this.qrClientProvider = jVar;
        this.swidProvider = jVar2;
        this.envProvider = jVar3;
    }

    public static b a(j<u50.a> jVar, j<f> jVar2, j<d> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(u50.a aVar, f fVar, d dVar) {
        return new a(aVar, fVar, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((u50.a) this.qrClientProvider.get(), (f) this.swidProvider.get(), (d) this.envProvider.get());
    }
}
