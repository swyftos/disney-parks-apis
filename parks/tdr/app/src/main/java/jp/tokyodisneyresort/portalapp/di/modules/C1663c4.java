package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationSettingsScreenModule_ProvideNotificationSettingsScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1663c4 implements p015f7.d<androidx.lifecycle.I> {
    private final Z3 a;
    private final p042o7.b<w8.d> b;

    public C1663c4(Z3 z3, p042o7.b<w8.d> bVar) {
        this.a = z3;
        this.b = bVar;
    }

    public static C1663c4 a(Z3 z3, p042o7.b<w8.d> bVar) {
        return new C1663c4(z3, bVar);
    }

    public static androidx.lifecycle.I c(Z3 z3, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(z3.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
