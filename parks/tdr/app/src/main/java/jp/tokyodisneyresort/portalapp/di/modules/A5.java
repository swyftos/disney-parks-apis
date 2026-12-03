package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PremierAccessTimeSelectScreenModule_ProvideContentTimeSelectStoreFactoryFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A5 implements p015f7.d<E8.b> {
    private final C1870z5 a;
    private final p042o7.b<w8.d> b;

    public A5(C1870z5 c1870z5, p042o7.b<w8.d> bVar) {
        this.a = c1870z5;
        this.b = bVar;
    }

    public static A5 a(C1870z5 c1870z5, p042o7.b<w8.d> bVar) {
        return new A5(c1870z5, bVar);
    }

    public static E8.b c(C1870z5 c1870z5, w8.d dVar) {
        return (E8.b) p015f7.g.e(c1870z5.a(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public E8.b get() {
        return c(this.a, this.b.get());
    }
}
