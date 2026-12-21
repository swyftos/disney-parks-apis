package jp.tokyodisneyresort.portalapp.di.modules;

import jp.tokyodisneyresort.portalapp.flux.stores.ReservationStoreWrapper;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.di.modules.w6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReservationDetailScreenModule_ProvideReservationDetailScreenStoreFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3868w6 implements p022b7.d<ReservationStoreWrapper> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3841t6 f38347a;

    public C3868w6(C3841t6 c3841t6) {
        this.f38347a = c3841t6;
    }

    public static C3868w6 a(C3841t6 c3841t6) {
        return new C3868w6(c3841t6);
    }

    public static ReservationStoreWrapper c(C3841t6 c3841t6) {
        return (ReservationStoreWrapper) p022b7.g.e(c3841t6.c());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ReservationStoreWrapper get() {
        return c(this.f38347a);
    }
}
