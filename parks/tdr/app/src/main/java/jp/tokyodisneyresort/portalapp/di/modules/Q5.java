package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.PurchaseHistoryStore;
import jp.tokyodisneyresort.portalapp.ui.purchasehistory.PurchaseHistoryActivity;

/* JADX INFO: compiled from: PurchaseHistoryModule_ProvidePurchaseHistoryStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q5 implements p015f7.d<PurchaseHistoryStore> {
    private final P5 a;
    private final p042o7.b<PurchaseHistoryActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public Q5(P5 p9, p042o7.b<PurchaseHistoryActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = p9;
        this.b = bVar;
        this.c = bVar2;
    }

    public static Q5 a(P5 p9, p042o7.b<PurchaseHistoryActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new Q5(p9, bVar, bVar2);
    }

    public static PurchaseHistoryStore c(P5 p9, PurchaseHistoryActivity purchaseHistoryActivity, androidx.lifecycle.K.b bVar) {
        return (PurchaseHistoryStore) p015f7.g.e(p9.a(purchaseHistoryActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PurchaseHistoryStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
