package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideParallelTaskRunnerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A0 implements p022b7.d<W7.d> {

    /* JADX INFO: compiled from: ApplicationModule_Companion_ProvideParallelTaskRunnerFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final A0 f37749a = new A0();
    }

    public static A0 a() {
        return a.f37749a;
    }

    public static W7.d c() {
        return (W7.d) p022b7.g.e(C3701e0.INSTANCE.v());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public W7.d get() {
        return c();
    }
}
