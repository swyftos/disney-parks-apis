package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.GuideTourReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelReservation;
import jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShowRestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketReservationV2;

/* JADX INFO: renamed from: io.realm.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1509f1 {
    void C2(W<RestaurantReservationV2> w);

    void Db(W<ShowReservationV2> w);

    void Ed(W<BbqReservationV2> w);

    /* JADX INFO: renamed from: Je */
    W<BbqReservationV2> getBbqs();

    /* JADX INFO: renamed from: Q1 */
    W<GreetingReservationV2> getGreetings();

    void S5(W<TicketReservationV2> w);

    /* JADX INFO: renamed from: Wl */
    W<ShowReservationV2> getShows();

    void a7(W<GuideTourReservationV2> w);

    void fa(W<HotelReservationV2> w);

    /* JADX INFO: renamed from: ga */
    W<GuideTourReservationV2> getGuideTours();

    /* JADX INFO: renamed from: ha */
    W<ProgramReservationV2> getPrograms();

    void k2(W<GreetingReservationV2> w);

    /* JADX INFO: renamed from: kb */
    W<ShowRestaurantReservationV2> getShowRestaurants();

    /* JADX INFO: renamed from: m6 */
    W<TicketReservationV2> getTickets();

    void oc(W<ShowRestaurantReservationV2> w);

    void pg(W<NehopsHotelReservation> w);

    /* JADX INFO: renamed from: r2 */
    W<RestaurantReservationV2> getRestaurants();

    /* JADX INFO: renamed from: rm */
    W<NehopsHotelReservation> getNehopsHotels();

    void wi(W<ProgramReservationV2> w);

    /* JADX INFO: renamed from: xf */
    W<HotelReservationV2> getHotels();
}
