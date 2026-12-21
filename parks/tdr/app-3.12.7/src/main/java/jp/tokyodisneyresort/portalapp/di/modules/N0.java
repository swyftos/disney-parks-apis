package jp.tokyodisneyresort.portalapp.di.modules;

import C8.C0744c;
import jp.tokyodisneyresort.portalapp.flux.stores.CreditInfoScreenStoreWrapper;

/* JADX INFO: compiled from: CreditInfoScreenModule_ProvideAsyncCreditInfoScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class N0 implements p022b7.d<p283v8.r<C0744c>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0 f37930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<CreditInfoScreenStoreWrapper> f37931b;

    public N0(M0 m10, p139k7.b<CreditInfoScreenStoreWrapper> bVar) {
        this.f37930a = m10;
        this.f37931b = bVar;
    }

    public static N0 a(M0 m10, p139k7.b<CreditInfoScreenStoreWrapper> bVar) {
        return new N0(m10, bVar);
    }

    public static p283v8.r<C0744c> c(M0 m10, CreditInfoScreenStoreWrapper creditInfoScreenStoreWrapper) {
        return (p283v8.r) p022b7.g.e(m10.a(creditInfoScreenStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<C0744c> get() {
        return c(this.f37930a, this.f37931b.get());
    }
}
