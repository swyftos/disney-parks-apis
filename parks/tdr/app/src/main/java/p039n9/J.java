package p039n9;

import D8.User;
import jp.tokyodisneyresort.portalapp.flux.stores.LoginScreenStore;
import jp.tokyodisneyresort.portalapp.ui.login.LoginActivity;
import p066w8.d;
import p066w8.q;
import p070x8.C1835t1;
import p070x8.o4;

/* JADX INFO: compiled from: LoginActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class J {
    public static void a(LoginActivity loginActivity, d dVar) {
        loginActivity.dispatcher = dVar;
    }

    public static void b(LoginActivity loginActivity, C1835t1 c1835t1) {
        loginActivity.sharedActionCreator = c1835t1;
    }

    public static void c(LoginActivity loginActivity, LoginScreenStore loginScreenStore) {
        loginActivity.sharedStore = loginScreenStore;
    }

    public static void d(LoginActivity loginActivity, o4 o4Var) {
        loginActivity.userActions = o4Var;
    }

    public static void e(LoginActivity loginActivity, q<User> qVar) {
        loginActivity.userAsyncDispatcher = qVar;
    }
}
