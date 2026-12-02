package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassNonStandardDetailModule_ProvideFastPassNonStandardDetailScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1643a2 implements p015f7.d<x8.x0> {
    private final Y1 a;
    private final p042o7.b<U7.l> b;
    private final p042o7.b<p8.q> c;
    private final p042o7.b<T7.f> d;

    public C1643a2(Y1 y1, p042o7.b<U7.l> bVar, p042o7.b<p8.q> bVar2, p042o7.b<T7.f> bVar3) {
        this.a = y1;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
    }

    public static C1643a2 a(Y1 y1, p042o7.b<U7.l> bVar, p042o7.b<p8.q> bVar2, p042o7.b<T7.f> bVar3) {
        return new C1643a2(y1, bVar, bVar2, bVar3);
    }

    public static x8.x0 c(Y1 y1, U7.l lVar, p8.q qVar, T7.f fVar) {
        return (x8.x0) p015f7.g.e(y1.b(lVar, qVar, fVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.x0 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get());
    }
}
