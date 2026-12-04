package p024ia;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConflictFragment;
import p066w8.d;
import p070x8.C1802o3;
import w7.U;

/* JADX INFO: compiled from: PremierAccessConflictFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class X {
    public static void a(PremierAccessConflictFragment premierAccessConflictFragment, C1802o3 c1802o3) {
        premierAccessConflictFragment.actionCreator = c1802o3;
    }

    public static void b(PremierAccessConflictFragment premierAccessConflictFragment, d dVar) {
        premierAccessConflictFragment.dispatcher = dVar;
    }

    public static void c(PremierAccessConflictFragment premierAccessConflictFragment, U u) {
        premierAccessConflictFragment.gaTracker = u;
    }

    public static void d(PremierAccessConflictFragment premierAccessConflictFragment, PremierAccessScreenStore premierAccessScreenStore) {
        premierAccessConflictFragment.sharedStore = premierAccessScreenStore;
    }
}
