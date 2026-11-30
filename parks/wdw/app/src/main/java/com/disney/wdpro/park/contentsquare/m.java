package com.disney.wdpro.park.contentsquare;

/* JADX INFO: loaded from: classes22.dex */
public final class m implements jm0.e<l> {
    private final jm0.j<dn.b> screenReporterProvider;

    private m(jm0.j<dn.b> jVar) {
        this.screenReporterProvider = jVar;
    }

    public static m a(jm0.j<dn.b> jVar) {
        return new m(jVar);
    }

    public static l c(dn.b bVar) {
        return new l(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((dn.b) this.screenReporterProvider.get());
    }
}
