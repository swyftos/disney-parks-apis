package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MainMapStoreWrapper;

/* JADX INFO: compiled from: MainMapModule_ProvideMainMapScreenStoreWrapperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class O2 implements p015f7.d<MainMapStoreWrapper> {
    private final C2 a;

    public O2(C2 c2) {
        this.a = c2;
    }

    public static O2 a(C2 c2) {
        return new O2(c2);
    }

    public static MainMapStoreWrapper c(C2 c2) {
        return (MainMapStoreWrapper) p015f7.g.e(c2.l());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MainMapStoreWrapper get() {
        return c(this.a);
    }
}
