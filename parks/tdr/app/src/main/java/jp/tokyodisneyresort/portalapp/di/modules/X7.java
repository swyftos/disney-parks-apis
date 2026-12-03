package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.WinningEntryRequestDetailStoreWrapper;

/* JADX INFO: compiled from: WinningEntryRequestDetailModule_ProvideWinningEntryRequestDetailDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X7 implements p015f7.d<w8.q<D8.Q>> {
    private final V7 a;
    private final p042o7.b<WinningEntryRequestDetailStoreWrapper> b;

    public X7(V7 v9, p042o7.b<WinningEntryRequestDetailStoreWrapper> bVar) {
        this.a = v9;
        this.b = bVar;
    }

    public static X7 a(V7 v9, p042o7.b<WinningEntryRequestDetailStoreWrapper> bVar) {
        return new X7(v9, bVar);
    }

    public static w8.q<D8.Q> c(V7 v9, WinningEntryRequestDetailStoreWrapper winningEntryRequestDetailStoreWrapper) {
        return (w8.q) p015f7.g.e(v9.b(winningEntryRequestDetailStoreWrapper));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w8.q<D8.Q> get() {
        return c(this.a, this.b.get());
    }
}
