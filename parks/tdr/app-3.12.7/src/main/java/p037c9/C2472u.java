package p037c9;

import C8.C0748g;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassCancelScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassCancelActivity;
import p283v8.r;
import p296w8.C5528i0;

/* JADX INFO: renamed from: c9.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassCancelActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C2472u {
    public static void a(FastPassCancelActivity fastPassCancelActivity, C5528i0 c5528i0) {
        fastPassCancelActivity.actionCreator = c5528i0;
    }

    public static void b(FastPassCancelActivity fastPassCancelActivity, r<C0748g> rVar) {
        fastPassCancelActivity.asyncDispatcher = rVar;
    }

    public static void c(FastPassCancelActivity fastPassCancelActivity, FastPassCancelScreenStoreWrapper fastPassCancelScreenStoreWrapper) {
        fastPassCancelActivity.storeWrapper = fastPassCancelScreenStoreWrapper;
    }
}
