package p027ja;

import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassFacilityDetailFragment;
import p066w8.d;
import p070x8.C1823q3;
import w7.U;

/* JADX INFO: compiled from: PriorityPassFacilityDetailFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class O {
    public static void a(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment, C1823q3 c1823q3) {
        priorityPassFacilityDetailFragment.actionCreator = c1823q3;
    }

    public static void b(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment, d dVar) {
        priorityPassFacilityDetailFragment.dispatcher = dVar;
    }

    public static void c(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment, U u) {
        priorityPassFacilityDetailFragment.gaTracker = u;
    }

    public static void d(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment, PriorityPassScreenStore priorityPassScreenStore) {
        priorityPassFacilityDetailFragment.sharedStore = priorityPassScreenStore;
    }
}
