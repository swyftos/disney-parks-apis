package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ParkInfoScreenModule_ProvideParkInfoScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1833v4 implements p015f7.d<x8.e3> {
    private final C1824u4 a;
    private final p042o7.b<p8.q> b;
    private final p042o7.b<n8.e> c;
    private final p042o7.b<g8.f> d;
    private final p042o7.b<T7.f> e;
    private final p042o7.b<J7.c> f;

    public C1833v4(C1824u4 c1824u4, p042o7.b<p8.q> bVar, p042o7.b<n8.e> bVar2, p042o7.b<g8.f> bVar3, p042o7.b<T7.f> bVar4, p042o7.b<J7.c> bVar5) {
        this.a = c1824u4;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
        this.e = bVar4;
        this.f = bVar5;
    }

    public static C1833v4 a(C1824u4 c1824u4, p042o7.b<p8.q> bVar, p042o7.b<n8.e> bVar2, p042o7.b<g8.f> bVar3, p042o7.b<T7.f> bVar4, p042o7.b<J7.c> bVar5) {
        return new C1833v4(c1824u4, bVar, bVar2, bVar3, bVar4, bVar5);
    }

    public static x8.e3 c(C1824u4 c1824u4, p8.q qVar, n8.e eVar, g8.f fVar, T7.f fVar2, J7.c cVar) {
        return (x8.e3) p015f7.g.e(c1824u4.a(qVar, eVar, fVar, fVar2, cVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.e3 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get());
    }
}
