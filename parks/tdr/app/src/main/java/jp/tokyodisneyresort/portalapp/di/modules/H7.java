package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.TpsWebViewScreenStore;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;

/* JADX INFO: compiled from: TpsWebViewScreenModule_ProvideTpsWebViewScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class H7 implements p015f7.d<TpsWebViewScreenStore> {
    private final F7 a;
    private final p042o7.b<TpsWebViewActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public H7(F7 f9, p042o7.b<TpsWebViewActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = f9;
        this.b = bVar;
        this.c = bVar2;
    }

    public static H7 a(F7 f9, p042o7.b<TpsWebViewActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new H7(f9, bVar, bVar2);
    }

    public static TpsWebViewScreenStore c(F7 f9, TpsWebViewActivity tpsWebViewActivity, androidx.lifecycle.K.b bVar) {
        return (TpsWebViewScreenStore) p015f7.g.e(f9.b(tpsWebViewActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TpsWebViewScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
