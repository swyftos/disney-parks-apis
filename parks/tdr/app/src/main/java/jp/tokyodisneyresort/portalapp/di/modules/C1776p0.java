package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideFilterActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1776p0 implements p015f7.d<x8.D0> {
    private final p042o7.b<T7.f> a;

    public C1776p0(p042o7.b<T7.f> bVar) {
        this.a = bVar;
    }

    public static C1776p0 a(p042o7.b<T7.f> bVar) {
        return new C1776p0(bVar);
    }

    public static x8.D0 c(T7.f fVar) {
        return (x8.D0) p015f7.g.e(C1677e0.INSTANCE.k(fVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.D0 get() {
        return c(this.a.get());
    }
}
