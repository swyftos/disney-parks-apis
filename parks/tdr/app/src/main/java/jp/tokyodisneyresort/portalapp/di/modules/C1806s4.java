package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OtherTabContentModule_ProvidePlayTabContentActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1806s4 implements p015f7.d<x8.d3> {
    private final C1789q4 a;
    private final p042o7.b<T7.f> b;

    public C1806s4(C1789q4 c1789q4, p042o7.b<T7.f> bVar) {
        this.a = c1789q4;
        this.b = bVar;
    }

    public static C1806s4 a(C1789q4 c1789q4, p042o7.b<T7.f> bVar) {
        return new C1806s4(c1789q4, bVar);
    }

    public static x8.d3 c(C1789q4 c1789q4, T7.f fVar) {
        return (x8.d3) p015f7.g.e(c1789q4.b(fVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.d3 get() {
        return c(this.a, this.b.get());
    }
}
