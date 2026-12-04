package p011e9;

import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassFacilityDetailFragment;
import p066w8.d;
import p070x8.C1847v3;

/* JADX INFO: compiled from: StandbyPassFacilityDetailFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class U {
    public static void a(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment, C1847v3 c1847v3) {
        standbyPassFacilityDetailFragment.actionCreator = c1847v3;
    }

    public static void b(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment, d dVar) {
        standbyPassFacilityDetailFragment.dispatcher = dVar;
    }

    public static void c(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment, w7.U u) {
        standbyPassFacilityDetailFragment.gaTracker = u;
    }

    public static void d(StandbyPassFacilityDetailFragment standbyPassFacilityDetailFragment, RefactoredFastPassScreenStore refactoredFastPassScreenStore) {
        standbyPassFacilityDetailFragment.sharedStore = refactoredFastPassScreenStore;
    }
}
