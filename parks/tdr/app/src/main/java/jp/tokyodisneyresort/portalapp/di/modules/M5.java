package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PriorityPassScreenModule_ProvidePriorityPassScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class M5 implements p015f7.d<androidx.lifecycle.I> {
    private final C5 a;
    private final p042o7.b<w8.d> b;

    public M5(C5 c9, p042o7.b<w8.d> bVar) {
        this.a = c9;
        this.b = bVar;
    }

    public static M5 a(C5 c9, p042o7.b<w8.d> bVar) {
        return new M5(c9, bVar);
    }

    public static androidx.lifecycle.I c(C5 c9, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c9.e(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
