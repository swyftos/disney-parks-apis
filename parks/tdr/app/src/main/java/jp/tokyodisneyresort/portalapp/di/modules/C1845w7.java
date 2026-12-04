package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TicketDetailScreenModule_ProvideTicketDetailScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1845w7 implements p015f7.d<androidx.lifecycle.I> {
    private final C1818t7 a;
    private final p042o7.b<w8.d> b;

    public C1845w7(C1818t7 c1818t7, p042o7.b<w8.d> bVar) {
        this.a = c1818t7;
        this.b = bVar;
    }

    public static C1845w7 a(C1818t7 c1818t7, p042o7.b<w8.d> bVar) {
        return new C1845w7(c1818t7, bVar);
    }

    public static androidx.lifecycle.I c(C1818t7 c1818t7, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1818t7.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
