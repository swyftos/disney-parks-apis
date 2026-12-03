package p064va;

import D8.User;
import jp.tokyodisneyresort.portalapp.flux.stores.UserSettingsScreenStore;
import jp.tokyodisneyresort.portalapp.ui.user.UserSettingsActivity;
import p066w8.d;
import p066w8.q;
import p070x8.o4;
import p070x8.p4;

/* JADX INFO: compiled from: UserSettingsActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class a0 {
    public static void a(UserSettingsActivity userSettingsActivity, p4 p4Var) {
        userSettingsActivity.actionCreator = p4Var;
    }

    public static void b(UserSettingsActivity userSettingsActivity, q<User> qVar) {
        userSettingsActivity.asyncUserDispatcher = qVar;
    }

    public static void c(UserSettingsActivity userSettingsActivity, d dVar) {
        userSettingsActivity.dispatcher = dVar;
    }

    public static void d(UserSettingsActivity userSettingsActivity, UserSettingsScreenStore userSettingsScreenStore) {
        userSettingsActivity.store = userSettingsScreenStore;
    }

    public static void e(UserSettingsActivity userSettingsActivity, o4 o4Var) {
        userSettingsActivity.userActionCreator = o4Var;
    }
}
