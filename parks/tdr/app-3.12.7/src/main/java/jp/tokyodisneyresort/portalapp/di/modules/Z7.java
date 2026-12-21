package jp.tokyodisneyresort.portalapp.di.modules;

import C8.WinningEntryRequestDetail;
import jp.tokyodisneyresort.portalapp.flux.stores.WinningEntryRequestDetailStoreWrapper;

/* JADX INFO: compiled from: WinningEntryRequestDetailModule_ProvideWinningEntryRequestDetailDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Z7 implements p022b7.d<p283v8.r<WinningEntryRequestDetail>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X7 f38093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<WinningEntryRequestDetailStoreWrapper> f38094b;

    public Z7(X7 x10, p139k7.b<WinningEntryRequestDetailStoreWrapper> bVar) {
        this.f38093a = x10;
        this.f38094b = bVar;
    }

    public static Z7 a(X7 x10, p139k7.b<WinningEntryRequestDetailStoreWrapper> bVar) {
        return new Z7(x10, bVar);
    }

    public static p283v8.r<WinningEntryRequestDetail> c(X7 x10, WinningEntryRequestDetailStoreWrapper winningEntryRequestDetailStoreWrapper) {
        return (p283v8.r) p022b7.g.e(x10.b(winningEntryRequestDetailStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<WinningEntryRequestDetail> get() {
        return c(this.f38093a, this.f38094b.get());
    }
}
