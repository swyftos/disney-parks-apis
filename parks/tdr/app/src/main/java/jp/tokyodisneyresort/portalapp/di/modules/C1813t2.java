package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JoinGroupIdModule_ProvideJoinGroupIdViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1813t2 implements p015f7.d<androidx.lifecycle.I> {
    private final C1787q2 a;
    private final p042o7.b<w8.d> b;

    public C1813t2(C1787q2 c1787q2, p042o7.b<w8.d> bVar) {
        this.a = c1787q2;
        this.b = bVar;
    }

    public static C1813t2 a(C1787q2 c1787q2, p042o7.b<w8.d> bVar) {
        return new C1813t2(c1787q2, bVar);
    }

    public static androidx.lifecycle.I c(C1787q2 c1787q2, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1787q2.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
