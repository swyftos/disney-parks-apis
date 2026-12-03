package p008d9;

import D8.FastPassDetailScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassDetailScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.fastpass.FastPassDetailActivity;
import p066w8.q;
import p070x8.C1769i0;

/* JADX INFO: compiled from: FastPassDetailActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class O {
    public static void a(FastPassDetailActivity fastPassDetailActivity, C1769i0 c1769i0) {
        fastPassDetailActivity.actionCreator = c1769i0;
    }

    public static void b(FastPassDetailActivity fastPassDetailActivity, q<FastPassDetailScreen> qVar) {
        fastPassDetailActivity.asyncDispatcher = qVar;
    }

    public static void c(FastPassDetailActivity fastPassDetailActivity, FastPassDetailScreenStoreWrapper fastPassDetailScreenStoreWrapper) {
        fastPassDetailActivity.storeWrapper = fastPassDetailScreenStoreWrapper;
    }
}
