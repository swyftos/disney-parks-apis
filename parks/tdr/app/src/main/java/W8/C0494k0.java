package W8;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestPreConfirmScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestPreConfirmFragment;

/* JADX INFO: renamed from: W8.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestPreConfirmFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0494k0 {
    public static void a(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, p070x8.N n) {
        entryRequestPreConfirmFragment.actionCreator = n;
    }

    public static void b(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, p066w8.d dVar) {
        entryRequestPreConfirmFragment.dispatcher = dVar;
    }

    public static void c(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, w7.U u) {
        entryRequestPreConfirmFragment.gaTracker = u;
    }

    public static void d(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, EntryRequestScreenStore entryRequestScreenStore) {
        entryRequestPreConfirmFragment.sharedStore = entryRequestScreenStore;
    }

    public static void e(EntryRequestPreConfirmFragment entryRequestPreConfirmFragment, EntryRequestPreConfirmScreenStore entryRequestPreConfirmScreenStore) {
        entryRequestPreConfirmFragment.store = entryRequestPreConfirmScreenStore;
    }
}
