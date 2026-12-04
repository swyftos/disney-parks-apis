package E9;

import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.MinimumAttendFragment;
import p070x8.X2;
import w7.U;

/* JADX INFO: compiled from: MinimumAttendFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class o {
    public static void a(MinimumAttendFragment minimumAttendFragment, p066w8.d dVar) {
        minimumAttendFragment.dispatcher = dVar;
    }

    public static void b(MinimumAttendFragment minimumAttendFragment, U u) {
        minimumAttendFragment.gaTracker = u;
    }

    public static void c(MinimumAttendFragment minimumAttendFragment, X2 x2) {
        minimumAttendFragment.sharedActionCreator = x2;
    }

    public static void d(MinimumAttendFragment minimumAttendFragment, OnlineCheckInScreenStore onlineCheckInScreenStore) {
        minimumAttendFragment.sharedStore = onlineCheckInScreenStore;
    }
}
