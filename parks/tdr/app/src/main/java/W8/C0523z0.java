package W8;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestSelectFragment;

/* JADX INFO: renamed from: W8.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestSelectFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0523z0 {
    public static void a(EntryRequestSelectFragment entryRequestSelectFragment, p070x8.P p) {
        entryRequestSelectFragment.actionCreator = p;
    }

    public static void b(EntryRequestSelectFragment entryRequestSelectFragment, p066w8.d dVar) {
        entryRequestSelectFragment.dispatcher = dVar;
    }

    public static void c(EntryRequestSelectFragment entryRequestSelectFragment, w7.U u) {
        entryRequestSelectFragment.gaTracker = u;
    }

    public static void d(EntryRequestSelectFragment entryRequestSelectFragment, EntryRequestScreenStore entryRequestScreenStore) {
        entryRequestSelectFragment.sharedStore = entryRequestScreenStore;
    }
}
