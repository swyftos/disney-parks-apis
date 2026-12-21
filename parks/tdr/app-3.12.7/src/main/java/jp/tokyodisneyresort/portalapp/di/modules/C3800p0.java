package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideCoroutineDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3800p0 implements p022b7.d<p283v8.d> {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.p0$a */
    /* JADX INFO: compiled from: ApplicationModule_Companion_ProvideCoroutineDispatcherFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C3800p0 f38235a = new C3800p0();
    }

    public static C3800p0 a() {
        return a.f38235a;
    }

    public static p283v8.d c() {
        return (p283v8.d) p022b7.g.e(C3701e0.INSTANCE.k());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.d get() {
        return c();
    }
}
