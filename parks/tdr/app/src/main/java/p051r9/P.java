package p051r9;

import D8.LoadingScreen;
import D8.LocationState;
import D8.User;
import jp.tokyodisneyresort.portalapp.flux.stores.LoadingScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import p066w8.d;
import p066w8.q;
import p070x8.C1785l1;
import p070x8.C1830s1;
import p070x8.G1;
import p070x8.o4;

/* JADX INFO: compiled from: LoadingFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class P {
    public static void a(O o, C1785l1 c1785l1) {
        o.actionCreator = c1785l1;
    }

    public static void b(O o, q<LoadingScreen> qVar) {
        o.asyncDispatcher = qVar;
    }

    public static void c(O o, q<User> qVar) {
        o.asyncUserDispatcher = qVar;
    }

    public static void d(O o, d dVar) {
        o.dispatcher = dVar;
    }

    public static void e(O o, C1830s1 c1830s1) {
        o.locationActionCreator = c1830s1;
    }

    public static void f(O o, q<LocationState> qVar) {
        o.locationDispatcher = qVar;
    }

    public static void g(O o, G1 g1) {
        o.sharedActionCreator = g1;
    }

    public static void h(O o, MainScreenStore mainScreenStore) {
        o.sharedStore = mainScreenStore;
    }

    public static void i(O o, LoadingScreenStoreWrapper loadingScreenStoreWrapper) {
        o.storeWrapper = loadingScreenStoreWrapper;
    }

    public static void j(O o, o4 o4Var) {
        o.userActionCreator = o4Var;
    }

    public static void k(O o, UserStoreWrapper userStoreWrapper) {
        o.userStoreWrapper = userStoreWrapper;
    }
}
