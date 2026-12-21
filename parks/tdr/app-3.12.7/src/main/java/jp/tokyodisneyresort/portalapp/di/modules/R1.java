package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassCancelScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassCancelScreenModule_ProvideFastPassCancelScreenStoreWrapperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class R1 implements p022b7.d<FastPassCancelScreenStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O1 f37978a;

    public R1(O1 o10) {
        this.f37978a = o10;
    }

    public static R1 a(O1 o10) {
        return new R1(o10);
    }

    public static FastPassCancelScreenStoreWrapper c(O1 o10) {
        return (FastPassCancelScreenStoreWrapper) p022b7.g.e(o10.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FastPassCancelScreenStoreWrapper get() {
        return c(this.f37978a);
    }
}
