package jp.tokyodisneyresort.portalapp.ui.main.my;

import D8.MyTabContent;
import D8.User;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.MyTabContentStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MyTabContentView_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C1266z3 {
    public static void a(MyTabContentView myTabContentView, p070x8.N2 n2) {
        myTabContentView.actionCreator = n2;
    }

    public static void b(MyTabContentView myTabContentView, p066w8.q<MyTabContent> qVar) {
        myTabContentView.asyncDispatcher = qVar;
    }

    public static void c(MyTabContentView myTabContentView, w7.U u) {
        myTabContentView.gaTracker = u;
    }

    public static void d(MyTabContentView myTabContentView, LocationStoreWrapper locationStoreWrapper) {
        myTabContentView.locationWrapper = locationStoreWrapper;
    }

    public static void e(MyTabContentView myTabContentView, MyTabContentStoreWrapper myTabContentStoreWrapper) {
        myTabContentView.storeWrapper = myTabContentStoreWrapper;
    }

    public static void f(MyTabContentView myTabContentView, p070x8.o4 o4Var) {
        myTabContentView.userActions = o4Var;
    }

    public static void g(MyTabContentView myTabContentView, p066w8.q<User> qVar) {
        myTabContentView.userAsyncDispatcher = qVar;
    }

    public static void h(MyTabContentView myTabContentView, UserStoreWrapper userStoreWrapper) {
        myTabContentView.userStoreWrapper = userStoreWrapper;
    }
}
