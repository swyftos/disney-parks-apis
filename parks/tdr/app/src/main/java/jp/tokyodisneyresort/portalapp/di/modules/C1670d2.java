package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FunderfulQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunderfulQRScanScreenModule_ProvideFunderfulQRScanScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1670d2 implements p015f7.d<FunderfulQRScanScreenStore> {
    private final C1661c2 a;
    private final p042o7.b<FunderfulQRScanActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1670d2(C1661c2 c1661c2, p042o7.b<FunderfulQRScanActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1661c2;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1670d2 a(C1661c2 c1661c2, p042o7.b<FunderfulQRScanActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1670d2(c1661c2, bVar, bVar2);
    }

    public static FunderfulQRScanScreenStore c(C1661c2 c1661c2, FunderfulQRScanActivity funderfulQRScanActivity, androidx.lifecycle.K.b bVar) {
        return (FunderfulQRScanScreenStore) p015f7.g.e(c1661c2.a(funderfulQRScanActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FunderfulQRScanScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
