package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.GoodsBarcodeScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.main.buy.GoodsBarcodeScanActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GoodsBarcodeScanScreenModule_ProvideGoodsBarcodeScanScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1769o2 implements p015f7.d<GoodsBarcodeScanScreenStore> {
    private final C1751m2 a;
    private final p042o7.b<GoodsBarcodeScanActivity> b;
    private final p042o7.b<androidx.lifecycle.K.b> c;

    public C1769o2(C1751m2 c1751m2, p042o7.b<GoodsBarcodeScanActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        this.a = c1751m2;
        this.b = bVar;
        this.c = bVar2;
    }

    public static C1769o2 a(C1751m2 c1751m2, p042o7.b<GoodsBarcodeScanActivity> bVar, p042o7.b<androidx.lifecycle.K.b> bVar2) {
        return new C1769o2(c1751m2, bVar, bVar2);
    }

    public static GoodsBarcodeScanScreenStore c(C1751m2 c1751m2, GoodsBarcodeScanActivity goodsBarcodeScanActivity, androidx.lifecycle.K.b bVar) {
        return (GoodsBarcodeScanScreenStore) p015f7.g.e(c1751m2.a(goodsBarcodeScanActivity, bVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public GoodsBarcodeScanScreenStore get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
