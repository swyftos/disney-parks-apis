package p068wa;

import jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import p066w8.d;
import p070x8.O3;

/* JADX INFO: compiled from: Tvc2WebViewActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class s1 {
    public static void a(Tvc2WebViewActivity tvc2WebViewActivity, O3 o3) {
        tvc2WebViewActivity.actionCreator = o3;
    }

    public static void b(Tvc2WebViewActivity tvc2WebViewActivity, d dVar) {
        tvc2WebViewActivity.dispatcher = dVar;
    }

    public static void c(Tvc2WebViewActivity tvc2WebViewActivity, Tvc2WebViewScreenStore tvc2WebViewScreenStore) {
        tvc2WebViewActivity.store = tvc2WebViewScreenStore;
    }
}
