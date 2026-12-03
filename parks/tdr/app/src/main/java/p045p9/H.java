package p045p9;

import jp.tokyodisneyresort.portalapp.flux.stores.BuyTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import p066w8.d;
import p070x8.C1814p;
import w7.U;

/* JADX INFO: compiled from: BuyTabScreenDelegateImp_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class H {
    public static void a(F f, C1814p c1814p) {
        f.actionCreator = c1814p;
    }

    public static void b(F f, d dVar) {
        f.dispatcher = dVar;
    }

    public static void c(F f, U u) {
        f.gaTracker = u;
    }

    public static void d(F f, LocationStoreWrapper locationStoreWrapper) {
        f.locationWrapper = locationStoreWrapper;
    }

    public static void e(F f, BuyTabScreenStore buyTabScreenStore) {
        f.store = buyTabScreenStore;
    }
}
