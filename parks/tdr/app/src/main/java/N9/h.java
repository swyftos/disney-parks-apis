package N9;

import D8.LocationState;
import D8.User;
import jp.tokyodisneyresort.portalapp.flux.stores.DebugSettingsScreenStore;
import jp.tokyodisneyresort.portalapp.ui.otherInformation.DebugSettingsActivity;
import p066w8.q;
import p070x8.C1830s1;
import p070x8.C1853x;
import p070x8.o4;

/* JADX INFO: compiled from: DebugSettingsActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class h {
    public static void a(DebugSettingsActivity debugSettingsActivity, C1853x c1853x) {
        debugSettingsActivity.actionCreator = c1853x;
    }

    public static void b(DebugSettingsActivity debugSettingsActivity, p066w8.d dVar) {
        debugSettingsActivity.dispatcher = dVar;
    }

    public static void c(DebugSettingsActivity debugSettingsActivity, C1830s1 c1830s1) {
        debugSettingsActivity.locationActionCreator = c1830s1;
    }

    public static void d(DebugSettingsActivity debugSettingsActivity, q<LocationState> qVar) {
        debugSettingsActivity.locationDispatcher = qVar;
    }

    public static void e(DebugSettingsActivity debugSettingsActivity, DebugSettingsScreenStore debugSettingsScreenStore) {
        debugSettingsActivity.sharedStore = debugSettingsScreenStore;
    }

    public static void f(DebugSettingsActivity debugSettingsActivity, o4 o4Var) {
        debugSettingsActivity.userActions = o4Var;
    }

    public static void g(DebugSettingsActivity debugSettingsActivity, q<User> qVar) {
        debugSettingsActivity.userAsyncDispatcher = qVar;
    }
}
