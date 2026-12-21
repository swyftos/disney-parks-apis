package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.WinningEntryRequestDetailStoreWrapper;

/* JADX INFO: compiled from: WinningEntryRequestDetailModule_ProvideWinningEntryRequestDetailStoreWrapperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a8 implements p022b7.d<WinningEntryRequestDetailStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X7 f38107a;

    public a8(X7 x10) {
        this.f38107a = x10;
    }

    public static a8 a(X7 x10) {
        return new a8(x10);
    }

    public static WinningEntryRequestDetailStoreWrapper c(X7 x10) {
        return (WinningEntryRequestDetailStoreWrapper) p022b7.g.e(x10.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public WinningEntryRequestDetailStoreWrapper get() {
        return c(this.f38107a);
    }
}
