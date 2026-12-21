package jp.tokyodisneyresort.portalapp.di.modules;

import C8.ReservationScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.ReservationStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.u6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReservationDetailScreenModule_ProvideAsyncReservationDetailScreenDispatcherFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3850u6 implements p022b7.d<p283v8.r<ReservationScreen>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3841t6 f38320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<ReservationStoreWrapper> f38321b;

    public C3850u6(C3841t6 c3841t6, p139k7.b<ReservationStoreWrapper> bVar) {
        this.f38320a = c3841t6;
        this.f38321b = bVar;
    }

    public static C3850u6 a(C3841t6 c3841t6, p139k7.b<ReservationStoreWrapper> bVar) {
        return new C3850u6(c3841t6, bVar);
    }

    public static p283v8.r<ReservationScreen> c(C3841t6 c3841t6, ReservationStoreWrapper reservationStoreWrapper) {
        return (p283v8.r) p022b7.g.e(c3841t6.a(reservationStoreWrapper));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p283v8.r<ReservationScreen> get() {
        return c(this.f38320a, this.f38321b.get());
    }
}
