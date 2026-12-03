package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: NetworkModule_ProvideGsonFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E3 implements p015f7.d<p047q6.e> {

    /* JADX INFO: compiled from: NetworkModule_ProvideGsonFactory.java */
    private static final class a {
        private static final E3 a = new E3();
    }

    public static E3 a() {
        return a.a;
    }

    public static p047q6.e c() {
        return (p047q6.e) p015f7.g.e(NetworkModule.a.l());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p047q6.e get() {
        return c();
    }
}
