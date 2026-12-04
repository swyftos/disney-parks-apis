package F9;

import jp.tokyodisneyresort.portalapp.flux.stores.OnlineCheckInScreenStore;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attention.AttentionFragment;
import p070x8.X2;
import w7.U;

/* JADX INFO: compiled from: AttentionFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class d {
    public static void a(AttentionFragment attentionFragment, p066w8.d dVar) {
        attentionFragment.dispatcher = dVar;
    }

    public static void b(AttentionFragment attentionFragment, U u) {
        attentionFragment.gaTracker = u;
    }

    public static void c(AttentionFragment attentionFragment, X2 x2) {
        attentionFragment.sharedActionCreator = x2;
    }

    public static void d(AttentionFragment attentionFragment, OnlineCheckInScreenStore onlineCheckInScreenStore) {
        attentionFragment.sharedStore = onlineCheckInScreenStore;
    }
}
