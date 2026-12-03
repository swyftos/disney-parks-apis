package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.CreditInfoScreenStoreWrapper;

/* JADX INFO: compiled from: CreditInfoScreenModule_ProvideCreditInfoScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class N0 implements p015f7.d<CreditInfoScreenStoreWrapper> {
    private final K0 a;

    public N0(K0 k0) {
        this.a = k0;
    }

    public static N0 a(K0 k0) {
        return new N0(k0);
    }

    public static CreditInfoScreenStoreWrapper c(K0 k0) {
        return (CreditInfoScreenStoreWrapper) p015f7.g.e(k0.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CreditInfoScreenStoreWrapper get() {
        return c(this.a);
    }
}
