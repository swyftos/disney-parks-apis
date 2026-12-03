package I8;

import D8.BaseFastPassState;
import jp.tokyodisneyresort.portalapp.flux.stores.BaseFastPassStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.NewsStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import p070x8.C1717d;
import p070x8.C1722e;
import p070x8.R2;

/* JADX INFO: compiled from: BaseActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class r0 {
    public static void a(q0 q0Var, p066w8.d dVar) {
        q0Var.baseDispatcher = dVar;
    }

    public static void b(q0 q0Var, C1717d c1717d) {
        q0Var.baseFastPassActionCreator = c1717d;
    }

    public static void c(q0 q0Var, p066w8.q<BaseFastPassState> qVar) {
        q0Var.baseFastPassDispathcer = qVar;
    }

    public static void d(q0 q0Var, BaseFastPassStoreWrapper baseFastPassStoreWrapper) {
        q0Var.baseFastPassStoreWrapper = baseFastPassStoreWrapper;
    }

    public static void e(q0 q0Var, C1722e c1722e) {
        q0Var.baseScreenActionCreator = c1722e;
    }

    public static void f(q0 q0Var, C1722e c1722e) {
        q0Var.baseSharedActionCreator = c1722e;
    }

    public static void g(q0 q0Var, w7.U u) {
        q0Var.gaTracker = u;
    }

    public static void h(q0 q0Var, LocationStoreWrapper locationStoreWrapper) {
        q0Var.locationStoreWrapper = locationStoreWrapper;
    }

    public static void i(q0 q0Var, R2 r2) {
        q0Var.newsActionCreator = r2;
    }

    public static void j(q0 q0Var, p066w8.q<D8.C> qVar) {
        q0Var.newsDispatcher = qVar;
    }

    public static void k(q0 q0Var, NewsStoreWrapper newsStoreWrapper) {
        q0Var.newsStoreWrapper = newsStoreWrapper;
    }

    public static void l(q0 q0Var, UserStoreWrapper userStoreWrapper) {
        q0Var.userStoreWrapper = userStoreWrapper;
    }

    public static void m(q0 q0Var, androidx.lifecycle.K.b bVar) {
        q0Var.viewModelFactory = bVar;
    }
}
