package com.disney.wdpro.park.contentsquare;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class m implements tk0.e<l> {
    private final tk0.j<km.b> screenReporterProvider;

    private m(tk0.j<km.b> jVar) {
        this.screenReporterProvider = jVar;
    }

    public static m a(tk0.j<km.b> jVar) {
        return new m(jVar);
    }

    public static l c(km.b bVar) {
        return new l(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((km.b) this.screenReporterProvider.get());
    }
}
