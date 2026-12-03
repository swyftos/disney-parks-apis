package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideLocationActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1811t0 implements p015f7.d<x8.s1> {
    private final p042o7.b<g8.f> a;
    private final p042o7.b<Y7.b> b;

    public C1811t0(p042o7.b<g8.f> bVar, p042o7.b<Y7.b> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public static C1811t0 a(p042o7.b<g8.f> bVar, p042o7.b<Y7.b> bVar2) {
        return new C1811t0(bVar, bVar2);
    }

    public static x8.s1 c(g8.f fVar, Y7.b bVar) {
        return (x8.s1) p015f7.g.e(C1677e0.INSTANCE.o(fVar, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.s1 get() {
        return c(this.a.get(), this.b.get());
    }
}
