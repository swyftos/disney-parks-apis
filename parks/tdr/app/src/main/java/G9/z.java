package G9;

import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.checkin.CheckInFragment;
import p070x8.X2;
import w7.U;

/* JADX INFO: compiled from: CheckInFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class z {
    public static void a(CheckInFragment checkInFragment, p066w8.d dVar) {
        checkInFragment.dispatcher = dVar;
    }

    public static void b(CheckInFragment checkInFragment, U u) {
        checkInFragment.gaTracker = u;
    }

    public static void c(CheckInFragment checkInFragment, X2 x2) {
        checkInFragment.sharedActionCreator = x2;
    }

    public static void d(CheckInFragment checkInFragment, OnlineCheckInScreenStore onlineCheckInScreenStore) {
        checkInFragment.sharedStore = onlineCheckInScreenStore;
    }
}
