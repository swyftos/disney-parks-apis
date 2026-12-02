package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvideMainMapFragmentFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class N2 implements p015f7.d<jp.tokyodisneyresort.portalapp.ui.main.b> {
    private final C2 a;

    public N2(C2 c2) {
        this.a = c2;
    }

    public static N2 a(C2 c2) {
        return new N2(c2);
    }

    public static jp.tokyodisneyresort.portalapp.ui.main.b c(C2 c2) {
        return (jp.tokyodisneyresort.portalapp.ui.main.b) p015f7.g.e(c2.getMapFragment());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public jp.tokyodisneyresort.portalapp.ui.main.b get() {
        return c(this.a);
    }
}
