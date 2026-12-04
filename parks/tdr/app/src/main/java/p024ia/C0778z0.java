package p024ia;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessFacilitySelectFragment;
import p066w8.d;
import p070x8.C1802o3;
import w7.U;

/* JADX INFO: renamed from: ia.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessFacilitySelectFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0778z0 {
    public static void a(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, C1802o3 c1802o3) {
        premierAccessFacilitySelectFragment.actionCreator = c1802o3;
    }

    public static void b(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, d dVar) {
        premierAccessFacilitySelectFragment.dispatcher = dVar;
    }

    public static void c(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, U u) {
        premierAccessFacilitySelectFragment.gaTracker = u;
    }

    public static void d(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, PremierAccessScreenStore premierAccessScreenStore) {
        premierAccessFacilitySelectFragment.sharedStore = premierAccessScreenStore;
    }
}
