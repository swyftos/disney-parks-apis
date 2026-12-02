package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideCoroutineDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1767o0 implements p015f7.d<w8.d> {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.o0$a */
    /* JADX INFO: compiled from: ApplicationModule_Companion_ProvideCoroutineDispatcherFactory.java */
    private static final class a {
        private static final C1767o0 a = new C1767o0();
    }

    public static C1767o0 a() {
        return a.a;
    }

    public static w8.d c() {
        return (w8.d) p015f7.g.e(C1677e0.INSTANCE.j());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.d get() {
        return c();
    }
}
