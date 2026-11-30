package com.disney.wdpro.facilityui.util;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements jm0.e<p> {
    private final jm0.j<lp.a> availabilitySourceProvider;

    private q(jm0.j<lp.a> jVar) {
        this.availabilitySourceProvider = jVar;
    }

    public static q a(jm0.j<lp.a> jVar) {
        return new q(jVar);
    }

    public static p c(lp.a aVar) {
        return new p(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((lp.a) this.availabilitySourceProvider.get());
    }
}
