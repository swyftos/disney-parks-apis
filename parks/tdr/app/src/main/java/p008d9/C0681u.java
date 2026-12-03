package p008d9;

import D8.C0305g;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassCancelScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassCancelActivity;
import p066w8.q;
import p070x8.C1723e0;

/* JADX INFO: renamed from: d9.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassCancelActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0681u {
    public static void a(FastPassCancelActivity fastPassCancelActivity, C1723e0 c1723e0) {
        fastPassCancelActivity.actionCreator = c1723e0;
    }

    public static void b(FastPassCancelActivity fastPassCancelActivity, q<C0305g> qVar) {
        fastPassCancelActivity.asyncDispatcher = qVar;
    }

    public static void c(FastPassCancelActivity fastPassCancelActivity, FastPassCancelScreenStoreWrapper fastPassCancelScreenStoreWrapper) {
        fastPassCancelActivity.storeWrapper = fastPassCancelScreenStoreWrapper;
    }
}
