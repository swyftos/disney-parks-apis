package p024ia;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessSelectAreaFragment;
import p066w8.d;
import p070x8.C1802o3;
import w7.U;

/* JADX INFO: renamed from: ia.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessSelectAreaFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0723c1 {
    public static void a(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, C1802o3 c1802o3) {
        premierAccessSelectAreaFragment.actionCreator = c1802o3;
    }

    public static void b(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, d dVar) {
        premierAccessSelectAreaFragment.dispatcher = dVar;
    }

    public static void c(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, U u) {
        premierAccessSelectAreaFragment.gaTracker = u;
    }

    public static void d(PremierAccessSelectAreaFragment premierAccessSelectAreaFragment, PremierAccessScreenStore premierAccessScreenStore) {
        premierAccessSelectAreaFragment.sharedStore = premierAccessScreenStore;
    }
}
