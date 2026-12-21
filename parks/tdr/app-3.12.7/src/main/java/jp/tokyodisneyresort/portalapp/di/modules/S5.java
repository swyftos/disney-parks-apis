package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PurchaseHistoryStore;
import jp.tokyodisneyresort.portalapp.ui.purchasehistory.PurchaseHistoryActivity;

/* JADX INFO: compiled from: PurchaseHistoryModule_ProvidePurchaseHistoryStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class S5 implements p022b7.d<PurchaseHistoryStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R5 f37995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<PurchaseHistoryActivity> f37996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f37997c;

    public S5(R5 r10, p139k7.b<PurchaseHistoryActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f37995a = r10;
        this.f37996b = bVar;
        this.f37997c = bVar2;
    }

    public static S5 a(R5 r10, p139k7.b<PurchaseHistoryActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new S5(r10, bVar, bVar2);
    }

    public static PurchaseHistoryStore c(R5 r10, PurchaseHistoryActivity purchaseHistoryActivity, androidx.lifecycle.K.b bVar) {
        return (PurchaseHistoryStore) p022b7.g.e(r10.a(purchaseHistoryActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PurchaseHistoryStore get() {
        return c(this.f37995a, this.f37996b.get(), this.f37997c.get());
    }
}
