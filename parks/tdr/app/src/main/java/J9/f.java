package J9;

import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.information.OnlineCheckInInformationFragment;
import p070x8.X2;

/* JADX INFO: compiled from: OnlineCheckInInformationFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class f {
    public static void a(OnlineCheckInInformationFragment onlineCheckInInformationFragment, p066w8.d dVar) {
        onlineCheckInInformationFragment.dispatcher = dVar;
    }

    public static void b(OnlineCheckInInformationFragment onlineCheckInInformationFragment, X2 x2) {
        onlineCheckInInformationFragment.sharedActionCreator = x2;
    }

    public static void c(OnlineCheckInInformationFragment onlineCheckInInformationFragment, OnlineCheckInScreenStore onlineCheckInScreenStore) {
        onlineCheckInInformationFragment.sharedStore = onlineCheckInScreenStore;
    }
}
