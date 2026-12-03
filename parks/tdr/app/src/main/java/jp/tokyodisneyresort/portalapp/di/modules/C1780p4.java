package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.p4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OnlineCheckInScreenModule_ProvideOnlineCheckInScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1780p4 implements p015f7.d<androidx.lifecycle.I> {
    private final C1672d4 a;
    private final p042o7.b<w8.d> b;

    public C1780p4(C1672d4 c1672d4, p042o7.b<w8.d> bVar) {
        this.a = c1672d4;
        this.b = bVar;
    }

    public static C1780p4 a(C1672d4 c1672d4, p042o7.b<w8.d> bVar) {
        return new C1780p4(c1672d4, bVar);
    }

    public static androidx.lifecycle.I c(C1672d4 c1672d4, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1672d4.b(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
