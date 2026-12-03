package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassInfoScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassInfoScreenModule_ProvideFastPassInfoScreenStoreWrapperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X1 implements p015f7.d<FastPassInfoScreenStoreWrapper> {
    private final U1 a;

    public X1(U1 u1) {
        this.a = u1;
    }

    public static X1 a(U1 u1) {
        return new X1(u1);
    }

    public static FastPassInfoScreenStoreWrapper c(U1 u1) {
        return (FastPassInfoScreenStoreWrapper) p015f7.g.e(u1.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FastPassInfoScreenStoreWrapper get() {
        return c(this.a);
    }
}
