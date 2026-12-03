package Y9;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.orderconfirmation.OrderConfirmationFragment;
import p070x8.C1741h3;
import w7.U;

/* JADX INFO: compiled from: OrderConfirmationFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class K {
    public static void a(OrderConfirmationFragment orderConfirmationFragment, p066w8.d dVar) {
        orderConfirmationFragment.dispatcher = dVar;
    }

    public static void b(OrderConfirmationFragment orderConfirmationFragment, U u) {
        orderConfirmationFragment.gaTracker = u;
    }

    public static void c(OrderConfirmationFragment orderConfirmationFragment, C1741h3 c1741h3) {
        orderConfirmationFragment.sharedActionCreator = c1741h3;
    }

    public static void d(OrderConfirmationFragment orderConfirmationFragment, PhotoScreenStore photoScreenStore) {
        orderConfirmationFragment.sharedStore = photoScreenStore;
    }
}
