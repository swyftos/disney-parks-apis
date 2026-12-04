package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.s5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessScreenModule_ProvideCoroutineDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1807s5 implements p015f7.d<w8.d> {
    private final C1673d5 a;

    public C1807s5(C1673d5 c1673d5) {
        this.a = c1673d5;
    }

    public static C1807s5 a(C1673d5 c1673d5) {
        return new C1807s5(c1673d5);
    }

    public static w8.d c(C1673d5 c1673d5) {
        return (w8.d) p015f7.g.e(c1673d5.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.d get() {
        return c(this.a);
    }
}
