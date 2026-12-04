package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: FastPassInfoScreenModule_ProvideFastPassInfoScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class W1 implements p015f7.d<x8.t0> {
    private final U1 a;
    private final p042o7.b<U7.l> b;
    private final p042o7.b<h8.k> c;
    private final p042o7.b<T7.f> d;
    private final p042o7.b<W7.b> e;

    public W1(U1 u1, p042o7.b<U7.l> bVar, p042o7.b<h8.k> bVar2, p042o7.b<T7.f> bVar3, p042o7.b<W7.b> bVar4) {
        this.a = u1;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
        this.e = bVar4;
    }

    public static W1 a(U1 u1, p042o7.b<U7.l> bVar, p042o7.b<h8.k> bVar2, p042o7.b<T7.f> bVar3, p042o7.b<W7.b> bVar4) {
        return new W1(u1, bVar, bVar2, bVar3, bVar4);
    }

    public static x8.t0 c(U1 u1, U7.l lVar, h8.k kVar, T7.f fVar, W7.b bVar) {
        return (x8.t0) p015f7.g.e(u1.b(lVar, kVar, fVar, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.t0 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
