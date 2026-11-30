package com.disney.wdpro.fnb.commons.geolocation;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class m implements tk0.e<ep.a> {
    private final tk0.j<ep.b> implProvider;
    private final l module;

    private m(l lVar, tk0.j<ep.b> jVar) {
        this.module = lVar;
        this.implProvider = jVar;
    }

    public static m a(l lVar, tk0.j<ep.b> jVar) {
        return new m(lVar, jVar);
    }

    public static ep.a c(l lVar, ep.b bVar) {
        return (ep.a) tk0.i.e(lVar.a(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ep.a get() {
        return c(this.module, (ep.b) this.implProvider.get());
    }
}
