package p001aa;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.DeliveryTimeFragment;
import p066w8.d;
import p070x8.C1741h3;
import w7.U;

/* JADX INFO: compiled from: DeliveryTimeFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class G {
    public static void a(DeliveryTimeFragment deliveryTimeFragment, d dVar) {
        deliveryTimeFragment.dispatcher = dVar;
    }

    public static void b(DeliveryTimeFragment deliveryTimeFragment, U u) {
        deliveryTimeFragment.gaTracker = u;
    }

    public static void c(DeliveryTimeFragment deliveryTimeFragment, C1741h3 c1741h3) {
        deliveryTimeFragment.sharedActionCreator = c1741h3;
    }

    public static void d(DeliveryTimeFragment deliveryTimeFragment, PhotoScreenStore photoScreenStore) {
        deliveryTimeFragment.sharedStore = photoScreenStore;
    }
}
