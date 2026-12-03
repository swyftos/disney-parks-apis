package p024ia;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectDurationFragment;
import p066w8.d;
import p070x8.C1802o3;
import w7.U;

/* JADX INFO: compiled from: PremierAccessSelectDurationFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class o1 {
    public static void a(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment, C1802o3 c1802o3) {
        premierAccessSelectDurationFragment.actionCreator = c1802o3;
    }

    public static void b(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment, d dVar) {
        premierAccessSelectDurationFragment.dispatcher = dVar;
    }

    public static void c(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment, U u) {
        premierAccessSelectDurationFragment.gaTracker = u;
    }

    public static void d(PremierAccessSelectDurationFragment premierAccessSelectDurationFragment, PremierAccessScreenStore premierAccessScreenStore) {
        premierAccessSelectDurationFragment.sharedStore = premierAccessScreenStore;
    }
}
