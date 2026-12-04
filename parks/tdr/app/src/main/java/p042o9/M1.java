package p042o9;

import D8.LocationState;
import D8.MainMapScreen;
import D8.User;
import jp.tokyodisneyresort.portalapp.flux.stores.FilterStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.MainMapStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.main.b;
import p045p9.u;
import p066w8.q;
import p070x8.C1830s1;
import p070x8.F1;
import p070x8.o4;
import w7.U;

/* JADX INFO: compiled from: MainMapFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class M1 {
    public static void a(b bVar, q<MainMapScreen> qVar) {
        bVar.asyncDispatcher = qVar;
    }

    public static void b(b bVar, u uVar) {
        bVar.buyTabScreenDelegate = uVar;
    }

    public static void c(b bVar, p048q9.q qVar) {
        bVar.eatTabScreenDelegate = qVar;
    }

    public static void d(b bVar, FilterStoreWrapper filterStoreWrapper) {
        bVar.filterStoreWrapper = filterStoreWrapper;
    }

    public static void e(b bVar, U u) {
        bVar.gaTracker = u;
    }

    public static void f(b bVar, C1830s1 c1830s1) {
        bVar.locationActionCreator = c1830s1;
    }

    public static void g(b bVar, q<LocationState> qVar) {
        bVar.locationDispatcher = qVar;
    }

    public static void h(b bVar, LocationStoreWrapper locationStoreWrapper) {
        bVar.locationStoreWrapper = locationStoreWrapper;
    }

    public static void i(b bVar, F1 f1) {
        bVar.mapActionCreator = f1;
    }

    public static void j(b bVar, MainMapStoreWrapper mainMapStoreWrapper) {
        bVar.mapStoreWrapper = mainMapStoreWrapper;
    }

    public static void k(b bVar, p063v9.q qVar) {
        bVar.playTabScreenDelegate = qVar;
    }

    public static void l(b bVar, o4 o4Var) {
        bVar.userActionCreator = o4Var;
    }

    public static void m(b bVar, q<User> qVar) {
        bVar.userAsyncDispatcher = qVar;
    }

    public static void n(b bVar, UserStoreWrapper userStoreWrapper) {
        bVar.userStoreWrapper = userStoreWrapper;
    }
}
