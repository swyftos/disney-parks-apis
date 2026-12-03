package p026j9;

import jp.tokyodisneyresort.portalapp.flux.stores.FutureMultiAssignScreenStore;
import jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity;
import p066w8.d;
import p070x8.G0;

/* JADX INFO: compiled from: FutureMultiAssignActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class j {
    public static void a(FutureMultiAssignActivity futureMultiAssignActivity, G0 g0) {
        futureMultiAssignActivity.actionCreator = g0;
    }

    public static void b(FutureMultiAssignActivity futureMultiAssignActivity, d dVar) {
        futureMultiAssignActivity.dispatcher = dVar;
    }

    public static void c(FutureMultiAssignActivity futureMultiAssignActivity, FutureMultiAssignScreenStore futureMultiAssignScreenStore) {
        futureMultiAssignActivity.sharedStore = futureMultiAssignScreenStore;
    }
}
