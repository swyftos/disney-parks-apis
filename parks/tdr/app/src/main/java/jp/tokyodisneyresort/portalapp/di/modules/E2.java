package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvideBuyTabContentActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E2 implements p015f7.d<x8.p> {
    private final C2 a;
    private final p042o7.b<T7.f> b;
    private final p042o7.b<m8.a> c;
    private final p042o7.b<s8.a> d;

    public E2(C2 c2, p042o7.b<T7.f> bVar, p042o7.b<m8.a> bVar2, p042o7.b<s8.a> bVar3) {
        this.a = c2;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
    }

    public static E2 a(C2 c2, p042o7.b<T7.f> bVar, p042o7.b<m8.a> bVar2, p042o7.b<s8.a> bVar3) {
        return new E2(c2, bVar, bVar2, bVar3);
    }

    public static x8.p c(C2 c2, T7.f fVar, m8.a aVar, s8.a aVar2) {
        return (x8.p) p015f7.g.e(c2.b(fVar, aVar, aVar2));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.p get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get());
    }
}
