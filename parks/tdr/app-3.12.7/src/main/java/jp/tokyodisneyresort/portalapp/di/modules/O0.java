package jp.tokyodisneyresort.portalapp.di.modules;

import p296w8.C5608w;

/* JADX INFO: compiled from: CreditInfoScreenModule_ProvideCreditInfoScreenActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class O0 implements p022b7.d<C5608w> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0 f37945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<K7.a> f37946b;

    public O0(M0 m10, p139k7.b<K7.a> bVar) {
        this.f37945a = m10;
        this.f37946b = bVar;
    }

    public static O0 a(M0 m10, p139k7.b<K7.a> bVar) {
        return new O0(m10, bVar);
    }

    public static C5608w c(M0 m10, K7.a aVar) {
        return (C5608w) p022b7.g.e(m10.b(aVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5608w get() {
        return c(this.f37945a, this.f37946b.get());
    }
}
