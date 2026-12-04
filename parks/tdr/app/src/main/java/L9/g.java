package L9;

import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.notice.OnlineCheckInNoticeFragment;
import p070x8.X2;

/* JADX INFO: compiled from: OnlineCheckInNoticeFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class g {
    public static void a(OnlineCheckInNoticeFragment onlineCheckInNoticeFragment, p066w8.d dVar) {
        onlineCheckInNoticeFragment.dispatcher = dVar;
    }

    public static void b(OnlineCheckInNoticeFragment onlineCheckInNoticeFragment, X2 x2) {
        onlineCheckInNoticeFragment.sharedActionCreator = x2;
    }

    public static void c(OnlineCheckInNoticeFragment onlineCheckInNoticeFragment, OnlineCheckInScreenStore onlineCheckInScreenStore) {
        onlineCheckInNoticeFragment.sharedStore = onlineCheckInScreenStore;
    }
}
