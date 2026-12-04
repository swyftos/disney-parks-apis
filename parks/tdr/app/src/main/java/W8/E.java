package W8;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestConfirmScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestConfirmFragment;

/* JADX INFO: compiled from: EntryRequestConfirmFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class E {
    public static void a(EntryRequestConfirmFragment entryRequestConfirmFragment, p070x8.H h) {
        entryRequestConfirmFragment.actionCreator = h;
    }

    public static void b(EntryRequestConfirmFragment entryRequestConfirmFragment, p066w8.d dVar) {
        entryRequestConfirmFragment.dispatcher = dVar;
    }

    public static void c(EntryRequestConfirmFragment entryRequestConfirmFragment, w7.U u) {
        entryRequestConfirmFragment.gaTracker = u;
    }

    public static void d(EntryRequestConfirmFragment entryRequestConfirmFragment, p070x8.P p) {
        entryRequestConfirmFragment.sharedActionCreator = p;
    }

    public static void e(EntryRequestConfirmFragment entryRequestConfirmFragment, EntryRequestScreenStore entryRequestScreenStore) {
        entryRequestConfirmFragment.sharedStore = entryRequestScreenStore;
    }

    public static void f(EntryRequestConfirmFragment entryRequestConfirmFragment, EntryRequestConfirmScreenStore entryRequestConfirmScreenStore) {
        entryRequestConfirmFragment.store = entryRequestConfirmScreenStore;
    }
}
