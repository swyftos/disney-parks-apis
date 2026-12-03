package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassDetailScreenStoreWrapper;

/* JADX INFO: compiled from: FastPassDetailScreenModule_ProvideFastpassDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class T1 implements p015f7.d<FastPassDetailScreenStoreWrapper> {
    private final Q1 a;

    public T1(Q1 q1) {
        this.a = q1;
    }

    public static T1 a(Q1 q1) {
        return new T1(q1);
    }

    public static FastPassDetailScreenStoreWrapper c(Q1 q1) {
        return (FastPassDetailScreenStoreWrapper) p015f7.g.e(q1.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FastPassDetailScreenStoreWrapper get() {
        return c(this.a);
    }
}
