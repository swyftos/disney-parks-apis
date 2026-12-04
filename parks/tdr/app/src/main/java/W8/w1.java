package W8;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestTimeSelectFragment;

/* JADX INFO: compiled from: EntryRequestTimeSelectFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class w1 {
    public static void a(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, p070x8.P p) {
        entryRequestTimeSelectFragment.actionCreator = p;
    }

    public static void b(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, p066w8.d dVar) {
        entryRequestTimeSelectFragment.dispatcher = dVar;
    }

    public static void c(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, w7.U u) {
        entryRequestTimeSelectFragment.gaTracker = u;
    }

    public static void d(EntryRequestTimeSelectFragment entryRequestTimeSelectFragment, EntryRequestScreenStore entryRequestScreenStore) {
        entryRequestTimeSelectFragment.sharedStore = entryRequestScreenStore;
    }
}
