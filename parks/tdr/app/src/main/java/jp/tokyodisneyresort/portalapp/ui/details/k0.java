package jp.tokyodisneyresort.portalapp.ui.details;

import D8.User;
import p070x8.o4;

/* JADX INFO: compiled from: DetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class k0 {
    public static void a(DetailActivity detailActivity, o4 o4Var) {
        detailActivity.userActionCreator = o4Var;
    }

    public static void b(DetailActivity detailActivity, p066w8.q<User> qVar) {
        detailActivity.userAsyncDispatcher = qVar;
    }
}
