package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.CreditInfoScreenStoreWrapper;

/* JADX INFO: compiled from: CreditInfoScreenModule_ProvideCreditInfoScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class P0 implements p022b7.d<CreditInfoScreenStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0 f37958a;

    public P0(M0 m10) {
        this.f37958a = m10;
    }

    public static P0 a(M0 m10) {
        return new P0(m10);
    }

    public static CreditInfoScreenStoreWrapper c(M0 m10) {
        return (CreditInfoScreenStoreWrapper) p022b7.g.e(m10.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CreditInfoScreenStoreWrapper get() {
        return c(this.f37958a);
    }
}
