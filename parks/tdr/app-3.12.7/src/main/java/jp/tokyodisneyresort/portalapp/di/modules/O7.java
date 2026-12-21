package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.Tvc2WebViewScreenStore;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;

/* JADX INFO: compiled from: Tvc2WebViewScreenModule_ProvideTvc2WebViewScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class O7 implements p022b7.d<Tvc2WebViewScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7 f37954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Tvc2WebViewActivity> f37955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f37956c;

    public O7(L7 l10, p139k7.b<Tvc2WebViewActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f37954a = l10;
        this.f37955b = bVar;
        this.f37956c = bVar2;
    }

    public static O7 a(L7 l10, p139k7.b<Tvc2WebViewActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new O7(l10, bVar, bVar2);
    }

    public static Tvc2WebViewScreenStore c(L7 l10, Tvc2WebViewActivity tvc2WebViewActivity, androidx.lifecycle.K.b bVar) {
        return (Tvc2WebViewScreenStore) p022b7.g.e(l10.c(tvc2WebViewActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tvc2WebViewScreenStore get() {
        return c(this.f37954a, this.f37955b.get(), this.f37956c.get());
    }
}
