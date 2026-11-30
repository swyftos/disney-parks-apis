package com.disney.wdpro.facilityui.util;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class q implements tk0.e<p> {
    private final tk0.j<vo.a> availabilitySourceProvider;

    private q(tk0.j<vo.a> jVar) {
        this.availabilitySourceProvider = jVar;
    }

    public static q a(tk0.j<vo.a> jVar) {
        return new q(jVar);
    }

    public static p c(vo.a aVar) {
        return new p(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((vo.a) this.availabilitySourceProvider.get());
    }
}
