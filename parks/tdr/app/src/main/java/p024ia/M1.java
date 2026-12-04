package p024ia;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTimeSelectFragment;
import p066w8.d;
import p070x8.C1802o3;
import w7.U;

/* JADX INFO: compiled from: PremierAccessTimeSelectFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class M1 {
    public static void a(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment, C1802o3 c1802o3) {
        premierAccessTimeSelectFragment.activityCreator = c1802o3;
    }

    public static void b(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment, PremierAccessScreenStore premierAccessScreenStore) {
        premierAccessTimeSelectFragment.activityStore = premierAccessScreenStore;
    }

    public static void c(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment, d dVar) {
        premierAccessTimeSelectFragment.dispatcher = dVar;
    }

    public static void d(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment, U u) {
        premierAccessTimeSelectFragment.gaTracker = u;
    }
}
