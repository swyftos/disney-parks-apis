package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: UserSettingsScreenModule_ProvideUserSettingsScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class U7 implements p015f7.d<androidx.lifecycle.I> {
    private final R7 a;
    private final p042o7.b<w8.d> b;

    public U7(R7 r9, p042o7.b<w8.d> bVar) {
        this.a = r9;
        this.b = bVar;
    }

    public static U7 a(R7 r9, p042o7.b<w8.d> bVar) {
        return new U7(r9, bVar);
    }

    public static androidx.lifecycle.I c(R7 r9, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(r9.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
