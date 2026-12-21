package jp.tokyodisneyresort.portalapp.di.modules;

import C8.BaseFastPassState;
import jp.tokyodisneyresort.portalapp.flux.stores.BaseFastPassStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApplicationModule_Companion_ProvideAsyncBaseFastPassDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3710f0 implements p022b7.d<p283v8.r<BaseFastPassState>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<BaseFastPassStoreWrapper> f38152a;

    public C3710f0(p139k7.b<BaseFastPassStoreWrapper> bVar) {
        this.f38152a = bVar;
    }

    public static C3710f0 a(p139k7.b<BaseFastPassStoreWrapper> bVar) {
        return new C3710f0(bVar);
    }

    public static p283v8.r<BaseFastPassState> c(BaseFastPassStoreWrapper baseFastPassStoreWrapper) {
        return (p283v8.r) p022b7.g.e(C3701e0.INSTANCE.a(baseFastPassStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<BaseFastPassState> get() {
        return c(this.f38152a.get());
    }
}
