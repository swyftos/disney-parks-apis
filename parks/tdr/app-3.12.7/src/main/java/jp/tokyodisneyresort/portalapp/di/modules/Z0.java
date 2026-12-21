package jp.tokyodisneyresort.portalapp.di.modules;

import C8.DetailScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.DetailScreenStoreWrapper;

/* JADX INFO: compiled from: DetailScreenModule_ProvideAsyncBaseDetailScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Z0 implements p022b7.d<p283v8.r<DetailScreen>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y0 f38079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<DetailScreenStoreWrapper> f38080b;

    public Z0(Y0 y10, p139k7.b<DetailScreenStoreWrapper> bVar) {
        this.f38079a = y10;
        this.f38080b = bVar;
    }

    public static Z0 a(Y0 y10, p139k7.b<DetailScreenStoreWrapper> bVar) {
        return new Z0(y10, bVar);
    }

    public static p283v8.r<DetailScreen> c(Y0 y10, DetailScreenStoreWrapper detailScreenStoreWrapper) {
        return (p283v8.r) p022b7.g.e(y10.a(detailScreenStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<DetailScreen> get() {
        return c(this.f38079a, this.f38080b.get());
    }
}
