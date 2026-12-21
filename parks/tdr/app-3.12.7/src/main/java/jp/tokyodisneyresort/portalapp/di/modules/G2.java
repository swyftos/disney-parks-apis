package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5569p;

/* JADX INFO: compiled from: MainMapModule_ProvideBuyTabContentActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class G2 implements p022b7.d<C5569p> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E2 f37844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Q7.f> f37845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<p154l8.a> f37846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<p244s8.a> f37847d;

    public G2(E2 e10, p139k7.b<Q7.f> bVar, p139k7.b<p154l8.a> bVar2, p139k7.b<p244s8.a> bVar3) {
        this.f37844a = e10;
        this.f37845b = bVar;
        this.f37846c = bVar2;
        this.f37847d = bVar3;
    }

    public static G2 a(E2 e10, p139k7.b<Q7.f> bVar, p139k7.b<p154l8.a> bVar2, p139k7.b<p244s8.a> bVar3) {
        return new G2(e10, bVar, bVar2, bVar3);
    }

    public static C5569p c(E2 e10, Q7.f fVar, p154l8.a aVar, p244s8.a aVar2) {
        return (C5569p) p022b7.g.e(e10.b(fVar, aVar, aVar2));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5569p get() {
        return c(this.f37844a, this.f37845b.get(), this.f37846c.get(), this.f37847d.get());
    }
}
