package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassInfoScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassInfoScreenModule_ProvideFastPassInfoScreenStoreWrapperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Z1 implements p022b7.d<FastPassInfoScreenStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W1 f38081a;

    public Z1(W1 w10) {
        this.f38081a = w10;
    }

    public static Z1 a(W1 w10) {
        return new Z1(w10);
    }

    public static FastPassInfoScreenStoreWrapper c(W1 w10) {
        return (FastPassInfoScreenStoreWrapper) p022b7.g.e(w10.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FastPassInfoScreenStoreWrapper get() {
        return c(this.f38081a);
    }
}
