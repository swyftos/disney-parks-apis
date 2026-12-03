package W8;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestTicketConfirmFragment;

/* JADX INFO: compiled from: EntryRequestTicketConfirmFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class M0 {
    public static void a(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, p070x8.P p) {
        entryRequestTicketConfirmFragment.actionCreator = p;
    }

    public static void b(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, p066w8.d dVar) {
        entryRequestTicketConfirmFragment.dispatcher = dVar;
    }

    public static void c(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, w7.U u) {
        entryRequestTicketConfirmFragment.gaTracker = u;
    }

    public static void d(EntryRequestTicketConfirmFragment entryRequestTicketConfirmFragment, EntryRequestScreenStore entryRequestScreenStore) {
        entryRequestTicketConfirmFragment.sharedStore = entryRequestScreenStore;
    }
}
