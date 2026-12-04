package K9;

import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.key.SmartKeyFragment;
import p070x8.X2;
import w7.U;

/* JADX INFO: compiled from: SmartKeyFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class H {
    public static void a(SmartKeyFragment smartKeyFragment, p066w8.d dVar) {
        smartKeyFragment.dispatcher = dVar;
    }

    public static void b(SmartKeyFragment smartKeyFragment, U u) {
        smartKeyFragment.gaTracker = u;
    }

    public static void c(SmartKeyFragment smartKeyFragment, X2 x2) {
        smartKeyFragment.sharedActionCreator = x2;
    }

    public static void d(SmartKeyFragment smartKeyFragment, OnlineCheckInScreenStore onlineCheckInScreenStore) {
        smartKeyFragment.sharedStore = onlineCheckInScreenStore;
    }
}
