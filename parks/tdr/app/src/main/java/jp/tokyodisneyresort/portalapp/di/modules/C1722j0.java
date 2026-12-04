package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideBaseFastPassActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1722j0 implements p015f7.d<x8.d> {
    private final p042o7.b<U7.l> a;
    private final p042o7.b<h8.k> b;
    private final p042o7.b<T7.f> c;

    public C1722j0(p042o7.b<U7.l> bVar, p042o7.b<h8.k> bVar2, p042o7.b<T7.f> bVar3) {
        this.a = bVar;
        this.b = bVar2;
        this.c = bVar3;
    }

    public static C1722j0 a(p042o7.b<U7.l> bVar, p042o7.b<h8.k> bVar2, p042o7.b<T7.f> bVar3) {
        return new C1722j0(bVar, bVar2, bVar3);
    }

    public static x8.d c(U7.l lVar, h8.k kVar, T7.f fVar) {
        return (x8.d) p015f7.g.e(C1677e0.INSTANCE.e(lVar, kVar, fVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.d get() {
        return c(this.a.get(), this.b.get(), this.c.get());
    }
}
