package p011e9;

import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassTimeSelectFragment;
import p066w8.d;
import p070x8.C1847v3;
import w7.U;

/* JADX INFO: compiled from: StandbyPassTimeSelectFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class x0 {
    public static void a(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, C1847v3 c1847v3) {
        standbyPassTimeSelectFragment.activityActionCreator = c1847v3;
    }

    public static void b(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, RefactoredFastPassScreenStore refactoredFastPassScreenStore) {
        standbyPassTimeSelectFragment.activityStore = refactoredFastPassScreenStore;
    }

    public static void c(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, d dVar) {
        standbyPassTimeSelectFragment.dispatcher = dVar;
    }

    public static void d(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, U u) {
        standbyPassTimeSelectFragment.gaTracker = u;
    }
}
