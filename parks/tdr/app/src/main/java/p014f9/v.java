package p014f9;

import D8.C0309k;
import jp.tokyodisneyresort.portalapp.flux.stores.FastPassInfoScreenStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.fastpassinfo.FastPassInfoActivity;
import p066w8.q;
import p070x8.C1834t0;

/* JADX INFO: compiled from: FastPassInfoActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class v {
    public static void a(FastPassInfoActivity fastPassInfoActivity, C1834t0 c1834t0) {
        fastPassInfoActivity.actionCreator = c1834t0;
    }

    public static void b(FastPassInfoActivity fastPassInfoActivity, q<C0309k> qVar) {
        fastPassInfoActivity.asyncDispatcher = qVar;
    }

    public static void c(FastPassInfoActivity fastPassInfoActivity, FastPassInfoScreenStoreWrapper fastPassInfoScreenStoreWrapper) {
        fastPassInfoActivity.storeWrapper = fastPassInfoScreenStoreWrapper;
    }
}
