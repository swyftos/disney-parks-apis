package com.disney.wdpro.httpclient;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements dl0.e<a> {
    private final dl0.j<qm.n> crashHelperProvider;

    private b(dl0.j<qm.n> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static b a(dl0.j<qm.n> jVar) {
        return new b(jVar);
    }

    public static a c(qm.n nVar) {
        return new a(nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((qm.n) this.crashHelperProvider.get());
    }
}
