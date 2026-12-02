package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.MobileOrderScreenStore;
import jp.tokyodisneyresort.portalapp.ui.mobileorder.MobileOrderWebViewActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderModule_ProvideMobileOrderScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1698g3 implements p015f7.d<MobileOrderScreenStore> {
    private final C1680e3 a;
    private final p042o7.b<MobileOrderWebViewActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1698g3(C1680e3 c1680e3, p042o7.b<MobileOrderWebViewActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1680e3;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1698g3 a(C1680e3 c1680e3, p042o7.b<MobileOrderWebViewActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1698g3(c1680e3, bVar, bVar2);
    }

    public static MobileOrderScreenStore c(C1680e3 c1680e3, MobileOrderWebViewActivity mobileOrderWebViewActivity, androidx.lifecycle.K.b bVar) {
        return (MobileOrderScreenStore) p015f7.g.e(c1680e3.b(mobileOrderWebViewActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
