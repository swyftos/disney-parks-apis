package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassCancelScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassCancelScreenModule_ProvideFastPassCancelScreenStoreWrapperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class P1 implements p015f7.d<FastPassCancelScreenStoreWrapper> {
    private final M1 a;

    public P1(M1 m1) {
        this.a = m1;
    }

    public static P1 a(M1 m1) {
        return new P1(m1);
    }

    public static FastPassCancelScreenStoreWrapper c(M1 m1) {
        return (FastPassCancelScreenStoreWrapper) p015f7.g.e(m1.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FastPassCancelScreenStoreWrapper get() {
        return c(this.a);
    }
}
