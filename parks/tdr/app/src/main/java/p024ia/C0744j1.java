package p024ia;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectChildSeatFragment;
import p066w8.d;
import p070x8.C1802o3;
import w7.U;

/* JADX INFO: renamed from: ia.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessSelectChildSeatFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0744j1 {
    public static void a(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment, C1802o3 c1802o3) {
        premierAccessSelectChildSeatFragment.actionCreator = c1802o3;
    }

    public static void b(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment, d dVar) {
        premierAccessSelectChildSeatFragment.dispatcher = dVar;
    }

    public static void c(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment, U u) {
        premierAccessSelectChildSeatFragment.gaTracker = u;
    }

    public static void d(PremierAccessSelectChildSeatFragment premierAccessSelectChildSeatFragment, PremierAccessScreenStore premierAccessScreenStore) {
        premierAccessSelectChildSeatFragment.sharedStore = premierAccessScreenStore;
    }
}
