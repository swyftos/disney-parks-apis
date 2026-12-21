package jp.tokyodisneyresort.portalapp.ui.reservationdetails;

import C8.ReservationScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.ReservationStoreWrapper;
import p243s7.U;
import p296w8.Z3;

/* JADX INFO: compiled from: CommonReservationView_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class g {
    public static void a(f fVar, U u10) {
        fVar.gaTracker = u10;
    }

    public static void b(f fVar, Z3 z10) {
        fVar.reservationActionCreator = z10;
    }

    public static void c(f fVar, p283v8.r<ReservationScreen> rVar) {
        fVar.reservationDispatcher = rVar;
    }

    public static void d(f fVar, ReservationStoreWrapper reservationStoreWrapper) {
        fVar.reservationStoreWrapper = reservationStoreWrapper;
    }
}
