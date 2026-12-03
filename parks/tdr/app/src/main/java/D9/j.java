package D9;

import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.assign.AssignFragment;
import p070x8.X2;
import w7.U;

/* JADX INFO: compiled from: AssignFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class j {
    public static void a(AssignFragment assignFragment, p066w8.d dVar) {
        assignFragment.dispatcher = dVar;
    }

    public static void b(AssignFragment assignFragment, U u) {
        assignFragment.gaTracker = u;
    }

    public static void c(AssignFragment assignFragment, X2 x2) {
        assignFragment.sharedActionCreator = x2;
    }

    public static void d(AssignFragment assignFragment, OnlineCheckInScreenStore onlineCheckInScreenStore) {
        assignFragment.sharedStore = onlineCheckInScreenStore;
    }
}
