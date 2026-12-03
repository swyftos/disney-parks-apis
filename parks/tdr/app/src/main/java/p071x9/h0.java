package p071x9;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderScreenStore;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity;
import p066w8.d;
import p070x8.P1;

/* JADX INFO: compiled from: MobileOrderWebViewActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class h0 {
    public static void a(MobileOrderWebViewActivity mobileOrderWebViewActivity, P1 p1) {
        mobileOrderWebViewActivity.actionCreator = p1;
    }

    public static void b(MobileOrderWebViewActivity mobileOrderWebViewActivity, d dVar) {
        mobileOrderWebViewActivity.dispatcher = dVar;
    }

    public static void c(MobileOrderWebViewActivity mobileOrderWebViewActivity, MobileOrderScreenStore mobileOrderScreenStore) {
        mobileOrderWebViewActivity.sharedStore = mobileOrderScreenStore;
    }
}
