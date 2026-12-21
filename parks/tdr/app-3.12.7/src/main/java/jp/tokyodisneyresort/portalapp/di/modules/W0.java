package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.DetailMapScreenStore;
import jp.tokyodisneyresort.portalapp.ui.details.map.DetailMapActivity;

/* JADX INFO: compiled from: DetailMapScreenModule_ProvideDetailMapScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class W0 implements p022b7.d<DetailMapScreenStore> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U0 f38041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<DetailMapActivity> f38042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<androidx.lifecycle.K.b> f38043c;

    public W0(U0 u10, p139k7.b<DetailMapActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        this.f38041a = u10;
        this.f38042b = bVar;
        this.f38043c = bVar2;
    }

    public static W0 a(U0 u10, p139k7.b<DetailMapActivity> bVar, p139k7.b<androidx.lifecycle.K.b> bVar2) {
        return new W0(u10, bVar, bVar2);
    }

    public static DetailMapScreenStore c(U0 u10, DetailMapActivity detailMapActivity, androidx.lifecycle.K.b bVar) {
        return (DetailMapScreenStore) p022b7.g.e(u10.b(detailMapActivity, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DetailMapScreenStore get() {
        return c(this.f38041a, this.f38042b.get(), this.f38043c.get());
    }
}
