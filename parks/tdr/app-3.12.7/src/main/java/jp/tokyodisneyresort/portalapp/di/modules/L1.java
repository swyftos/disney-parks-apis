package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5480a0;

/* JADX INFO: compiled from: FacilityDetailScreenModule_ProvideFacilityDetailScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class L1 implements p022b7.d<C5480a0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D1 f37901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Q7.f> f37902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<G7.d> f37903c;

    public L1(D1 d10, p139k7.b<Q7.f> bVar, p139k7.b<G7.d> bVar2) {
        this.f37901a = d10;
        this.f37902b = bVar;
        this.f37903c = bVar2;
    }

    public static L1 a(D1 d10, p139k7.b<Q7.f> bVar, p139k7.b<G7.d> bVar2) {
        return new L1(d10, bVar, bVar2);
    }

    public static C5480a0 c(D1 d10, Q7.f fVar, G7.d dVar) {
        return (C5480a0) p022b7.g.e(d10.a(fVar, dVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5480a0 get() {
        return c(this.f37901a, this.f37902b.get(), this.f37903c.get());
    }
}
