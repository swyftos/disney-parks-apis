package p115i9;

import jp.tokyodisneyresort.portalapp.flux.stores.FutureMultiAssignScreenStore;
import jp.tokyodisneyresort.portalapp.ui.futuremulti.FutureMultiAssignActivity;
import p283v8.d;
import p296w8.K0;

/* JADX INFO: compiled from: FutureMultiAssignActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class j {
    public static void a(FutureMultiAssignActivity futureMultiAssignActivity, K0 k10) {
        futureMultiAssignActivity.actionCreator = k10;
    }

    public static void b(FutureMultiAssignActivity futureMultiAssignActivity, d dVar) {
        futureMultiAssignActivity.dispatcher = dVar;
    }

    public static void c(FutureMultiAssignActivity futureMultiAssignActivity, FutureMultiAssignScreenStore futureMultiAssignScreenStore) {
        futureMultiAssignActivity.sharedStore = futureMultiAssignScreenStore;
    }
}
