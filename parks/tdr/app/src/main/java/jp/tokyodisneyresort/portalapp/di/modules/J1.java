package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: FacilityDetailScreenModule_ProvideFacilityDetailScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J1 implements p015f7.d<x8.W> {
    private final B1 a;
    private final p042o7.b<T7.f> b;
    private final p042o7.b<J7.c> c;

    public J1(B1 b1, p042o7.b<T7.f> bVar, p042o7.b<J7.c> bVar2) {
        this.a = b1;
        this.b = bVar;
        this.c = bVar2;
    }

    public static J1 a(B1 b1, p042o7.b<T7.f> bVar, p042o7.b<J7.c> bVar2) {
        return new J1(b1, bVar, bVar2);
    }

    public static x8.W c(B1 b1, T7.f fVar, J7.c cVar) {
        return (x8.W) p015f7.g.e(b1.a(fVar, cVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.W get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
