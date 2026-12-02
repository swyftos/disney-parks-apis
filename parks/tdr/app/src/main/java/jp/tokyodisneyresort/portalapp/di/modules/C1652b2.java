package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassNonStandardDetailScreenStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassNonStandardDetailModule_ProvideFastPassNonStandardDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1652b2 implements p015f7.d<FastPassNonStandardDetailScreenStoreWrapper> {
    private final Y1 a;

    public C1652b2(Y1 y1) {
        this.a = y1;
    }

    public static C1652b2 a(Y1 y1) {
        return new C1652b2(y1);
    }

    public static FastPassNonStandardDetailScreenStoreWrapper c(Y1 y1) {
        return (FastPassNonStandardDetailScreenStoreWrapper) p015f7.g.e(y1.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FastPassNonStandardDetailScreenStoreWrapper get() {
        return c(this.a);
    }
}
