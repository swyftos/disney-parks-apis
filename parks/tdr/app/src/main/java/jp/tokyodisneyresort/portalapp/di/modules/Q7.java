package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: UseDateSelectScreenModule_ProvideUseDateSelectScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q7 implements p015f7.d<androidx.lifecycle.I> {
    private final N7 a;
    private final p042o7.b<w8.d> b;

    public Q7(N7 n9, p042o7.b<w8.d> bVar) {
        this.a = n9;
        this.b = bVar;
    }

    public static Q7 a(N7 n9, p042o7.b<w8.d> bVar) {
        return new Q7(n9, bVar);
    }

    public static androidx.lifecycle.I c(N7 n9, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(n9.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
