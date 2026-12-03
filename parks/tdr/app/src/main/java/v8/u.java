package V8;

import jp.tokyodisneyresort.portalapp.flux.stores.FacilityDetailCommonScreenStore;
import p070x8.W;

/* JADX INFO: compiled from: FacilityDetailFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class u {
    public static void a(t tVar, p066w8.d dVar) {
        tVar.dispatcher = dVar;
    }

    public static void b(t tVar, W w) {
        tVar.sharedActionCreator = w;
    }

    public static void c(t tVar, FacilityDetailCommonScreenStore facilityDetailCommonScreenStore) {
        tVar.sharedStore = facilityDetailCommonScreenStore;
    }
}
