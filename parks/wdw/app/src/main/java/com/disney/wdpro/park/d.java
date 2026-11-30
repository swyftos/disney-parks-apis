package com.disney.wdpro.park;

/* JADX INFO: loaded from: classes22.dex */
public final class d implements jm0.e<com.disney.wdpro.commons.deeplink.c0> {
    private final c module;
    private final jm0.j<n> providerProvider;

    private d(c cVar, jm0.j<n> jVar) {
        this.module = cVar;
        this.providerProvider = jVar;
    }

    public static d a(c cVar, jm0.j<n> jVar) {
        return new d(cVar, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.c0 c(c cVar, n nVar) {
        return (com.disney.wdpro.commons.deeplink.c0) jm0.i.e(cVar.a(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.c0 get() {
        return c(this.module, (n) this.providerProvider.get());
    }
}
