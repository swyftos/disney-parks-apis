package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: ExperienceShareModule_ProvideExperienceShareScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A1 implements p015f7.d<androidx.lifecycle.I> {
    private final C1821u1 a;
    private final p042o7.b<w8.d> b;

    public A1(C1821u1 c1821u1, p042o7.b<w8.d> bVar) {
        this.a = c1821u1;
        this.b = bVar;
    }

    public static A1 a(C1821u1 c1821u1, p042o7.b<w8.d> bVar) {
        return new A1(c1821u1, bVar);
    }

    public static androidx.lifecycle.I c(C1821u1 c1821u1, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1821u1.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
