package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.DetailScreenStoreWrapper;

/* JADX INFO: compiled from: DetailScreenModule_ProvideBaseDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Z0 implements p015f7.d<DetailScreenStoreWrapper> {
    private final W0 a;

    public Z0(W0 w0) {
        this.a = w0;
    }

    public static Z0 a(W0 w0) {
        return new Z0(w0);
    }

    public static DetailScreenStoreWrapper c(W0 w0) {
        return (DetailScreenStoreWrapper) p015f7.g.e(w0.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DetailScreenStoreWrapper get() {
        return c(this.a);
    }
}
