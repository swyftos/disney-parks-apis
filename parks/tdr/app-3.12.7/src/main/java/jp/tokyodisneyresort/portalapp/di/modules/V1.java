package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassDetailScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassDetailScreenModule_ProvideFastpassDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class V1 implements p022b7.d<FastPassDetailScreenStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S1 f38028a;

    public V1(S1 s10) {
        this.f38028a = s10;
    }

    public static V1 a(S1 s10) {
        return new V1(s10);
    }

    public static FastPassDetailScreenStoreWrapper c(S1 s10) {
        return (FastPassDetailScreenStoreWrapper) p022b7.g.e(s10.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FastPassDetailScreenStoreWrapper get() {
        return c(this.f38028a);
    }
}
