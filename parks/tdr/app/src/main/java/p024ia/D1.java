package p024ia;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTicketConfirmFragment;
import p066w8.d;
import p070x8.C1802o3;
import w7.U;

/* JADX INFO: compiled from: PremierAccessTicketConfirmFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class D1 {
    public static void a(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, C1802o3 c1802o3) {
        premierAccessTicketConfirmFragment.actionCreator = c1802o3;
    }

    public static void b(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, d dVar) {
        premierAccessTicketConfirmFragment.dispatcher = dVar;
    }

    public static void c(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, U u) {
        premierAccessTicketConfirmFragment.gaTracker = u;
    }

    public static void d(PremierAccessTicketConfirmFragment premierAccessTicketConfirmFragment, PremierAccessScreenStore premierAccessScreenStore) {
        premierAccessTicketConfirmFragment.sharedStore = premierAccessScreenStore;
    }
}
