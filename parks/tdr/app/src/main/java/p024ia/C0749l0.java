package p024ia;

import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessFacilityDetailFragment;
import p066w8.d;
import p070x8.C1802o3;

/* JADX INFO: renamed from: ia.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PremierAccessFacilityDetailFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0749l0 {
    public static void a(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, C1802o3 c1802o3) {
        premierAccessFacilityDetailFragment.actionCreator = c1802o3;
    }

    public static void b(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, d dVar) {
        premierAccessFacilityDetailFragment.dispatcher = dVar;
    }

    public static void c(PremierAccessFacilityDetailFragment premierAccessFacilityDetailFragment, PremierAccessScreenStore premierAccessScreenStore) {
        premierAccessFacilityDetailFragment.sharedStore = premierAccessScreenStore;
    }
}
