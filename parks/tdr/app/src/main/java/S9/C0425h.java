package S9;

import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.photo.list.OrderCompleteFragment;
import p070x8.C1741h3;

/* JADX INFO: renamed from: S9.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OrderCompleteFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0425h {
    public static void a(OrderCompleteFragment orderCompleteFragment, p066w8.d dVar) {
        orderCompleteFragment.dispatcher = dVar;
    }

    public static void b(OrderCompleteFragment orderCompleteFragment, w7.U u) {
        orderCompleteFragment.gaTracker = u;
    }

    public static void c(OrderCompleteFragment orderCompleteFragment, C1741h3 c1741h3) {
        orderCompleteFragment.sharedActionCreator = c1741h3;
    }

    public static void d(OrderCompleteFragment orderCompleteFragment, PhotoScreenStore photoScreenStore) {
        orderCompleteFragment.sharedStore = photoScreenStore;
    }
}
