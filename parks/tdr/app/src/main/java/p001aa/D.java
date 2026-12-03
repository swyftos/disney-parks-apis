package p001aa;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.DeliveryDestinationFragment;
import p066w8.d;
import p070x8.C1741h3;
import w7.U;

/* JADX INFO: compiled from: DeliveryDestinationFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class D {
    public static void a(DeliveryDestinationFragment deliveryDestinationFragment, d dVar) {
        deliveryDestinationFragment.dispatcher = dVar;
    }

    public static void b(DeliveryDestinationFragment deliveryDestinationFragment, U u) {
        deliveryDestinationFragment.gaTracker = u;
    }

    public static void c(DeliveryDestinationFragment deliveryDestinationFragment, C1741h3 c1741h3) {
        deliveryDestinationFragment.sharedActionCreator = c1741h3;
    }

    public static void d(DeliveryDestinationFragment deliveryDestinationFragment, PhotoScreenStore photoScreenStore) {
        deliveryDestinationFragment.sharedStore = photoScreenStore;
    }
}
