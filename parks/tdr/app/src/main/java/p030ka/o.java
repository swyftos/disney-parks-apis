package p030ka;

import jp.tokyodisneyresort.portalapp.flux.stores.PurchaseHistoryStore;
import jp.tokyodisneyresort.portalapp.ui.purchasehistory.PurchaseHistoryActivity;
import p066w8.d;
import p070x8.C1827r3;

/* JADX INFO: compiled from: PurchaseHistoryActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class o {
    public static void a(PurchaseHistoryActivity purchaseHistoryActivity, C1827r3 c1827r3) {
        purchaseHistoryActivity.actionCreator = c1827r3;
    }

    public static void b(PurchaseHistoryActivity purchaseHistoryActivity, d dVar) {
        purchaseHistoryActivity.dispatcher = dVar;
    }

    public static void c(PurchaseHistoryActivity purchaseHistoryActivity, PurchaseHistoryStore purchaseHistoryStore) {
        purchaseHistoryActivity.sharedStore = purchaseHistoryStore;
    }
}
