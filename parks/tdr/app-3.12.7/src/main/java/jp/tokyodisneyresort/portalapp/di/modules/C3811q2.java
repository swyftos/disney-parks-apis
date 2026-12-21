package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.GoodsBarcodeScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.main.buy.GoodsBarcodeScanActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GoodsBarcodeScanScreenModule_ProvideGoodsBarcodeScanScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3811q2 implements p022b7.d<GoodsBarcodeScanScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3793o2 f38243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<GoodsBarcodeScanActivity> f38244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38245c;

    public C3811q2(C3793o2 c3793o2, p139k7.b<GoodsBarcodeScanActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38243a = c3793o2;
        this.f38244b = bVar;
        this.f38245c = bVar2;
    }

    public static C3811q2 a(C3793o2 c3793o2, p139k7.b<GoodsBarcodeScanActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C3811q2(c3793o2, bVar, bVar2);
    }

    public static GoodsBarcodeScanScreenStore c(C3793o2 c3793o2, GoodsBarcodeScanActivity goodsBarcodeScanActivity, androidx.lifecycle.K.b bVar) {
        return (GoodsBarcodeScanScreenStore) p022b7.g.e(c3793o2.a(goodsBarcodeScanActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public GoodsBarcodeScanScreenStore get() {
        return c(this.f38243a, this.f38244b.get(), this.f38245c.get());
    }
}
