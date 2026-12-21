package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: NetworkModule_ProvideGsonFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class G3 implements p022b7.d<p165m6.e> {

    /* JADX INFO: compiled from: NetworkModule_ProvideGsonFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final G3 f37848a = new G3();
    }

    public static G3 a() {
        return a.f37848a;
    }

    public static p165m6.e c() {
        return (p165m6.e) p022b7.g.e(NetworkModule.f37943a.l());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p165m6.e get() {
        return c();
    }
}
