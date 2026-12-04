package W8;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestTicketSelectFragment;

/* JADX INFO: compiled from: EntryRequestTicketSelectFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class e1 {
    public static void a(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, p070x8.P p) {
        entryRequestTicketSelectFragment.actionCreator = p;
    }

    public static void b(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, p066w8.d dVar) {
        entryRequestTicketSelectFragment.dispatcher = dVar;
    }

    public static void c(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, w7.U u) {
        entryRequestTicketSelectFragment.gaTracker = u;
    }

    public static void d(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, LocationStoreWrapper locationStoreWrapper) {
        entryRequestTicketSelectFragment.locationStoreWrapper = locationStoreWrapper;
    }

    public static void e(EntryRequestTicketSelectFragment entryRequestTicketSelectFragment, EntryRequestScreenStore entryRequestScreenStore) {
        entryRequestTicketSelectFragment.sharedStore = entryRequestScreenStore;
    }
}
