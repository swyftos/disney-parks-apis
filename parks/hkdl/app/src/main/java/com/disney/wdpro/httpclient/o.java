package com.disney.wdpro.httpclient;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o implements dl0.e<l> {
    private final dl0.j<p> p0Provider;
    private final dl0.j<l.b> p1Provider;
    private final dl0.j<h> p2Provider;
    private final dl0.j<kw.a> p3Provider;

    private o(dl0.j<p> jVar, dl0.j<l.b> jVar2, dl0.j<h> jVar3, dl0.j<kw.a> jVar4) {
        this.p0Provider = jVar;
        this.p1Provider = jVar2;
        this.p2Provider = jVar3;
        this.p3Provider = jVar4;
    }

    public static o a(dl0.j<p> jVar, dl0.j<l.b> jVar2, dl0.j<h> jVar3, dl0.j<kw.a> jVar4) {
        return new o(jVar, jVar2, jVar3, jVar4);
    }

    public static l c(p pVar, l.b bVar, h hVar, kw.a aVar) {
        return new l(pVar, bVar, hVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((p) this.p0Provider.get(), (l.b) this.p1Provider.get(), (h) this.p2Provider.get(), (kw.a) this.p3Provider.get());
    }
}
