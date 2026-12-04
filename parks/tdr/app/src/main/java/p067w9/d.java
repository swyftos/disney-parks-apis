package p067w9;

import jp.tokyodisneyresort.portalapp.flux.stores.MainScreenStore;
import p070x8.G1;

/* JADX INFO: compiled from: TutorialFragment_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class d {
    public static void a(c cVar, p066w8.d dVar) {
        cVar.dispatcher = dVar;
    }

    public static void b(c cVar, G1 g1) {
        cVar.sharedActionCreator = g1;
    }

    public static void c(c cVar, MainScreenStore mainScreenStore) {
        cVar.sharedStore = mainScreenStore;
    }
}
