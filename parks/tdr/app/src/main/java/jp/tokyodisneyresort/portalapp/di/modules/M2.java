package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvideMainMapActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class M2 implements p015f7.d<x8.F1> {
    private final C2 a;
    private final p042o7.b<T7.f> b;
    private final p042o7.b<a8.c> c;
    private final p042o7.b<g8.f> d;

    public M2(C2 c2, p042o7.b<T7.f> bVar, p042o7.b<a8.c> bVar2, p042o7.b<g8.f> bVar3) {
        this.a = c2;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
    }

    public static M2 a(C2 c2, p042o7.b<T7.f> bVar, p042o7.b<a8.c> bVar2, p042o7.b<g8.f> bVar3) {
        return new M2(c2, bVar, bVar2, bVar3);
    }

    public static x8.F1 c(C2 c2, T7.f fVar, a8.c cVar, g8.f fVar2) {
        return (x8.F1) p015f7.g.e(c2.j(fVar, cVar, fVar2));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.F1 get() {
        return c(this.a, this.b.get(), this.c.get(), this.d.get());
    }
}
