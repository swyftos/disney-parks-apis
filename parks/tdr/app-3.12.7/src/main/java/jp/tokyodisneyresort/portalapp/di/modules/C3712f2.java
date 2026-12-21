package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FunderfulQRScanScreenStore;
import jp.tokyodisneyresort.portalapp.ui.funderful.FunderfulQRScanActivity;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunderfulQRScanScreenModule_ProvideFunderfulQRScanScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3712f2 implements p022b7.d<FunderfulQRScanScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3703e2 f38155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<FunderfulQRScanActivity> f38156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38157c;

    public C3712f2(C3703e2 c3703e2, p139k7.b<FunderfulQRScanActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38155a = c3703e2;
        this.f38156b = bVar;
        this.f38157c = bVar2;
    }

    public static C3712f2 a(C3703e2 c3703e2, p139k7.b<FunderfulQRScanActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new C3712f2(c3703e2, bVar, bVar2);
    }

    public static FunderfulQRScanScreenStore c(C3703e2 c3703e2, FunderfulQRScanActivity funderfulQRScanActivity, androidx.lifecycle.K.b bVar) {
        return (FunderfulQRScanScreenStore) p022b7.g.e(c3703e2.a(funderfulQRScanActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FunderfulQRScanScreenStore get() {
        return c(this.f38155a, this.f38156b.get(), this.f38157c.get());
    }
}
