package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: LoginModule_ProvideLoginScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class B2 implements p015f7.d<androidx.lifecycle.I> {
    private final C1858y2 a;
    private final p042o7.b<w8.d> b;

    public B2(C1858y2 c1858y2, p042o7.b<w8.d> bVar) {
        this.a = c1858y2;
        this.b = bVar;
    }

    public static B2 a(C1858y2 c1858y2, p042o7.b<w8.d> bVar) {
        return new B2(c1858y2, bVar);
    }

    public static androidx.lifecycle.I c(C1858y2 c1858y2, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1858y2.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
