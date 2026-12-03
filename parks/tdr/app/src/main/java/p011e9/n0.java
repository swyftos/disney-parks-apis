package p011e9;

import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassTicketConfirmFragment;
import p066w8.d;
import p070x8.C1847v3;
import w7.U;

/* JADX INFO: compiled from: StandbyPassTicketConfirmFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class n0 {
    public static void a(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, C1847v3 c1847v3) {
        standbyPassTicketConfirmFragment.actionCreator = c1847v3;
    }

    public static void b(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, d dVar) {
        standbyPassTicketConfirmFragment.dispatcher = dVar;
    }

    public static void c(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, U u) {
        standbyPassTicketConfirmFragment.gaTracker = u;
    }

    public static void d(StandbyPassTicketConfirmFragment standbyPassTicketConfirmFragment, RefactoredFastPassScreenStore refactoredFastPassScreenStore) {
        standbyPassTicketConfirmFragment.sharedStore = refactoredFastPassScreenStore;
    }
}
