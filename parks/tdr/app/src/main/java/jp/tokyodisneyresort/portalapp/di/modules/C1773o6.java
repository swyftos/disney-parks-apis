package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.o6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RefactoredFastPassScreenModule_ProvideFastPassScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1773o6 implements p015f7.d<androidx.lifecycle.I> {
    private final C1647a6 a;
    private final p042o7.b<w8.d> b;

    public C1773o6(C1647a6 c1647a6, p042o7.b<w8.d> bVar) {
        this.a = c1647a6;
        this.b = bVar;
    }

    public static C1773o6 a(C1647a6 c1647a6, p042o7.b<w8.d> bVar) {
        return new C1773o6(c1647a6, bVar);
    }

    public static androidx.lifecycle.I c(C1647a6 c1647a6, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1647a6.g(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
