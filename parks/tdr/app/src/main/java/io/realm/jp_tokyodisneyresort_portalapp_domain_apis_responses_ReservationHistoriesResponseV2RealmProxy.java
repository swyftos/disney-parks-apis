package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy extends ReservationHistoriesResponseV2 implements io.realm.internal.o, InterfaceC1509f1 {
    private static final OsObjectSchemaInfo w = nn();
    private a k;
    private J<ReservationHistoriesResponseV2> l;
    private W<RestaurantReservationV2> m;
    private W<ShowRestaurantReservationV2> n;
    private W<HotelReservationV2> o;
    private W<NehopsHotelReservation> p;
    private W<TicketReservationV2> q;
    private W<GuideTourReservationV2> r;
    private W<BbqReservationV2> s;
    private W<ShowReservationV2> t;
    private W<GreetingReservationV2> u;
    private W<ProgramReservationV2> v;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;
        long m;
        long n;

        a(OsSchemaInfo osSchemaInfo) {
            super(10);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ReservationHistoriesResponseV2");
            this.e = a("restaurants", "restaurants", osObjectSchemaInfoB);
            this.f = a("showRestaurants", "showRestaurants", osObjectSchemaInfoB);
            this.g = a("hotels", "hotels", osObjectSchemaInfoB);
            this.h = a("nehopsHotels", "nehopsHotels", osObjectSchemaInfoB);
            this.i = a("tickets", "tickets", osObjectSchemaInfoB);
            this.j = a("guideTours", "guideTours", osObjectSchemaInfoB);
            this.k = a("bbqs", "bbqs", osObjectSchemaInfoB);
            this.l = a("shows", "shows", osObjectSchemaInfoB);
            this.m = a("greetings", "greetings", osObjectSchemaInfoB);
            this.n = a("programs", "programs", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
            aVar2.i = aVar.i;
            aVar2.j = aVar.j;
            aVar2.k = aVar.k;
            aVar2.l = aVar.l;
            aVar2.m = aVar.m;
            aVar2.n = aVar.n;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy() {
        this.l.k();
    }

    public static ReservationHistoriesResponseV2 jn(M m, a aVar, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(reservationHistoriesResponseV2);
        if (oVar != null) {
            return (ReservationHistoriesResponseV2) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn = tn(m, new OsObjectBuilder(m.n1(ReservationHistoriesResponseV2.class), set).o1());
        map.put(reservationHistoriesResponseV2, jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn);
        W<RestaurantReservationV2> restaurants = reservationHistoriesResponseV2.getRestaurants();
        if (restaurants != null) {
            W<RestaurantReservationV2> restaurants2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn.getRestaurants();
            restaurants2.clear();
            for (int i = 0; i < restaurants.size(); i++) {
                RestaurantReservationV2 restaurantReservationV2 = restaurants.get(i);
                RestaurantReservationV2 restaurantReservationV3 = (RestaurantReservationV2) map.get(restaurantReservationV2);
                if (restaurantReservationV3 != null) {
                    restaurants2.add(restaurantReservationV3);
                } else {
                    restaurants2.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.sn(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.a) m.Y().h(RestaurantReservationV2.class), restaurantReservationV2, z, map, set));
                }
            }
        }
        W<ShowRestaurantReservationV2> showRestaurants = reservationHistoriesResponseV2.getShowRestaurants();
        if (showRestaurants != null) {
            W<ShowRestaurantReservationV2> showRestaurants2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn.getShowRestaurants();
            showRestaurants2.clear();
            for (int i2 = 0; i2 < showRestaurants.size(); i2++) {
                ShowRestaurantReservationV2 showRestaurantReservationV2 = showRestaurants.get(i2);
                ShowRestaurantReservationV2 showRestaurantReservationV3 = (ShowRestaurantReservationV2) map.get(showRestaurantReservationV2);
                if (showRestaurantReservationV3 != null) {
                    showRestaurants2.add(showRestaurantReservationV3);
                } else {
                    showRestaurants2.add(jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.tn(m, (jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.a) m.Y().h(ShowRestaurantReservationV2.class), showRestaurantReservationV2, z, map, set));
                }
            }
        }
        W<HotelReservationV2> hotels = reservationHistoriesResponseV2.getHotels();
        if (hotels != null) {
            W<HotelReservationV2> hotels2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn.getHotels();
            hotels2.clear();
            for (int i3 = 0; i3 < hotels.size(); i3++) {
                HotelReservationV2 hotelReservationV2 = hotels.get(i3);
                HotelReservationV2 hotelReservationV3 = (HotelReservationV2) map.get(hotelReservationV2);
                if (hotelReservationV3 != null) {
                    hotels2.add(hotelReservationV3);
                } else {
                    hotels2.add(jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.sn(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.a) m.Y().h(HotelReservationV2.class), hotelReservationV2, z, map, set));
                }
            }
        }
        W<NehopsHotelReservation> nehopsHotels = reservationHistoriesResponseV2.getNehopsHotels();
        if (nehopsHotels != null) {
            W<NehopsHotelReservation> nehopsHotels2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn.getNehopsHotels();
            nehopsHotels2.clear();
            for (int i4 = 0; i4 < nehopsHotels.size(); i4++) {
                NehopsHotelReservation nehopsHotelReservation = nehopsHotels.get(i4);
                NehopsHotelReservation nehopsHotelReservation2 = (NehopsHotelReservation) map.get(nehopsHotelReservation);
                if (nehopsHotelReservation2 != null) {
                    nehopsHotels2.add(nehopsHotelReservation2);
                } else {
                    nehopsHotels2.add(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.pn(m, (jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.a) m.Y().h(NehopsHotelReservation.class), nehopsHotelReservation, z, map, set));
                }
            }
        }
        W<TicketReservationV2> tickets = reservationHistoriesResponseV2.getTickets();
        if (tickets != null) {
            W<TicketReservationV2> tickets2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn.getTickets();
            tickets2.clear();
            for (int i9 = 0; i9 < tickets.size(); i9++) {
                TicketReservationV2 ticketReservationV2 = tickets.get(i9);
                TicketReservationV2 ticketReservationV3 = (TicketReservationV2) map.get(ticketReservationV2);
                if (ticketReservationV3 != null) {
                    tickets2.add(ticketReservationV3);
                } else {
                    tickets2.add(jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.on(m, (jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.a) m.Y().h(TicketReservationV2.class), ticketReservationV2, z, map, set));
                }
            }
        }
        W<GuideTourReservationV2> guideTours = reservationHistoriesResponseV2.getGuideTours();
        if (guideTours != null) {
            W<GuideTourReservationV2> guideTours2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn.getGuideTours();
            guideTours2.clear();
            for (int i10 = 0; i10 < guideTours.size(); i10++) {
                GuideTourReservationV2 guideTourReservationV2 = guideTours.get(i10);
                GuideTourReservationV2 guideTourReservationV3 = (GuideTourReservationV2) map.get(guideTourReservationV2);
                if (guideTourReservationV3 != null) {
                    guideTours2.add(guideTourReservationV3);
                } else {
                    guideTours2.add(jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.pn(m, (jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.a) m.Y().h(GuideTourReservationV2.class), guideTourReservationV2, z, map, set));
                }
            }
        }
        W<BbqReservationV2> bbqs = reservationHistoriesResponseV2.getBbqs();
        if (bbqs != null) {
            W<BbqReservationV2> bbqs2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn.getBbqs();
            bbqs2.clear();
            for (int i11 = 0; i11 < bbqs.size(); i11++) {
                BbqReservationV2 bbqReservationV2 = bbqs.get(i11);
                BbqReservationV2 bbqReservationV3 = (BbqReservationV2) map.get(bbqReservationV2);
                if (bbqReservationV3 != null) {
                    bbqs2.add(bbqReservationV3);
                } else {
                    bbqs2.add(jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.qn(m, (jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.a) m.Y().h(BbqReservationV2.class), bbqReservationV2, z, map, set));
                }
            }
        }
        W<ShowReservationV2> shows = reservationHistoriesResponseV2.getShows();
        if (shows != null) {
            W<ShowReservationV2> shows2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn.getShows();
            shows2.clear();
            for (int i12 = 0; i12 < shows.size(); i12++) {
                ShowReservationV2 showReservationV2 = shows.get(i12);
                ShowReservationV2 showReservationV3 = (ShowReservationV2) map.get(showReservationV2);
                if (showReservationV3 != null) {
                    shows2.add(showReservationV3);
                } else {
                    shows2.add(jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.tn(m, (jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.a) m.Y().h(ShowReservationV2.class), showReservationV2, z, map, set));
                }
            }
        }
        W<GreetingReservationV2> greetings = reservationHistoriesResponseV2.getGreetings();
        if (greetings != null) {
            W<GreetingReservationV2> greetings2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn.getGreetings();
            greetings2.clear();
            for (int i13 = 0; i13 < greetings.size(); i13++) {
                GreetingReservationV2 greetingReservationV2 = greetings.get(i13);
                GreetingReservationV2 greetingReservationV3 = (GreetingReservationV2) map.get(greetingReservationV2);
                if (greetingReservationV3 != null) {
                    greetings2.add(greetingReservationV3);
                } else {
                    greetings2.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.qn(m, (jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.a) m.Y().h(GreetingReservationV2.class), greetingReservationV2, z, map, set));
                }
            }
        }
        W<ProgramReservationV2> programs = reservationHistoriesResponseV2.getPrograms();
        if (programs != null) {
            W<ProgramReservationV2> programs2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn.getPrograms();
            programs2.clear();
            for (int i14 = 0; i14 < programs.size(); i14++) {
                ProgramReservationV2 programReservationV2 = programs.get(i14);
                ProgramReservationV2 programReservationV3 = (ProgramReservationV2) map.get(programReservationV2);
                if (programReservationV3 != null) {
                    programs2.add(programReservationV3);
                } else {
                    programs2.add(jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.nn(m, (jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.a) m.Y().h(ProgramReservationV2.class), programReservationV2, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxyTn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ReservationHistoriesResponseV2 kn(M m, a aVar, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((reservationHistoriesResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(reservationHistoriesResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) reservationHistoriesResponseV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return reservationHistoriesResponseV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(reservationHistoriesResponseV2);
        return z2 != null ? (ReservationHistoriesResponseV2) z2 : jn(m, aVar, reservationHistoriesResponseV2, z, map, set);
    }

    public static a ln(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ReservationHistoriesResponseV2 mn(ReservationHistoriesResponseV2 reservationHistoriesResponseV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ReservationHistoriesResponseV2 reservationHistoriesResponseV3;
        if (i > i2 || reservationHistoriesResponseV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(reservationHistoriesResponseV2);
        if (aVar == null) {
            reservationHistoriesResponseV3 = new ReservationHistoriesResponseV2();
            map.put(reservationHistoriesResponseV2, new io.realm.internal.o.a<>(i, reservationHistoriesResponseV3));
        } else {
            if (i >= aVar.a) {
                return (ReservationHistoriesResponseV2) aVar.b;
            }
            ReservationHistoriesResponseV2 reservationHistoriesResponseV4 = (ReservationHistoriesResponseV2) aVar.b;
            aVar.a = i;
            reservationHistoriesResponseV3 = reservationHistoriesResponseV4;
        }
        if (i == i2) {
            reservationHistoriesResponseV3.C2(null);
        } else {
            W<RestaurantReservationV2> restaurants = reservationHistoriesResponseV2.getRestaurants();
            W<RestaurantReservationV2> w2 = new W<>();
            reservationHistoriesResponseV3.C2(w2);
            int i3 = i + 1;
            int size = restaurants.size();
            for (int i4 = 0; i4 < size; i4++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.un(restaurants.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            reservationHistoriesResponseV3.oc(null);
        } else {
            W<ShowRestaurantReservationV2> showRestaurants = reservationHistoriesResponseV2.getShowRestaurants();
            W<ShowRestaurantReservationV2> w3 = new W<>();
            reservationHistoriesResponseV3.oc(w3);
            int i9 = i + 1;
            int size2 = showRestaurants.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.vn(showRestaurants.get(i10), i9, i2, map));
            }
        }
        if (i == i2) {
            reservationHistoriesResponseV3.fa(null);
        } else {
            W<HotelReservationV2> hotels = reservationHistoriesResponseV2.getHotels();
            W<HotelReservationV2> w8 = new W<>();
            reservationHistoriesResponseV3.fa(w8);
            int i11 = i + 1;
            int size3 = hotels.size();
            for (int i12 = 0; i12 < size3; i12++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.un(hotels.get(i12), i11, i2, map));
            }
        }
        if (i == i2) {
            reservationHistoriesResponseV3.pg(null);
        } else {
            W<NehopsHotelReservation> nehopsHotels = reservationHistoriesResponseV2.getNehopsHotels();
            W<NehopsHotelReservation> w9 = new W<>();
            reservationHistoriesResponseV3.pg(w9);
            int i13 = i + 1;
            int size4 = nehopsHotels.size();
            for (int i14 = 0; i14 < size4; i14++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.rn(nehopsHotels.get(i14), i13, i2, map));
            }
        }
        if (i == i2) {
            reservationHistoriesResponseV3.S5(null);
        } else {
            W<TicketReservationV2> tickets = reservationHistoriesResponseV2.getTickets();
            W<TicketReservationV2> w10 = new W<>();
            reservationHistoriesResponseV3.S5(w10);
            int i15 = i + 1;
            int size5 = tickets.size();
            for (int i16 = 0; i16 < size5; i16++) {
                w10.add(jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.qn(tickets.get(i16), i15, i2, map));
            }
        }
        if (i == i2) {
            reservationHistoriesResponseV3.a7(null);
        } else {
            W<GuideTourReservationV2> guideTours = reservationHistoriesResponseV2.getGuideTours();
            W<GuideTourReservationV2> w11 = new W<>();
            reservationHistoriesResponseV3.a7(w11);
            int i17 = i + 1;
            int size6 = guideTours.size();
            for (int i18 = 0; i18 < size6; i18++) {
                w11.add(jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.rn(guideTours.get(i18), i17, i2, map));
            }
        }
        if (i == i2) {
            reservationHistoriesResponseV3.Ed(null);
        } else {
            W<BbqReservationV2> bbqs = reservationHistoriesResponseV2.getBbqs();
            W<BbqReservationV2> w12 = new W<>();
            reservationHistoriesResponseV3.Ed(w12);
            int i19 = i + 1;
            int size7 = bbqs.size();
            for (int i20 = 0; i20 < size7; i20++) {
                w12.add(jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.sn(bbqs.get(i20), i19, i2, map));
            }
        }
        if (i == i2) {
            reservationHistoriesResponseV3.Db(null);
        } else {
            W<ShowReservationV2> shows = reservationHistoriesResponseV2.getShows();
            W<ShowReservationV2> w13 = new W<>();
            reservationHistoriesResponseV3.Db(w13);
            int i21 = i + 1;
            int size8 = shows.size();
            for (int i22 = 0; i22 < size8; i22++) {
                w13.add(jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.vn(shows.get(i22), i21, i2, map));
            }
        }
        if (i == i2) {
            reservationHistoriesResponseV3.k2(null);
        } else {
            W<GreetingReservationV2> greetings = reservationHistoriesResponseV2.getGreetings();
            W<GreetingReservationV2> w14 = new W<>();
            reservationHistoriesResponseV3.k2(w14);
            int i23 = i + 1;
            int size9 = greetings.size();
            for (int i24 = 0; i24 < size9; i24++) {
                w14.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.sn(greetings.get(i24), i23, i2, map));
            }
        }
        if (i == i2) {
            reservationHistoriesResponseV3.wi(null);
            return reservationHistoriesResponseV3;
        }
        W<ProgramReservationV2> programs = reservationHistoriesResponseV2.getPrograms();
        W<ProgramReservationV2> w15 = new W<>();
        reservationHistoriesResponseV3.wi(w15);
        int i25 = i + 1;
        int size10 = programs.size();
        for (int i26 = 0; i26 < size10; i26++) {
            w15.add(jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.pn(programs.get(i26), i25, i2, map));
        }
        return reservationHistoriesResponseV3;
    }

    private static OsObjectSchemaInfo nn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ReservationHistoriesResponseV2", false, 10, 0);
        RealmFieldType realmFieldType = RealmFieldType.LIST;
        bVar.a("", "restaurants", realmFieldType, "RestaurantReservationV2");
        bVar.a("", "showRestaurants", realmFieldType, "ShowRestaurantReservationV2");
        bVar.a("", "hotels", realmFieldType, "HotelReservationV2");
        bVar.a("", "nehopsHotels", realmFieldType, "NehopsHotelReservation");
        bVar.a("", "tickets", realmFieldType, "TicketReservationV2");
        bVar.a("", "guideTours", realmFieldType, "GuideTourReservationV2");
        bVar.a("", "bbqs", realmFieldType, "BbqReservationV2");
        bVar.a("", "shows", realmFieldType, "ShowReservationV2");
        bVar.a("", "greetings", realmFieldType, "GreetingReservationV2");
        bVar.a("", "programs", realmFieldType, "ProgramReservationV2");
        return bVar.d();
    }

    public static OsObjectSchemaInfo on() {
        return w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, Map<Z, Long> map) {
        if ((reservationHistoriesResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(reservationHistoriesResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) reservationHistoriesResponseV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ReservationHistoriesResponseV2.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ReservationHistoriesResponseV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(reservationHistoriesResponseV2, Long.valueOf(jCreateRow));
        W<RestaurantReservationV2> restaurants = reservationHistoriesResponseV2.getRestaurants();
        if (restaurants != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (RestaurantReservationV2 restaurantReservationV2 : restaurants) {
                Long lValueOf = map.get(restaurantReservationV2);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.xn(m, restaurantReservationV2, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        W<ShowRestaurantReservationV2> showRestaurants = reservationHistoriesResponseV2.getShowRestaurants();
        if (showRestaurants != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (ShowRestaurantReservationV2 showRestaurantReservationV2 : showRestaurants) {
                Long lValueOf2 = map.get(showRestaurantReservationV2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.yn(m, showRestaurantReservationV2, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        W<HotelReservationV2> hotels = reservationHistoriesResponseV2.getHotels();
        if (hotels != null) {
            OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
            for (HotelReservationV2 hotelReservationV2 : hotels) {
                Long lValueOf3 = map.get(hotelReservationV2);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.xn(m, hotelReservationV2, map));
                }
                osList3.k(lValueOf3.longValue());
            }
        }
        W<NehopsHotelReservation> nehopsHotels = reservationHistoriesResponseV2.getNehopsHotels();
        if (nehopsHotels != null) {
            OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
            for (NehopsHotelReservation nehopsHotelReservation : nehopsHotels) {
                Long lValueOf4 = map.get(nehopsHotelReservation);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.un(m, nehopsHotelReservation, map));
                }
                osList4.k(lValueOf4.longValue());
            }
        }
        W<TicketReservationV2> tickets = reservationHistoriesResponseV2.getTickets();
        if (tickets != null) {
            OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
            for (TicketReservationV2 ticketReservationV2 : tickets) {
                Long lValueOf5 = map.get(ticketReservationV2);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.tn(m, ticketReservationV2, map));
                }
                osList5.k(lValueOf5.longValue());
            }
        }
        W<GuideTourReservationV2> guideTours = reservationHistoriesResponseV2.getGuideTours();
        if (guideTours != null) {
            OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
            for (GuideTourReservationV2 guideTourReservationV2 : guideTours) {
                Long lValueOf6 = map.get(guideTourReservationV2);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.un(m, guideTourReservationV2, map));
                }
                osList6.k(lValueOf6.longValue());
            }
        }
        W<BbqReservationV2> bbqs = reservationHistoriesResponseV2.getBbqs();
        if (bbqs != null) {
            OsList osList7 = new OsList(tableN1.v(jCreateRow), aVar.k);
            for (BbqReservationV2 bbqReservationV2 : bbqs) {
                Long lValueOf7 = map.get(bbqReservationV2);
                if (lValueOf7 == null) {
                    lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.vn(m, bbqReservationV2, map));
                }
                osList7.k(lValueOf7.longValue());
            }
        }
        W<ShowReservationV2> shows = reservationHistoriesResponseV2.getShows();
        if (shows != null) {
            OsList osList8 = new OsList(tableN1.v(jCreateRow), aVar.l);
            for (ShowReservationV2 showReservationV2 : shows) {
                Long lValueOf8 = map.get(showReservationV2);
                if (lValueOf8 == null) {
                    lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.yn(m, showReservationV2, map));
                }
                osList8.k(lValueOf8.longValue());
            }
        }
        W<GreetingReservationV2> greetings = reservationHistoriesResponseV2.getGreetings();
        if (greetings != null) {
            OsList osList9 = new OsList(tableN1.v(jCreateRow), aVar.m);
            for (GreetingReservationV2 greetingReservationV2 : greetings) {
                Long lValueOf9 = map.get(greetingReservationV2);
                if (lValueOf9 == null) {
                    lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.vn(m, greetingReservationV2, map));
                }
                osList9.k(lValueOf9.longValue());
            }
        }
        W<ProgramReservationV2> programs = reservationHistoriesResponseV2.getPrograms();
        if (programs != null) {
            OsList osList10 = new OsList(tableN1.v(jCreateRow), aVar.n);
            for (ProgramReservationV2 programReservationV2 : programs) {
                Long lValueOf10 = map.get(programReservationV2);
                if (lValueOf10 == null) {
                    lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.sn(m, programReservationV2, map));
                }
                osList10.k(lValueOf10.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ReservationHistoriesResponseV2.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ReservationHistoriesResponseV2.class);
        while (it.hasNext()) {
            ReservationHistoriesResponseV2 reservationHistoriesResponseV2 = (ReservationHistoriesResponseV2) it.next();
            if (!map.containsKey(reservationHistoriesResponseV2)) {
                if ((reservationHistoriesResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(reservationHistoriesResponseV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) reservationHistoriesResponseV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(reservationHistoriesResponseV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(reservationHistoriesResponseV2, Long.valueOf(jCreateRow));
                W<RestaurantReservationV2> restaurants = reservationHistoriesResponseV2.getRestaurants();
                if (restaurants != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (RestaurantReservationV2 restaurantReservationV2 : restaurants) {
                        Long lValueOf = map.get(restaurantReservationV2);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.xn(m, restaurantReservationV2, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                W<ShowRestaurantReservationV2> showRestaurants = reservationHistoriesResponseV2.getShowRestaurants();
                if (showRestaurants != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (ShowRestaurantReservationV2 showRestaurantReservationV2 : showRestaurants) {
                        Long lValueOf2 = map.get(showRestaurantReservationV2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.yn(m, showRestaurantReservationV2, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
                W<HotelReservationV2> hotels = reservationHistoriesResponseV2.getHotels();
                if (hotels != null) {
                    OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
                    for (HotelReservationV2 hotelReservationV2 : hotels) {
                        Long lValueOf3 = map.get(hotelReservationV2);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.xn(m, hotelReservationV2, map));
                        }
                        osList3.k(lValueOf3.longValue());
                    }
                }
                W<NehopsHotelReservation> nehopsHotels = reservationHistoriesResponseV2.getNehopsHotels();
                if (nehopsHotels != null) {
                    OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
                    for (NehopsHotelReservation nehopsHotelReservation : nehopsHotels) {
                        Long lValueOf4 = map.get(nehopsHotelReservation);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.un(m, nehopsHotelReservation, map));
                        }
                        osList4.k(lValueOf4.longValue());
                    }
                }
                W<TicketReservationV2> tickets = reservationHistoriesResponseV2.getTickets();
                if (tickets != null) {
                    OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
                    for (TicketReservationV2 ticketReservationV2 : tickets) {
                        Long lValueOf5 = map.get(ticketReservationV2);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.tn(m, ticketReservationV2, map));
                        }
                        osList5.k(lValueOf5.longValue());
                    }
                }
                W<GuideTourReservationV2> guideTours = reservationHistoriesResponseV2.getGuideTours();
                if (guideTours != null) {
                    OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
                    for (GuideTourReservationV2 guideTourReservationV2 : guideTours) {
                        Long lValueOf6 = map.get(guideTourReservationV2);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.un(m, guideTourReservationV2, map));
                        }
                        osList6.k(lValueOf6.longValue());
                    }
                }
                W<BbqReservationV2> bbqs = reservationHistoriesResponseV2.getBbqs();
                if (bbqs != null) {
                    OsList osList7 = new OsList(tableN1.v(jCreateRow), aVar.k);
                    for (BbqReservationV2 bbqReservationV2 : bbqs) {
                        Long lValueOf7 = map.get(bbqReservationV2);
                        if (lValueOf7 == null) {
                            lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.vn(m, bbqReservationV2, map));
                        }
                        osList7.k(lValueOf7.longValue());
                    }
                }
                W<ShowReservationV2> shows = reservationHistoriesResponseV2.getShows();
                if (shows != null) {
                    OsList osList8 = new OsList(tableN1.v(jCreateRow), aVar.l);
                    for (ShowReservationV2 showReservationV2 : shows) {
                        Long lValueOf8 = map.get(showReservationV2);
                        if (lValueOf8 == null) {
                            lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.yn(m, showReservationV2, map));
                        }
                        osList8.k(lValueOf8.longValue());
                    }
                }
                W<GreetingReservationV2> greetings = reservationHistoriesResponseV2.getGreetings();
                if (greetings != null) {
                    OsList osList9 = new OsList(tableN1.v(jCreateRow), aVar.m);
                    for (GreetingReservationV2 greetingReservationV2 : greetings) {
                        Long lValueOf9 = map.get(greetingReservationV2);
                        if (lValueOf9 == null) {
                            lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.vn(m, greetingReservationV2, map));
                        }
                        osList9.k(lValueOf9.longValue());
                    }
                }
                W<ProgramReservationV2> programs = reservationHistoriesResponseV2.getPrograms();
                if (programs != null) {
                    OsList osList10 = new OsList(tableN1.v(jCreateRow), aVar.n);
                    for (ProgramReservationV2 programReservationV2 : programs) {
                        Long lValueOf10 = map.get(programReservationV2);
                        if (lValueOf10 == null) {
                            lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.sn(m, programReservationV2, map));
                        }
                        osList10.k(lValueOf10.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long rn(M m, ReservationHistoriesResponseV2 reservationHistoriesResponseV2, Map<Z, Long> map) {
        if ((reservationHistoriesResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(reservationHistoriesResponseV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) reservationHistoriesResponseV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ReservationHistoriesResponseV2.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ReservationHistoriesResponseV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(reservationHistoriesResponseV2, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<RestaurantReservationV2> restaurants = reservationHistoriesResponseV2.getRestaurants();
        if (restaurants == null || restaurants.size() != osList.Y()) {
            osList.K();
            if (restaurants != null) {
                for (RestaurantReservationV2 restaurantReservationV2 : restaurants) {
                    Long lValueOf = map.get(restaurantReservationV2);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.zn(m, restaurantReservationV2, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = restaurants.size();
            for (int i = 0; i < size; i++) {
                RestaurantReservationV2 restaurantReservationV3 = restaurants.get(i);
                Long lValueOf2 = map.get(restaurantReservationV3);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.zn(m, restaurantReservationV3, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<ShowRestaurantReservationV2> showRestaurants = reservationHistoriesResponseV2.getShowRestaurants();
        if (showRestaurants == null || showRestaurants.size() != osList2.Y()) {
            osList2.K();
            if (showRestaurants != null) {
                for (ShowRestaurantReservationV2 showRestaurantReservationV2 : showRestaurants) {
                    Long lValueOf3 = map.get(showRestaurantReservationV2);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.An(m, showRestaurantReservationV2, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = showRestaurants.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ShowRestaurantReservationV2 showRestaurantReservationV3 = showRestaurants.get(i2);
                Long lValueOf4 = map.get(showRestaurantReservationV3);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.An(m, showRestaurantReservationV3, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
        W<HotelReservationV2> hotels = reservationHistoriesResponseV2.getHotels();
        if (hotels == null || hotels.size() != osList3.Y()) {
            osList3.K();
            if (hotels != null) {
                for (HotelReservationV2 hotelReservationV2 : hotels) {
                    Long lValueOf5 = map.get(hotelReservationV2);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.zn(m, hotelReservationV2, map));
                    }
                    osList3.k(lValueOf5.longValue());
                }
            }
        } else {
            int size3 = hotels.size();
            for (int i3 = 0; i3 < size3; i3++) {
                HotelReservationV2 hotelReservationV3 = hotels.get(i3);
                Long lValueOf6 = map.get(hotelReservationV3);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.zn(m, hotelReservationV3, map));
                }
                osList3.V(i3, lValueOf6.longValue());
            }
        }
        OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<NehopsHotelReservation> nehopsHotels = reservationHistoriesResponseV2.getNehopsHotels();
        if (nehopsHotels == null || nehopsHotels.size() != osList4.Y()) {
            osList4.K();
            if (nehopsHotels != null) {
                for (NehopsHotelReservation nehopsHotelReservation : nehopsHotels) {
                    Long lValueOf7 = map.get(nehopsHotelReservation);
                    if (lValueOf7 == null) {
                        lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.wn(m, nehopsHotelReservation, map));
                    }
                    osList4.k(lValueOf7.longValue());
                }
            }
        } else {
            int size4 = nehopsHotels.size();
            for (int i4 = 0; i4 < size4; i4++) {
                NehopsHotelReservation nehopsHotelReservation2 = nehopsHotels.get(i4);
                Long lValueOf8 = map.get(nehopsHotelReservation2);
                if (lValueOf8 == null) {
                    lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.wn(m, nehopsHotelReservation2, map));
                }
                osList4.V(i4, lValueOf8.longValue());
            }
        }
        OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
        W<TicketReservationV2> tickets = reservationHistoriesResponseV2.getTickets();
        if (tickets == null || tickets.size() != osList5.Y()) {
            osList5.K();
            if (tickets != null) {
                for (TicketReservationV2 ticketReservationV2 : tickets) {
                    Long lValueOf9 = map.get(ticketReservationV2);
                    if (lValueOf9 == null) {
                        lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.vn(m, ticketReservationV2, map));
                    }
                    osList5.k(lValueOf9.longValue());
                }
            }
        } else {
            int size5 = tickets.size();
            for (int i9 = 0; i9 < size5; i9++) {
                TicketReservationV2 ticketReservationV3 = tickets.get(i9);
                Long lValueOf10 = map.get(ticketReservationV3);
                if (lValueOf10 == null) {
                    lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.vn(m, ticketReservationV3, map));
                }
                osList5.V(i9, lValueOf10.longValue());
            }
        }
        OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
        W<GuideTourReservationV2> guideTours = reservationHistoriesResponseV2.getGuideTours();
        if (guideTours == null || guideTours.size() != osList6.Y()) {
            osList6.K();
            if (guideTours != null) {
                for (GuideTourReservationV2 guideTourReservationV2 : guideTours) {
                    Long lValueOf11 = map.get(guideTourReservationV2);
                    if (lValueOf11 == null) {
                        lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.wn(m, guideTourReservationV2, map));
                    }
                    osList6.k(lValueOf11.longValue());
                }
            }
        } else {
            int size6 = guideTours.size();
            for (int i10 = 0; i10 < size6; i10++) {
                GuideTourReservationV2 guideTourReservationV3 = guideTours.get(i10);
                Long lValueOf12 = map.get(guideTourReservationV3);
                if (lValueOf12 == null) {
                    lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.wn(m, guideTourReservationV3, map));
                }
                osList6.V(i10, lValueOf12.longValue());
            }
        }
        OsList osList7 = new OsList(tableN1.v(jCreateRow), aVar.k);
        W<BbqReservationV2> bbqs = reservationHistoriesResponseV2.getBbqs();
        if (bbqs == null || bbqs.size() != osList7.Y()) {
            osList7.K();
            if (bbqs != null) {
                for (BbqReservationV2 bbqReservationV2 : bbqs) {
                    Long lValueOf13 = map.get(bbqReservationV2);
                    if (lValueOf13 == null) {
                        lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.xn(m, bbqReservationV2, map));
                    }
                    osList7.k(lValueOf13.longValue());
                }
            }
        } else {
            int size7 = bbqs.size();
            for (int i11 = 0; i11 < size7; i11++) {
                BbqReservationV2 bbqReservationV3 = bbqs.get(i11);
                Long lValueOf14 = map.get(bbqReservationV3);
                if (lValueOf14 == null) {
                    lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.xn(m, bbqReservationV3, map));
                }
                osList7.V(i11, lValueOf14.longValue());
            }
        }
        OsList osList8 = new OsList(tableN1.v(jCreateRow), aVar.l);
        W<ShowReservationV2> shows = reservationHistoriesResponseV2.getShows();
        if (shows == null || shows.size() != osList8.Y()) {
            osList8.K();
            if (shows != null) {
                for (ShowReservationV2 showReservationV2 : shows) {
                    Long lValueOf15 = map.get(showReservationV2);
                    if (lValueOf15 == null) {
                        lValueOf15 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.An(m, showReservationV2, map));
                    }
                    osList8.k(lValueOf15.longValue());
                }
            }
        } else {
            int size8 = shows.size();
            for (int i12 = 0; i12 < size8; i12++) {
                ShowReservationV2 showReservationV3 = shows.get(i12);
                Long lValueOf16 = map.get(showReservationV3);
                if (lValueOf16 == null) {
                    lValueOf16 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.An(m, showReservationV3, map));
                }
                osList8.V(i12, lValueOf16.longValue());
            }
        }
        OsList osList9 = new OsList(tableN1.v(jCreateRow), aVar.m);
        W<GreetingReservationV2> greetings = reservationHistoriesResponseV2.getGreetings();
        if (greetings == null || greetings.size() != osList9.Y()) {
            osList9.K();
            if (greetings != null) {
                for (GreetingReservationV2 greetingReservationV2 : greetings) {
                    Long lValueOf17 = map.get(greetingReservationV2);
                    if (lValueOf17 == null) {
                        lValueOf17 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.xn(m, greetingReservationV2, map));
                    }
                    osList9.k(lValueOf17.longValue());
                }
            }
        } else {
            int size9 = greetings.size();
            for (int i13 = 0; i13 < size9; i13++) {
                GreetingReservationV2 greetingReservationV3 = greetings.get(i13);
                Long lValueOf18 = map.get(greetingReservationV3);
                if (lValueOf18 == null) {
                    lValueOf18 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.xn(m, greetingReservationV3, map));
                }
                osList9.V(i13, lValueOf18.longValue());
            }
        }
        OsList osList10 = new OsList(tableN1.v(jCreateRow), aVar.n);
        W<ProgramReservationV2> programs = reservationHistoriesResponseV2.getPrograms();
        if (programs == null || programs.size() != osList10.Y()) {
            osList10.K();
            if (programs != null) {
                for (ProgramReservationV2 programReservationV2 : programs) {
                    Long lValueOf19 = map.get(programReservationV2);
                    if (lValueOf19 == null) {
                        lValueOf19 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.un(m, programReservationV2, map));
                    }
                    osList10.k(lValueOf19.longValue());
                }
            }
        } else {
            int size10 = programs.size();
            for (int i14 = 0; i14 < size10; i14++) {
                ProgramReservationV2 programReservationV3 = programs.get(i14);
                Long lValueOf20 = map.get(programReservationV3);
                if (lValueOf20 == null) {
                    lValueOf20 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.un(m, programReservationV3, map));
                }
                osList10.V(i14, lValueOf20.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void sn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ReservationHistoriesResponseV2.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ReservationHistoriesResponseV2.class);
        while (it.hasNext()) {
            ReservationHistoriesResponseV2 reservationHistoriesResponseV2 = (ReservationHistoriesResponseV2) it.next();
            if (!map.containsKey(reservationHistoriesResponseV2)) {
                if ((reservationHistoriesResponseV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(reservationHistoriesResponseV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) reservationHistoriesResponseV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(reservationHistoriesResponseV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(reservationHistoriesResponseV2, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<RestaurantReservationV2> restaurants = reservationHistoriesResponseV2.getRestaurants();
                if (restaurants == null || restaurants.size() != osList.Y()) {
                    osList.K();
                    if (restaurants != null) {
                        for (RestaurantReservationV2 restaurantReservationV2 : restaurants) {
                            Long lValueOf = map.get(restaurantReservationV2);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.zn(m, restaurantReservationV2, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = restaurants.size();
                    for (int i = 0; i < size; i++) {
                        RestaurantReservationV2 restaurantReservationV3 = restaurants.get(i);
                        Long lValueOf2 = map.get(restaurantReservationV3);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxy.zn(m, restaurantReservationV3, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<ShowRestaurantReservationV2> showRestaurants = reservationHistoriesResponseV2.getShowRestaurants();
                if (showRestaurants == null || showRestaurants.size() != osList2.Y()) {
                    osList2.K();
                    if (showRestaurants != null) {
                        for (ShowRestaurantReservationV2 showRestaurantReservationV2 : showRestaurants) {
                            Long lValueOf3 = map.get(showRestaurantReservationV2);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.An(m, showRestaurantReservationV2, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = showRestaurants.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ShowRestaurantReservationV2 showRestaurantReservationV3 = showRestaurants.get(i2);
                        Long lValueOf4 = map.get(showRestaurantReservationV3);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShowRestaurantReservationV2RealmProxy.An(m, showRestaurantReservationV3, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                    }
                }
                OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
                W<HotelReservationV2> hotels = reservationHistoriesResponseV2.getHotels();
                if (hotels == null || hotels.size() != osList3.Y()) {
                    osList3.K();
                    if (hotels != null) {
                        for (HotelReservationV2 hotelReservationV2 : hotels) {
                            Long lValueOf5 = map.get(hotelReservationV2);
                            if (lValueOf5 == null) {
                                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.zn(m, hotelReservationV2, map));
                            }
                            osList3.k(lValueOf5.longValue());
                        }
                    }
                } else {
                    int size3 = hotels.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        HotelReservationV2 hotelReservationV3 = hotels.get(i3);
                        Long lValueOf6 = map.get(hotelReservationV3);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxy.zn(m, hotelReservationV3, map));
                        }
                        osList3.V(i3, lValueOf6.longValue());
                    }
                }
                OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<NehopsHotelReservation> nehopsHotels = reservationHistoriesResponseV2.getNehopsHotels();
                if (nehopsHotels == null || nehopsHotels.size() != osList4.Y()) {
                    osList4.K();
                    if (nehopsHotels != null) {
                        for (NehopsHotelReservation nehopsHotelReservation : nehopsHotels) {
                            Long lValueOf7 = map.get(nehopsHotelReservation);
                            if (lValueOf7 == null) {
                                lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.wn(m, nehopsHotelReservation, map));
                            }
                            osList4.k(lValueOf7.longValue());
                        }
                    }
                } else {
                    int size4 = nehopsHotels.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        NehopsHotelReservation nehopsHotelReservation2 = nehopsHotels.get(i4);
                        Long lValueOf8 = map.get(nehopsHotelReservation2);
                        if (lValueOf8 == null) {
                            lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxy.wn(m, nehopsHotelReservation2, map));
                        }
                        osList4.V(i4, lValueOf8.longValue());
                    }
                }
                OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
                W<TicketReservationV2> tickets = reservationHistoriesResponseV2.getTickets();
                if (tickets == null || tickets.size() != osList5.Y()) {
                    osList5.K();
                    if (tickets != null) {
                        for (TicketReservationV2 ticketReservationV2 : tickets) {
                            Long lValueOf9 = map.get(ticketReservationV2);
                            if (lValueOf9 == null) {
                                lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.vn(m, ticketReservationV2, map));
                            }
                            osList5.k(lValueOf9.longValue());
                        }
                    }
                } else {
                    int size5 = tickets.size();
                    for (int i9 = 0; i9 < size5; i9++) {
                        TicketReservationV2 ticketReservationV3 = tickets.get(i9);
                        Long lValueOf10 = map.get(ticketReservationV3);
                        if (lValueOf10 == null) {
                            lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxy.vn(m, ticketReservationV3, map));
                        }
                        osList5.V(i9, lValueOf10.longValue());
                    }
                }
                OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
                W<GuideTourReservationV2> guideTours = reservationHistoriesResponseV2.getGuideTours();
                if (guideTours == null || guideTours.size() != osList6.Y()) {
                    osList6.K();
                    if (guideTours != null) {
                        for (GuideTourReservationV2 guideTourReservationV2 : guideTours) {
                            Long lValueOf11 = map.get(guideTourReservationV2);
                            if (lValueOf11 == null) {
                                lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.wn(m, guideTourReservationV2, map));
                            }
                            osList6.k(lValueOf11.longValue());
                        }
                    }
                } else {
                    int size6 = guideTours.size();
                    for (int i10 = 0; i10 < size6; i10++) {
                        GuideTourReservationV2 guideTourReservationV3 = guideTours.get(i10);
                        Long lValueOf12 = map.get(guideTourReservationV3);
                        if (lValueOf12 == null) {
                            lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GuideTourReservationV2RealmProxy.wn(m, guideTourReservationV3, map));
                        }
                        osList6.V(i10, lValueOf12.longValue());
                    }
                }
                OsList osList7 = new OsList(tableN1.v(jCreateRow), aVar.k);
                W<BbqReservationV2> bbqs = reservationHistoriesResponseV2.getBbqs();
                if (bbqs == null || bbqs.size() != osList7.Y()) {
                    osList7.K();
                    if (bbqs != null) {
                        for (BbqReservationV2 bbqReservationV2 : bbqs) {
                            Long lValueOf13 = map.get(bbqReservationV2);
                            if (lValueOf13 == null) {
                                lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.xn(m, bbqReservationV2, map));
                            }
                            osList7.k(lValueOf13.longValue());
                        }
                    }
                } else {
                    int size7 = bbqs.size();
                    for (int i11 = 0; i11 < size7; i11++) {
                        BbqReservationV2 bbqReservationV3 = bbqs.get(i11);
                        Long lValueOf14 = map.get(bbqReservationV3);
                        if (lValueOf14 == null) {
                            lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_BbqReservationV2RealmProxy.xn(m, bbqReservationV3, map));
                        }
                        osList7.V(i11, lValueOf14.longValue());
                    }
                }
                OsList osList8 = new OsList(tableN1.v(jCreateRow), aVar.l);
                W<ShowReservationV2> shows = reservationHistoriesResponseV2.getShows();
                if (shows == null || shows.size() != osList8.Y()) {
                    osList8.K();
                    if (shows != null) {
                        for (ShowReservationV2 showReservationV2 : shows) {
                            Long lValueOf15 = map.get(showReservationV2);
                            if (lValueOf15 == null) {
                                lValueOf15 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.An(m, showReservationV2, map));
                            }
                            osList8.k(lValueOf15.longValue());
                        }
                    }
                } else {
                    int size8 = shows.size();
                    for (int i12 = 0; i12 < size8; i12++) {
                        ShowReservationV2 showReservationV3 = shows.get(i12);
                        Long lValueOf16 = map.get(showReservationV3);
                        if (lValueOf16 == null) {
                            lValueOf16 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShowReservationV2RealmProxy.An(m, showReservationV3, map));
                        }
                        osList8.V(i12, lValueOf16.longValue());
                    }
                }
                OsList osList9 = new OsList(tableN1.v(jCreateRow), aVar.m);
                W<GreetingReservationV2> greetings = reservationHistoriesResponseV2.getGreetings();
                if (greetings == null || greetings.size() != osList9.Y()) {
                    osList9.K();
                    if (greetings != null) {
                        for (GreetingReservationV2 greetingReservationV2 : greetings) {
                            Long lValueOf17 = map.get(greetingReservationV2);
                            if (lValueOf17 == null) {
                                lValueOf17 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.xn(m, greetingReservationV2, map));
                            }
                            osList9.k(lValueOf17.longValue());
                        }
                    }
                } else {
                    int size9 = greetings.size();
                    for (int i13 = 0; i13 < size9; i13++) {
                        GreetingReservationV2 greetingReservationV3 = greetings.get(i13);
                        Long lValueOf18 = map.get(greetingReservationV3);
                        if (lValueOf18 == null) {
                            lValueOf18 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxy.xn(m, greetingReservationV3, map));
                        }
                        osList9.V(i13, lValueOf18.longValue());
                    }
                }
                OsList osList10 = new OsList(tableN1.v(jCreateRow), aVar.n);
                W<ProgramReservationV2> programs = reservationHistoriesResponseV2.getPrograms();
                if (programs == null || programs.size() != osList10.Y()) {
                    osList10.K();
                    if (programs != null) {
                        for (ProgramReservationV2 programReservationV2 : programs) {
                            Long lValueOf19 = map.get(programReservationV2);
                            if (lValueOf19 == null) {
                                lValueOf19 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.un(m, programReservationV2, map));
                            }
                            osList10.k(lValueOf19.longValue());
                        }
                    }
                } else {
                    int size10 = programs.size();
                    for (int i14 = 0; i14 < size10; i14++) {
                        ProgramReservationV2 programReservationV3 = programs.get(i14);
                        Long lValueOf20 = map.get(programReservationV3);
                        if (lValueOf20 == null) {
                            lValueOf20 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ProgramReservationV2RealmProxy.un(m, programReservationV3, map));
                        }
                        osList10.V(i14, lValueOf20.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy tn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ReservationHistoriesResponseV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_ReservationHistoriesResponseV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_reservationhistoriesresponsev2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    public void C2(W<RestaurantReservationV2> w2) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("restaurants")) {
                return;
            }
            if (w2 != null && !w2.w()) {
                M m = (M) this.l.e();
                W<RestaurantReservationV2> w3 = new W<>();
                for (RestaurantReservationV2 restaurantReservationV2 : w2) {
                    if (restaurantReservationV2 == null || AbstractC1490c0.Wm(restaurantReservationV2)) {
                        w3.add(restaurantReservationV2);
                    } else {
                        w3.add((RestaurantReservationV2) m.b1(restaurantReservationV2, new EnumC1610u[0]));
                    }
                }
                w2 = w3;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.e);
        if (w2 != null && w2.size() == osListG.Y()) {
            int size = w2.size();
            while (i < size) {
                Z z = (RestaurantReservationV2) w2.get(i);
                this.l.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w2 == null) {
            return;
        }
        int size2 = w2.size();
        while (i < size2) {
            Z z2 = (RestaurantReservationV2) w2.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    public void Db(W<ShowReservationV2> w2) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("shows")) {
                return;
            }
            if (w2 != null && !w2.w()) {
                M m = (M) this.l.e();
                W<ShowReservationV2> w3 = new W<>();
                for (ShowReservationV2 showReservationV2 : w2) {
                    if (showReservationV2 == null || AbstractC1490c0.Wm(showReservationV2)) {
                        w3.add(showReservationV2);
                    } else {
                        w3.add((ShowReservationV2) m.b1(showReservationV2, new EnumC1610u[0]));
                    }
                }
                w2 = w3;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.l);
        if (w2 != null && w2.size() == osListG.Y()) {
            int size = w2.size();
            while (i < size) {
                Z z = (ShowReservationV2) w2.get(i);
                this.l.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w2 == null) {
            return;
        }
        int size2 = w2.size();
        while (i < size2) {
            Z z2 = (ShowReservationV2) w2.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    public void Ed(W<BbqReservationV2> w2) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("bbqs")) {
                return;
            }
            if (w2 != null && !w2.w()) {
                M m = (M) this.l.e();
                W<BbqReservationV2> w3 = new W<>();
                for (BbqReservationV2 bbqReservationV2 : w2) {
                    if (bbqReservationV2 == null || AbstractC1490c0.Wm(bbqReservationV2)) {
                        w3.add(bbqReservationV2);
                    } else {
                        w3.add((BbqReservationV2) m.b1(bbqReservationV2, new EnumC1610u[0]));
                    }
                }
                w2 = w3;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.k);
        if (w2 != null && w2.size() == osListG.Y()) {
            int size = w2.size();
            while (i < size) {
                Z z = (BbqReservationV2) w2.get(i);
                this.l.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w2 == null) {
            return;
        }
        int size2 = w2.size();
        while (i < size2) {
            Z z2 = (BbqReservationV2) w2.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    /* JADX INFO: renamed from: Je */
    public W<BbqReservationV2> getBbqs() {
        this.l.e().i();
        W<BbqReservationV2> w2 = this.s;
        if (w2 != null) {
            return w2;
        }
        W<BbqReservationV2> w3 = new W<>(BbqReservationV2.class, this.l.f().G(this.k.k), this.l.e());
        this.s = w3;
        return w3;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.l != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.k = (a) dVar.c();
        J<ReservationHistoriesResponseV2> j = new J<>(this);
        this.l = j;
        j.m(dVar.e());
        this.l.n(dVar.f());
        this.l.j(dVar.b());
        this.l.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    /* JADX INFO: renamed from: Q1 */
    public W<GreetingReservationV2> getGreetings() {
        this.l.e().i();
        W<GreetingReservationV2> w2 = this.u;
        if (w2 != null) {
            return w2;
        }
        W<GreetingReservationV2> w3 = new W<>(GreetingReservationV2.class, this.l.f().G(this.k.m), this.l.e());
        this.u = w3;
        return w3;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    public void S5(W<TicketReservationV2> w2) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("tickets")) {
                return;
            }
            if (w2 != null && !w2.w()) {
                M m = (M) this.l.e();
                W<TicketReservationV2> w3 = new W<>();
                for (TicketReservationV2 ticketReservationV2 : w2) {
                    if (ticketReservationV2 == null || AbstractC1490c0.Wm(ticketReservationV2)) {
                        w3.add(ticketReservationV2);
                    } else {
                        w3.add((TicketReservationV2) m.b1(ticketReservationV2, new EnumC1610u[0]));
                    }
                }
                w2 = w3;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.i);
        if (w2 != null && w2.size() == osListG.Y()) {
            int size = w2.size();
            while (i < size) {
                Z z = (TicketReservationV2) w2.get(i);
                this.l.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w2 == null) {
            return;
        }
        int size2 = w2.size();
        while (i < size2) {
            Z z2 = (TicketReservationV2) w2.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    /* JADX INFO: renamed from: Wl */
    public W<ShowReservationV2> getShows() {
        this.l.e().i();
        W<ShowReservationV2> w2 = this.t;
        if (w2 != null) {
            return w2;
        }
        W<ShowReservationV2> w3 = new W<>(ShowReservationV2.class, this.l.f().G(this.k.l), this.l.e());
        this.t = w3;
        return w3;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    public void a7(W<GuideTourReservationV2> w2) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("guideTours")) {
                return;
            }
            if (w2 != null && !w2.w()) {
                M m = (M) this.l.e();
                W<GuideTourReservationV2> w3 = new W<>();
                for (GuideTourReservationV2 guideTourReservationV2 : w2) {
                    if (guideTourReservationV2 == null || AbstractC1490c0.Wm(guideTourReservationV2)) {
                        w3.add(guideTourReservationV2);
                    } else {
                        w3.add((GuideTourReservationV2) m.b1(guideTourReservationV2, new EnumC1610u[0]));
                    }
                }
                w2 = w3;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.j);
        if (w2 != null && w2.size() == osListG.Y()) {
            int size = w2.size();
            while (i < size) {
                Z z = (GuideTourReservationV2) w2.get(i);
                this.l.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w2 == null) {
            return;
        }
        int size2 = w2.size();
        while (i < size2) {
            Z z2 = (GuideTourReservationV2) w2.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    public void fa(W<HotelReservationV2> w2) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("hotels")) {
                return;
            }
            if (w2 != null && !w2.w()) {
                M m = (M) this.l.e();
                W<HotelReservationV2> w3 = new W<>();
                for (HotelReservationV2 hotelReservationV2 : w2) {
                    if (hotelReservationV2 == null || AbstractC1490c0.Wm(hotelReservationV2)) {
                        w3.add(hotelReservationV2);
                    } else {
                        w3.add((HotelReservationV2) m.b1(hotelReservationV2, new EnumC1610u[0]));
                    }
                }
                w2 = w3;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.g);
        if (w2 != null && w2.size() == osListG.Y()) {
            int size = w2.size();
            while (i < size) {
                Z z = (HotelReservationV2) w2.get(i);
                this.l.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w2 == null) {
            return;
        }
        int size2 = w2.size();
        while (i < size2) {
            Z z2 = (HotelReservationV2) w2.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    /* JADX INFO: renamed from: ga */
    public W<GuideTourReservationV2> getGuideTours() {
        this.l.e().i();
        W<GuideTourReservationV2> w2 = this.r;
        if (w2 != null) {
            return w2;
        }
        W<GuideTourReservationV2> w3 = new W<>(GuideTourReservationV2.class, this.l.f().G(this.k.j), this.l.e());
        this.r = w3;
        return w3;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    /* JADX INFO: renamed from: ha */
    public W<ProgramReservationV2> getPrograms() {
        this.l.e().i();
        W<ProgramReservationV2> w2 = this.v;
        if (w2 != null) {
            return w2;
        }
        W<ProgramReservationV2> w3 = new W<>(ProgramReservationV2.class, this.l.f().G(this.k.n), this.l.e());
        this.v = w3;
        return w3;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    public void k2(W<GreetingReservationV2> w2) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("greetings")) {
                return;
            }
            if (w2 != null && !w2.w()) {
                M m = (M) this.l.e();
                W<GreetingReservationV2> w3 = new W<>();
                for (GreetingReservationV2 greetingReservationV2 : w2) {
                    if (greetingReservationV2 == null || AbstractC1490c0.Wm(greetingReservationV2)) {
                        w3.add(greetingReservationV2);
                    } else {
                        w3.add((GreetingReservationV2) m.b1(greetingReservationV2, new EnumC1610u[0]));
                    }
                }
                w2 = w3;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.m);
        if (w2 != null && w2.size() == osListG.Y()) {
            int size = w2.size();
            while (i < size) {
                Z z = (GreetingReservationV2) w2.get(i);
                this.l.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w2 == null) {
            return;
        }
        int size2 = w2.size();
        while (i < size2) {
            Z z2 = (GreetingReservationV2) w2.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    /* JADX INFO: renamed from: kb */
    public W<ShowRestaurantReservationV2> getShowRestaurants() {
        this.l.e().i();
        W<ShowRestaurantReservationV2> w2 = this.n;
        if (w2 != null) {
            return w2;
        }
        W<ShowRestaurantReservationV2> w3 = new W<>(ShowRestaurantReservationV2.class, this.l.f().G(this.k.f), this.l.e());
        this.n = w3;
        return w3;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    /* JADX INFO: renamed from: m6 */
    public W<TicketReservationV2> getTickets() {
        this.l.e().i();
        W<TicketReservationV2> w2 = this.q;
        if (w2 != null) {
            return w2;
        }
        W<TicketReservationV2> w3 = new W<>(TicketReservationV2.class, this.l.f().G(this.k.i), this.l.e());
        this.q = w3;
        return w3;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    public void oc(W<ShowRestaurantReservationV2> w2) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("showRestaurants")) {
                return;
            }
            if (w2 != null && !w2.w()) {
                M m = (M) this.l.e();
                W<ShowRestaurantReservationV2> w3 = new W<>();
                for (ShowRestaurantReservationV2 showRestaurantReservationV2 : w2) {
                    if (showRestaurantReservationV2 == null || AbstractC1490c0.Wm(showRestaurantReservationV2)) {
                        w3.add(showRestaurantReservationV2);
                    } else {
                        w3.add((ShowRestaurantReservationV2) m.b1(showRestaurantReservationV2, new EnumC1610u[0]));
                    }
                }
                w2 = w3;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.f);
        if (w2 != null && w2.size() == osListG.Y()) {
            int size = w2.size();
            while (i < size) {
                Z z = (ShowRestaurantReservationV2) w2.get(i);
                this.l.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w2 == null) {
            return;
        }
        int size2 = w2.size();
        while (i < size2) {
            Z z2 = (ShowRestaurantReservationV2) w2.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    public void pg(W<NehopsHotelReservation> w2) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("nehopsHotels")) {
                return;
            }
            if (w2 != null && !w2.w()) {
                M m = (M) this.l.e();
                W<NehopsHotelReservation> w3 = new W<>();
                for (NehopsHotelReservation nehopsHotelReservation : w2) {
                    if (nehopsHotelReservation == null || AbstractC1490c0.Wm(nehopsHotelReservation)) {
                        w3.add(nehopsHotelReservation);
                    } else {
                        w3.add((NehopsHotelReservation) m.b1(nehopsHotelReservation, new EnumC1610u[0]));
                    }
                }
                w2 = w3;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.h);
        if (w2 != null && w2.size() == osListG.Y()) {
            int size = w2.size();
            while (i < size) {
                Z z = (NehopsHotelReservation) w2.get(i);
                this.l.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w2 == null) {
            return;
        }
        int size2 = w2.size();
        while (i < size2) {
            Z z2 = (NehopsHotelReservation) w2.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    /* JADX INFO: renamed from: r2 */
    public W<RestaurantReservationV2> getRestaurants() {
        this.l.e().i();
        W<RestaurantReservationV2> w2 = this.m;
        if (w2 != null) {
            return w2;
        }
        W<RestaurantReservationV2> w3 = new W<>(RestaurantReservationV2.class, this.l.f().G(this.k.e), this.l.e());
        this.m = w3;
        return w3;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    /* JADX INFO: renamed from: rm */
    public W<NehopsHotelReservation> getNehopsHotels() {
        this.l.e().i();
        W<NehopsHotelReservation> w2 = this.p;
        if (w2 != null) {
            return w2;
        }
        W<NehopsHotelReservation> w3 = new W<>(NehopsHotelReservation.class, this.l.f().G(this.k.h), this.l.e());
        this.p = w3;
        return w3;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.l;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    public void wi(W<ProgramReservationV2> w2) {
        int i = 0;
        if (this.l.g()) {
            if (!this.l.c() || this.l.d().contains("programs")) {
                return;
            }
            if (w2 != null && !w2.w()) {
                M m = (M) this.l.e();
                W<ProgramReservationV2> w3 = new W<>();
                for (ProgramReservationV2 programReservationV2 : w2) {
                    if (programReservationV2 == null || AbstractC1490c0.Wm(programReservationV2)) {
                        w3.add(programReservationV2);
                    } else {
                        w3.add((ProgramReservationV2) m.b1(programReservationV2, new EnumC1610u[0]));
                    }
                }
                w2 = w3;
            }
        }
        this.l.e().i();
        OsList osListG = this.l.f().G(this.k.n);
        if (w2 != null && w2.size() == osListG.Y()) {
            int size = w2.size();
            while (i < size) {
                Z z = (ProgramReservationV2) w2.get(i);
                this.l.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w2 == null) {
            return;
        }
        int size2 = w2.size();
        while (i < size2) {
            Z z2 = (ProgramReservationV2) w2.get(i);
            this.l.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ReservationHistoriesResponseV2, io.realm.InterfaceC1509f1
    /* JADX INFO: renamed from: xf */
    public W<HotelReservationV2> getHotels() {
        this.l.e().i();
        W<HotelReservationV2> w2 = this.o;
        if (w2 != null) {
            return w2;
        }
        W<HotelReservationV2> w3 = new W<>(HotelReservationV2.class, this.l.f().G(this.k.g), this.l.e());
        this.o = w3;
        return w3;
    }
}
