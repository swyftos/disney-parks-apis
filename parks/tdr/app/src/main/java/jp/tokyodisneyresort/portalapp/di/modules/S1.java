package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: FastPassDetailScreenModule_ProvideFastpassDetailScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class S1 implements p015f7.d<x8.i0> {
    private final Q1 a;
    private final p042o7.b<U7.l> b;
    private final p042o7.b<h8.k> c;
    private final p042o7.b<T7.f> d;
    private final p042o7.b<i8.h> e;

    public S1(Q1 q1, p042o7.b<U7.l> bVar, p042o7.b<h8.k> bVar2, p042o7.b<T7.f> bVar3, p042o7.b<i8.h> bVar4) {
        this.a = q1;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
        this.e = bVar4;
    }

    public static S1 a(Q1 q1, p042o7.b<U7.l> bVar, p042o7.b<h8.k> bVar2, p042o7.b<T7.f> bVar3, p042o7.b<i8.h> bVar4) {
        return new S1(q1, bVar, bVar2, bVar3, bVar4);
    }

    public static x8.i0 c(Q1 q1, U7.l lVar, h8.k kVar, T7.f fVar, i8.h hVar) {
        return (x8.i0) p015f7.g.e(q1.b(lVar, kVar, fVar, hVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.i0 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
