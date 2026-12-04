package p039n9;

import D8.User;
import jp.tokyodisneyresort.portalapp.ui.login.LoginOneIDActivity;
import p066w8.q;
import p070x8.o4;

/* JADX INFO: compiled from: LoginOneIDActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class t0 {
    public static void a(LoginOneIDActivity loginOneIDActivity, o4 o4Var) {
        loginOneIDActivity.userActions = o4Var;
    }

    public static void b(LoginOneIDActivity loginOneIDActivity, q<User> qVar) {
        loginOneIDActivity.userAsyncDispatcher = qVar;
    }
}
