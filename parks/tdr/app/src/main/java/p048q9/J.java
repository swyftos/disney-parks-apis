package p048q9;

import jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import p066w8.d;
import p070x8.E;
import w7.U;

/* JADX INFO: compiled from: EatTabScreenDelegateImp_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class J {
    public static void a(H h, E e) {
        h.actionCreator = e;
    }

    public static void b(H h, d dVar) {
        h.dispatcher = dVar;
    }

    public static void c(H h, U u) {
        h.gaTracker = u;
    }

    public static void d(H h, LocationStoreWrapper locationStoreWrapper) {
        h.locationWrapper = locationStoreWrapper;
    }

    public static void e(H h, EatTabScreenStore eatTabScreenStore) {
        h.store = eatTabScreenStore;
    }

    public static void f(H h, UserStoreWrapper userStoreWrapper) {
        h.userStoreWrapper = userStoreWrapper;
    }
}
