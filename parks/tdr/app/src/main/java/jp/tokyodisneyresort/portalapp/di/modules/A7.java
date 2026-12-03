package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: TicketQRScanScreenModule_ProvideTicketQRScanScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A7 implements p015f7.d<androidx.lifecycle.I> {
    private final C1854x7 a;
    private final p042o7.b<w8.d> b;

    public A7(C1854x7 c1854x7, p042o7.b<w8.d> bVar) {
        this.a = c1854x7;
        this.b = bVar;
    }

    public static A7 a(C1854x7 c1854x7, p042o7.b<w8.d> bVar) {
        return new A7(c1854x7, bVar);
    }

    public static androidx.lifecycle.I c(C1854x7 c1854x7, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1854x7.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
