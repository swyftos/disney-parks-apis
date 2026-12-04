package jp.tokyodisneyresort.portalapp.ui.reservationdetails;

import D8.ReservationScreen;
import jp.tokyodisneyresort.portalapp.flux.stores.ReservationStoreWrapper;
import p070x8.C1867z3;
import w7.U;

/* JADX INFO: compiled from: CommonReservationView_MembersInjector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class g {
    public static void a(f fVar, U u) {
        fVar.gaTracker = u;
    }

    public static void b(f fVar, C1867z3 c1867z3) {
        fVar.reservationActionCreator = c1867z3;
    }

    public static void c(f fVar, p066w8.q<ReservationScreen> qVar) {
        fVar.reservationDispatcher = qVar;
    }

    public static void d(f fVar, ReservationStoreWrapper reservationStoreWrapper) {
        fVar.reservationStoreWrapper = reservationStoreWrapper;
    }
}
