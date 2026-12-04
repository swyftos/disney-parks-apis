package p063v9;

import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PlayTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import p066w8.d;
import p070x8.C1787l3;
import w7.U;

/* JADX INFO: compiled from: PlayTabScreenDelegateImp_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C {
    public static void a(A a, C1787l3 c1787l3) {
        a.actionCreator = c1787l3;
    }

    public static void b(A a, d dVar) {
        a.dispatcher = dVar;
    }

    public static void c(A a, U u) {
        a.gaTracker = u;
    }

    public static void d(A a, LocationStoreWrapper locationStoreWrapper) {
        a.locationWrapper = locationStoreWrapper;
    }

    public static void e(A a, PlayTabScreenStore playTabScreenStore) {
        a.store = playTabScreenStore;
    }

    public static void f(A a, UserStoreWrapper userStoreWrapper) {
        a.userStoreWrapper = userStoreWrapper;
    }
}
