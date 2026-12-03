package p027ja;

import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassFacilitySelectFragment;
import p066w8.d;
import p070x8.C1823q3;
import w7.U;

/* JADX INFO: compiled from: PriorityPassFacilitySelectFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class W {
    public static void a(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, C1823q3 c1823q3) {
        priorityPassFacilitySelectFragment.actionCreator = c1823q3;
    }

    public static void b(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, d dVar) {
        priorityPassFacilitySelectFragment.dispatcher = dVar;
    }

    public static void c(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, U u) {
        priorityPassFacilitySelectFragment.gaTracker = u;
    }

    public static void d(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, LocationStoreWrapper locationStoreWrapper) {
        priorityPassFacilitySelectFragment.locationStoreWrapper = locationStoreWrapper;
    }

    public static void e(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, PriorityPassScreenStore priorityPassScreenStore) {
        priorityPassFacilitySelectFragment.sharedStore = priorityPassScreenStore;
    }
}
