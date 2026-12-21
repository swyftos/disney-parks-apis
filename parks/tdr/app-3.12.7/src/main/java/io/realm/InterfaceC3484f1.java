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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3484f1 {
    void Ac(W<ShowRestaurantReservationV2> w10);

    void C2(W<RestaurantReservationV2> w10);

    void Hg(W<NehopsHotelReservation> w10);

    void Ob(W<ShowReservationV2> w10);

    /* JADX INFO: renamed from: Of */
    W<HotelReservationV2> getHotels();

    /* JADX INFO: renamed from: S1 */
    W<GreetingReservationV2> getGreetings();

    void S5(W<TicketReservationV2> w10);

    void Sd(W<BbqReservationV2> w10);

    void Ui(W<ProgramReservationV2> w10);

    /* JADX INFO: renamed from: Vm */
    W<NehopsHotelReservation> getNehopsHotels();

    /* JADX INFO: renamed from: Ze */
    W<BbqReservationV2> getBbqs();

    void a7(W<GuideTourReservationV2> w10);

    void k2(W<GreetingReservationV2> w10);

    /* JADX INFO: renamed from: m6 */
    W<TicketReservationV2> getTickets();

    void ma(W<HotelReservationV2> w10);

    /* JADX INFO: renamed from: na */
    W<GuideTourReservationV2> getGuideTours();

    /* JADX INFO: renamed from: oa */
    W<ProgramReservationV2> getPrograms();

    /* JADX INFO: renamed from: r2 */
    W<RestaurantReservationV2> getRestaurants();

    /* JADX INFO: renamed from: ub */
    W<ShowRestaurantReservationV2> getShowRestaurants();

    /* JADX INFO: renamed from: zm */
    W<ShowReservationV2> getShows();
}
