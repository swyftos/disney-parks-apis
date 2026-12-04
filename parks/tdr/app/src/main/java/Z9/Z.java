package Z9;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.orderfixing.OrderFixingFragment;
import p070x8.C1741h3;

/* JADX INFO: compiled from: OrderFixingFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class Z {
    public static void a(OrderFixingFragment orderFixingFragment, p066w8.d dVar) {
        orderFixingFragment.dispatcher = dVar;
    }

    public static void b(OrderFixingFragment orderFixingFragment, w7.U u) {
        orderFixingFragment.gaTracker = u;
    }

    public static void c(OrderFixingFragment orderFixingFragment, C1741h3 c1741h3) {
        orderFixingFragment.sharedActionCreator = c1741h3;
    }

    public static void d(OrderFixingFragment orderFixingFragment, PhotoScreenStore photoScreenStore) {
        orderFixingFragment.sharedStore = photoScreenStore;
    }
}
