package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.DetailScreenStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DetailScreenModule_ProvideBaseDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3675b1 implements p022b7.d<DetailScreenStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y0 f38110a;

    public C3675b1(Y0 y10) {
        this.f38110a = y10;
    }

    public static C3675b1 a(Y0 y10) {
        return new C3675b1(y10);
    }

    public static DetailScreenStoreWrapper c(Y0 y10) {
        return (DetailScreenStoreWrapper) p022b7.g.e(y10.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DetailScreenStoreWrapper get() {
        return c(this.f38110a);
    }
}
