package p008d9;

import D8.FastPassNonStandardDetailScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassNonStandardDetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassNonStandardDetailActivity;
import p066w8.q;
import p070x8.C1854x0;

/* JADX INFO: compiled from: FastPassNonStandardDetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class h0 {
    public static void a(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, C1854x0 c1854x0) {
        fastPassNonStandardDetailActivity.actionCreator = c1854x0;
    }

    public static void b(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, q<FastPassNonStandardDetailScreen> qVar) {
        fastPassNonStandardDetailActivity.asyncDispatcher = qVar;
    }

    public static void c(FastPassNonStandardDetailActivity fastPassNonStandardDetailActivity, FastPassNonStandardDetailScreenStoreWrapper fastPassNonStandardDetailScreenStoreWrapper) {
        fastPassNonStandardDetailActivity.storeWrapper = fastPassNonStandardDetailScreenStoreWrapper;
    }
}
