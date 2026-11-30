package com.disney.wdpro.fnb.commons.geolocation;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements jm0.e<up.a> {
    private final jm0.j<up.b> implProvider;
    private final l module;

    private m(l lVar, jm0.j<up.b> jVar) {
        this.module = lVar;
        this.implProvider = jVar;
    }

    public static m a(l lVar, jm0.j<up.b> jVar) {
        return new m(lVar, jVar);
    }

    public static up.a c(l lVar, up.b bVar) {
        return (up.a) jm0.i.e(lVar.a(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public up.a get() {
        return c(this.module, (up.b) this.implProvider.get());
    }
}
