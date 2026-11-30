package com.disney.wdpro.httpclient;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class o implements tk0.e<l> {
    private final tk0.j<p> p0Provider;
    private final tk0.j<l.b> p1Provider;
    private final tk0.j<h> p2Provider;
    private final tk0.j<my.a> p3Provider;

    private o(tk0.j<p> jVar, tk0.j<l.b> jVar2, tk0.j<h> jVar3, tk0.j<my.a> jVar4) {
        this.p0Provider = jVar;
        this.p1Provider = jVar2;
        this.p2Provider = jVar3;
        this.p3Provider = jVar4;
    }

    public static o a(tk0.j<p> jVar, tk0.j<l.b> jVar2, tk0.j<h> jVar3, tk0.j<my.a> jVar4) {
        return new o(jVar, jVar2, jVar3, jVar4);
    }

    public static l c(p pVar, l.b bVar, h hVar, my.a aVar) {
        return new l(pVar, bVar, hVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c((p) this.p0Provider.get(), (l.b) this.p1Provider.get(), (h) this.p2Provider.get(), (my.a) this.p3Provider.get());
    }
}
