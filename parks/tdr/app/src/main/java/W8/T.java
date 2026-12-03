package W8;

import jp.tokyodisneyresort.portalapp.flux.stores.EntryRequestScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestDetailFragment;

/* JADX INFO: compiled from: EntryRequestDetailFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class T {
    public static void a(EntryRequestDetailFragment entryRequestDetailFragment, p070x8.P p) {
        entryRequestDetailFragment.actionCreator = p;
    }

    public static void b(EntryRequestDetailFragment entryRequestDetailFragment, p066w8.d dVar) {
        entryRequestDetailFragment.dispatcher = dVar;
    }

    public static void c(EntryRequestDetailFragment entryRequestDetailFragment, w7.U u) {
        entryRequestDetailFragment.gaTracker = u;
    }

    public static void d(EntryRequestDetailFragment entryRequestDetailFragment, LocationStoreWrapper locationStoreWrapper) {
        entryRequestDetailFragment.locationStoreWrapper = locationStoreWrapper;
    }

    public static void e(EntryRequestDetailFragment entryRequestDetailFragment, EntryRequestScreenStore entryRequestScreenStore) {
        entryRequestDetailFragment.sharedStore = entryRequestScreenStore;
    }
}
