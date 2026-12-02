package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;

/* JADX INFO: compiled from: Tvc2WebViewScreenModule_ProvideTvc2WebViewScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class M7 implements p015f7.d<Tvc2WebViewScreenStore> {
    private final J7 a;
    private final p042o7.b<Tvc2WebViewActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public M7(J7 j9, p042o7.b<Tvc2WebViewActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = j9;
        this.b = bVar;
        this.c = bVar2;
    }

    public static M7 a(J7 j9, p042o7.b<Tvc2WebViewActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new M7(j9, bVar, bVar2);
    }

    public static Tvc2WebViewScreenStore c(J7 j9, Tvc2WebViewActivity tvc2WebViewActivity, androidx.lifecycle.K.b bVar) {
        return (Tvc2WebViewScreenStore) p015f7.g.e(j9.c(tvc2WebViewActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tvc2WebViewScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
