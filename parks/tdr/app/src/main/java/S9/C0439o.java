package S9;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.list.OrderDetailFragment;
import p070x8.C1741h3;

/* JADX INFO: renamed from: S9.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OrderDetailFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0439o {
    public static void a(OrderDetailFragment orderDetailFragment, p066w8.d dVar) {
        orderDetailFragment.dispatcher = dVar;
    }

    public static void b(OrderDetailFragment orderDetailFragment, w7.U u) {
        orderDetailFragment.gaTracker = u;
    }

    public static void c(OrderDetailFragment orderDetailFragment, C1741h3 c1741h3) {
        orderDetailFragment.sharedActionCreator = c1741h3;
    }

    public static void d(OrderDetailFragment orderDetailFragment, PhotoScreenStore photoScreenStore) {
        orderDetailFragment.sharedStore = photoScreenStore;
    }
}
