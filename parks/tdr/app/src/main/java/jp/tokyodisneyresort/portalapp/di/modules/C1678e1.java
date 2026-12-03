package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestInfoModule_ProvideEntryRequestInfoScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1678e1 implements p015f7.d<androidx.lifecycle.I> {
    private final C1660c1 a;
    private final p042o7.b<w8.d> b;

    public C1678e1(C1660c1 c1660c1, p042o7.b<w8.d> bVar) {
        this.a = c1660c1;
        this.b = bVar;
    }

    public static C1678e1 a(C1660c1 c1660c1, p042o7.b<w8.d> bVar) {
        return new C1678e1(c1660c1, bVar);
    }

    public static androidx.lifecycle.I c(C1660c1 c1660c1, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1660c1.b(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
