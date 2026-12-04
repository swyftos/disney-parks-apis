package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PushLoadingScreenModule_ProvidePushLoadingScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class V5 implements p015f7.d<androidx.lifecycle.I> {
    private final S5 a;
    private final p042o7.b<w8.d> b;

    public V5(S5 s9, p042o7.b<w8.d> bVar) {
        this.a = s9;
        this.b = bVar;
    }

    public static V5 a(S5 s9, p042o7.b<w8.d> bVar) {
        return new V5(s9, bVar);
    }

    public static androidx.lifecycle.I c(S5 s9, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(s9.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
