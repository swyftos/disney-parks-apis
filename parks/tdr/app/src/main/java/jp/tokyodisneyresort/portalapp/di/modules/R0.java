package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: DebugSettingsScreenModule_ProvideDebugSettingsScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class R0 implements p015f7.d<androidx.lifecycle.I> {
    private final O0 a;
    private final p042o7.b<w8.d> b;

    public R0(O0 o0, p042o7.b<w8.d> bVar) {
        this.a = o0;
        this.b = bVar;
    }

    public static R0 a(O0 o0, p042o7.b<w8.d> bVar) {
        return new R0(o0, bVar);
    }

    public static androidx.lifecycle.I c(O0 o0, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(o0.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
