package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.CreditInfoScreenStoreWrapper;

/* JADX INFO: compiled from: CreditInfoScreenModule_ProvideAsyncCreditInfoScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class L0 implements p015f7.d<w8.q<D8.c>> {
    private final K0 a;
    private final p042o7.b<CreditInfoScreenStoreWrapper> b;

    public L0(K0 k0, p042o7.b<CreditInfoScreenStoreWrapper> bVar) {
        this.a = k0;
        this.b = bVar;
    }

    public static L0 a(K0 k0, p042o7.b<CreditInfoScreenStoreWrapper> bVar) {
        return new L0(k0, bVar);
    }

    public static w8.q<D8.c> c(K0 k0, CreditInfoScreenStoreWrapper creditInfoScreenStoreWrapper) {
        return (w8.q) p015f7.g.e(k0.a(creditInfoScreenStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.c> get() {
        return c(this.a, this.b.get());
    }
}
