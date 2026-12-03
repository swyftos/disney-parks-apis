package C9;

import dagger.android.DispatchingAndroidInjector;
import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInActivity;
import p070x8.X2;

/* JADX INFO: compiled from: OnlineCheckInActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class g {
    public static void a(OnlineCheckInActivity onlineCheckInActivity, p066w8.d dVar) {
        onlineCheckInActivity.dispatcher = dVar;
    }

    public static void b(OnlineCheckInActivity onlineCheckInActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        onlineCheckInActivity.dispatchingAndroidInjector = dispatchingAndroidInjector;
    }

    public static void c(OnlineCheckInActivity onlineCheckInActivity, X2 x2) {
        onlineCheckInActivity.sharedActionCreator = x2;
    }

    public static void d(OnlineCheckInActivity onlineCheckInActivity, OnlineCheckInScreenStore onlineCheckInScreenStore) {
        onlineCheckInActivity.sharedStore = onlineCheckInScreenStore;
    }
}
