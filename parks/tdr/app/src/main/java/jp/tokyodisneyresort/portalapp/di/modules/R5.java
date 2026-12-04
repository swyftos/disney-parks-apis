package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PurchaseHistoryModule_ProvidePurchaseHistoryViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class R5 implements p015f7.d<androidx.lifecycle.I> {
    private final P5 a;
    private final p042o7.b<w8.d> b;

    public R5(P5 p9, p042o7.b<w8.d> bVar) {
        this.a = p9;
        this.b = bVar;
    }

    public static R5 a(P5 p9, p042o7.b<w8.d> bVar) {
        return new R5(p9, bVar);
    }

    public static androidx.lifecycle.I c(P5 p9, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(p9.b(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
