package p024ia;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConfirmFragment;
import p066w8.d;
import p070x8.C1802o3;
import w7.U;

/* JADX INFO: compiled from: PremierAccessConfirmFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class N {
    public static void a(PremierAccessConfirmFragment premierAccessConfirmFragment, C1802o3 c1802o3) {
        premierAccessConfirmFragment.actionCreator = c1802o3;
    }

    public static void b(PremierAccessConfirmFragment premierAccessConfirmFragment, d dVar) {
        premierAccessConfirmFragment.dispatcher = dVar;
    }

    public static void c(PremierAccessConfirmFragment premierAccessConfirmFragment, U u) {
        premierAccessConfirmFragment.gaTracker = u;
    }

    public static void d(PremierAccessConfirmFragment premierAccessConfirmFragment, PremierAccessScreenStore premierAccessScreenStore) {
        premierAccessConfirmFragment.sharedStore = premierAccessScreenStore;
    }
}
