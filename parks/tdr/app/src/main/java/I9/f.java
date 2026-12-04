package I9;

import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.guide.OnlineCheckInGuideFragment;
import p070x8.X2;

/* JADX INFO: compiled from: OnlineCheckInGuideFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class f {
    public static void a(OnlineCheckInGuideFragment onlineCheckInGuideFragment, p066w8.d dVar) {
        onlineCheckInGuideFragment.dispatcher = dVar;
    }

    public static void b(OnlineCheckInGuideFragment onlineCheckInGuideFragment, X2 x2) {
        onlineCheckInGuideFragment.sharedActionCreator = x2;
    }

    public static void c(OnlineCheckInGuideFragment onlineCheckInGuideFragment, OnlineCheckInScreenStore onlineCheckInScreenStore) {
        onlineCheckInGuideFragment.sharedStore = onlineCheckInScreenStore;
    }
}
