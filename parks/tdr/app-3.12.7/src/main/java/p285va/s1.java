package p285va;

import jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import p283v8.d;
import p296w8.C5574p4;

/* JADX INFO: compiled from: Tvc2WebViewActivity_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class s1 {
    public static void a(Tvc2WebViewActivity tvc2WebViewActivity, C5574p4 c5574p4) {
        tvc2WebViewActivity.actionCreator = c5574p4;
    }

    public static void b(Tvc2WebViewActivity tvc2WebViewActivity, d dVar) {
        tvc2WebViewActivity.dispatcher = dVar;
    }

    public static void c(Tvc2WebViewActivity tvc2WebViewActivity, Tvc2WebViewScreenStore tvc2WebViewScreenStore) {
        tvc2WebViewActivity.store = tvc2WebViewScreenStore;
    }
}
