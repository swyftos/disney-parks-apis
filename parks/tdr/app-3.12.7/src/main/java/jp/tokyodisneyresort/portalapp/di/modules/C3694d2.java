package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.FastPassNonStandardDetailScreenStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassNonStandardDetailModule_ProvideFastPassNonStandardDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3694d2 implements p022b7.d<FastPassNonStandardDetailScreenStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3667a2 f38135a;

    public C3694d2(C3667a2 c3667a2) {
        this.f38135a = c3667a2;
    }

    public static C3694d2 a(C3667a2 c3667a2) {
        return new C3694d2(c3667a2);
    }

    public static FastPassNonStandardDetailScreenStoreWrapper c(C3667a2 c3667a2) {
        return (FastPassNonStandardDetailScreenStoreWrapper) p022b7.g.e(c3667a2.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FastPassNonStandardDetailScreenStoreWrapper get() {
        return c(this.f38135a);
    }
}
