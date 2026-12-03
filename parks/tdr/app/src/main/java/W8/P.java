package W8;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestConflictFragment;

/* JADX INFO: compiled from: EntryRequestConflictFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class P {
    public static void a(EntryRequestConflictFragment entryRequestConflictFragment, p070x8.P p) {
        entryRequestConflictFragment.actionCreator = p;
    }

    public static void b(EntryRequestConflictFragment entryRequestConflictFragment, p066w8.d dVar) {
        entryRequestConflictFragment.dispatcher = dVar;
    }

    public static void c(EntryRequestConflictFragment entryRequestConflictFragment, w7.U u) {
        entryRequestConflictFragment.gaTracker = u;
    }

    public static void d(EntryRequestConflictFragment entryRequestConflictFragment, EntryRequestScreenStore entryRequestScreenStore) {
        entryRequestConflictFragment.sharedStore = entryRequestScreenStore;
    }
}
