package jp.tokyodisneyresort.portalapp.ui.main.my;

import D8.User;
import jp.tokyodisneyresort.portalapp.flux.stores.SpotLightDetailScreenStore;

/* JADX INFO: compiled from: SpotLightDetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class l4 {
    public static void a(SpotLightDetailActivity spotLightDetailActivity, p066w8.d dVar) {
        spotLightDetailActivity.dispatcher = dVar;
    }

    public static void b(SpotLightDetailActivity spotLightDetailActivity, p070x8.B3 b3) {
        spotLightDetailActivity.sharedActionCreator = b3;
    }

    public static void c(SpotLightDetailActivity spotLightDetailActivity, SpotLightDetailScreenStore spotLightDetailScreenStore) {
        spotLightDetailActivity.sharedStore = spotLightDetailScreenStore;
    }

    public static void d(SpotLightDetailActivity spotLightDetailActivity, p070x8.o4 o4Var) {
        spotLightDetailActivity.userActionCreator = o4Var;
    }

    public static void e(SpotLightDetailActivity spotLightDetailActivity, p066w8.q<User> qVar) {
        spotLightDetailActivity.userAsyncDispatcher = qVar;
    }
}
