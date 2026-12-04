package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.WinningEntryRequestDetailStoreWrapper;

/* JADX INFO: compiled from: WinningEntryRequestDetailModule_ProvideWinningEntryRequestDetailStoreWrapperFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Y7 implements p015f7.d<WinningEntryRequestDetailStoreWrapper> {
    private final V7 a;

    public Y7(V7 v9) {
        this.a = v9;
    }

    public static Y7 a(V7 v9) {
        return new Y7(v9);
    }

    public static WinningEntryRequestDetailStoreWrapper c(V7 v9) {
        return (WinningEntryRequestDetailStoreWrapper) p015f7.g.e(v9.c());
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public WinningEntryRequestDetailStoreWrapper get() {
        return c(this.a);
    }
}
