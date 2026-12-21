package p037c9;

import C8.FastPassNonStandardDetailScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassNonStandardDetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassNonStandardDetailActivity;
import p283v8.r;
import p296w8.B0;

/* JADX INFO: compiled from: FastPassNonStandardDetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class h0 {
    public static void a(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, B0 b10) {
        fastPassNonStandardDetailActivity.actionCreator = b10;
    }

    public static void b(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, r<FastPassNonStandardDetailScreen> rVar) {
        fastPassNonStandardDetailActivity.asyncDispatcher = rVar;
    }

    public static void c(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, FastPassNonStandardDetailScreenStoreWrapper fastPassNonStandardDetailScreenStoreWrapper) {
        fastPassNonStandardDetailActivity.storeWrapper = fastPassNonStandardDetailScreenStoreWrapper;
    }
}
