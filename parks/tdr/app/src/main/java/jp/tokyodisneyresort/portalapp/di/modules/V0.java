package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: DetailMapScreenModule_ProvideDetailMapScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class V0 implements p015f7.d<androidx.lifecycle.I> {
    private final S0 a;
    private final p042o7.b<w8.d> b;

    public V0(S0 s0, p042o7.b<w8.d> bVar) {
        this.a = s0;
        this.b = bVar;
    }

    public static V0 a(S0 s0, p042o7.b<w8.d> bVar) {
        return new V0(s0, bVar);
    }

    public static androidx.lifecycle.I c(S0 s0, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(s0.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
