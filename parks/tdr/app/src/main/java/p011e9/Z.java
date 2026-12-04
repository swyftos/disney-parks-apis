package p011e9;

import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassFacilitySelectFragment;
import p066w8.d;
import p070x8.C1847v3;
import w7.U;

/* JADX INFO: compiled from: StandbyPassFacilitySelectFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class Z {
    public static void a(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment, C1847v3 c1847v3) {
        standbyPassFacilitySelectFragment.actionCreator = c1847v3;
    }

    public static void b(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment, d dVar) {
        standbyPassFacilitySelectFragment.dispatcher = dVar;
    }

    public static void c(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment, U u) {
        standbyPassFacilitySelectFragment.gaTracker = u;
    }

    public static void d(StandbyPassFacilitySelectFragment standbyPassFacilitySelectFragment, RefactoredFastPassScreenStore refactoredFastPassScreenStore) {
        standbyPassFacilitySelectFragment.sharedStore = refactoredFastPassScreenStore;
    }
}
