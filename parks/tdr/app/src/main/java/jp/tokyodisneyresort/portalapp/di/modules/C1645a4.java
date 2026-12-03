package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.a4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationSettingsScreenModule_ProvideNotificationSettingsScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1645a4 implements p015f7.d<x8.W2> {
    private final Z3 a;
    private final p042o7.b<j8.c> b;

    public C1645a4(Z3 z3, p042o7.b<j8.c> bVar) {
        this.a = z3;
        this.b = bVar;
    }

    public static C1645a4 a(Z3 z3, p042o7.b<j8.c> bVar) {
        return new C1645a4(z3, bVar);
    }

    public static x8.W2 c(Z3 z3, j8.c cVar) {
        return (x8.W2) p015f7.g.e(z3.a(cVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.W2 get() {
        return c(this.a, this.b.get());
    }
}
