package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideBaseScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1749m0 implements p015f7.d<androidx.lifecycle.I> {
    private final p042o7.b<w8.d> a;

    public C1749m0(p042o7.b<w8.d> bVar) {
        this.a = bVar;
    }

    public static C1749m0 a(p042o7.b<w8.d> bVar) {
        return new C1749m0(bVar);
    }

    public static androidx.lifecycle.I c(w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(C1677e0.INSTANCE.h(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a.get());
    }
}
