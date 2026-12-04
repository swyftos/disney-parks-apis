package p068wa;

import D8.User;
import T7.f;
import jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
import p066w8.d;
import p066w8.q;
import p070x8.N3;
import p070x8.o4;

/* JADX INFO: compiled from: TpsWebViewActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class K0 {
    public static void a(TpsWebViewActivity tpsWebViewActivity, N3 n3) {
        tpsWebViewActivity.actionCreator = n3;
    }

    public static void b(TpsWebViewActivity tpsWebViewActivity, q<User> qVar) {
        tpsWebViewActivity.asyncUserDispatcher = qVar;
    }

    public static void c(TpsWebViewActivity tpsWebViewActivity, d dVar) {
        tpsWebViewActivity.dispatcher = dVar;
    }

    public static void d(TpsWebViewActivity tpsWebViewActivity, f fVar) {
        tpsWebViewActivity.facilityLogic = fVar;
    }

    public static void e(TpsWebViewActivity tpsWebViewActivity, TpsWebViewScreenStore tpsWebViewScreenStore) {
        tpsWebViewActivity.store = tpsWebViewScreenStore;
    }

    public static void f(TpsWebViewActivity tpsWebViewActivity, o4 o4Var) {
        tpsWebViewActivity.userActionCreator = o4Var;
    }
}
