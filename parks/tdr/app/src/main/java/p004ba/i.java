package p004ba;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.history.PhotoPurchaseHistoryListFragment;
import p066w8.d;
import p070x8.C1741h3;
import w7.U;

/* JADX INFO: compiled from: PhotoPurchaseHistoryListFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class i {
    public static void a(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment, d dVar) {
        photoPurchaseHistoryListFragment.dispatcher = dVar;
    }

    public static void b(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment, U u) {
        photoPurchaseHistoryListFragment.gaTracker = u;
    }

    public static void c(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment, C1741h3 c1741h3) {
        photoPurchaseHistoryListFragment.sharedActionCreator = c1741h3;
    }

    public static void d(PhotoPurchaseHistoryListFragment photoPurchaseHistoryListFragment, PhotoScreenStore photoScreenStore) {
        photoPurchaseHistoryListFragment.sharedStore = photoScreenStore;
    }
}
