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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.Station;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy extends FacilitiesResponseV4 implements io.realm.internal.o, InterfaceC1606t0 {
    private static final OsObjectSchemaInfo u = mn();
    private a j;
    private J<FacilitiesResponseV4> k;
    private W<AttractionV2> l;
    private W<Entertainment> m;
    private W<Greeting> n;
    private W<Shop> o;
    private W<Restaurant> p;
    private W<ServiceSpot> q;
    private W<HotelSpot> r;
    private W<Station> s;
    private W<SnapPhoto> t;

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

        a(OsSchemaInfo osSchemaInfo) {
            super(9);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FacilitiesResponseV4");
            this.e = a("attractions", "attractions", osObjectSchemaInfoB);
            this.f = a("entertainments", "entertainments", osObjectSchemaInfoB);
            this.g = a("greetings", "greetings", osObjectSchemaInfoB);
            this.h = a("shops", "shops", osObjectSchemaInfoB);
            this.i = a("restaurants", "restaurants", osObjectSchemaInfoB);
            this.j = a("serviceSpots", "serviceSpots", osObjectSchemaInfoB);
            this.k = a("hotelSpots", "hotelSpots", osObjectSchemaInfoB);
            this.l = a("stations", "stations", osObjectSchemaInfoB);
            this.m = a("snapPhotos", "snapPhotos", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy() {
        this.k.k();
    }

    public static FacilitiesResponseV4 in(M m, a aVar, FacilitiesResponseV4 facilitiesResponseV4, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(facilitiesResponseV4);
        if (oVar != null) {
            return (FacilitiesResponseV4) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxySn = sn(m, new OsObjectBuilder(m.n1(FacilitiesResponseV4.class), set).o1());
        map.put(facilitiesResponseV4, jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxySn);
        W<AttractionV2> attractions = facilitiesResponseV4.getAttractions();
        if (attractions != null) {
            W<AttractionV2> attractions2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxySn.getAttractions();
            attractions2.clear();
            for (int i = 0; i < attractions.size(); i++) {
                AttractionV2 attractionV2 = attractions.get(i);
                AttractionV2 attractionV3 = (AttractionV2) map.get(attractionV2);
                if (attractionV3 != null) {
                    attractions2.add(attractionV3);
                } else {
                    attractions2.add(jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.qn(m, (jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.a) m.Y().h(AttractionV2.class), attractionV2, z, map, set));
                }
            }
        }
        W<Entertainment> entertainments = facilitiesResponseV4.getEntertainments();
        if (entertainments != null) {
            W<Entertainment> entertainments2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxySn.getEntertainments();
            entertainments2.clear();
            for (int i2 = 0; i2 < entertainments.size(); i2++) {
                Entertainment entertainment = entertainments.get(i2);
                Entertainment entertainment2 = (Entertainment) map.get(entertainment);
                if (entertainment2 != null) {
                    entertainments2.add(entertainment2);
                } else {
                    entertainments2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.vn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.a) m.Y().h(Entertainment.class), entertainment, z, map, set));
                }
            }
        }
        W<Greeting> greetings = facilitiesResponseV4.getGreetings();
        if (greetings != null) {
            W<Greeting> greetings2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxySn.getGreetings();
            greetings2.clear();
            for (int i3 = 0; i3 < greetings.size(); i3++) {
                Greeting greeting = greetings.get(i3);
                Greeting greeting2 = (Greeting) map.get(greeting);
                if (greeting2 != null) {
                    greetings2.add(greeting2);
                } else {
                    greetings2.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.on(m, (jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.a) m.Y().h(Greeting.class), greeting, z, map, set));
                }
            }
        }
        W<Shop> shops = facilitiesResponseV4.getShops();
        if (shops != null) {
            W<Shop> shops2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxySn.getShops();
            shops2.clear();
            for (int i4 = 0; i4 < shops.size(); i4++) {
                Shop shop = shops.get(i4);
                Shop shop2 = (Shop) map.get(shop);
                if (shop2 != null) {
                    shops2.add(shop2);
                } else {
                    shops2.add(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.sn(m, (jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.a) m.Y().h(Shop.class), shop, z, map, set));
                }
            }
        }
        W<Restaurant> restaurants = facilitiesResponseV4.getRestaurants();
        if (restaurants != null) {
            W<Restaurant> restaurants2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxySn.getRestaurants();
            restaurants2.clear();
            for (int i9 = 0; i9 < restaurants.size(); i9++) {
                Restaurant restaurant = restaurants.get(i9);
                Restaurant restaurant2 = (Restaurant) map.get(restaurant);
                if (restaurant2 != null) {
                    restaurants2.add(restaurant2);
                } else {
                    restaurants2.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.wn(m, (jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.a) m.Y().h(Restaurant.class), restaurant, z, map, set));
                }
            }
        }
        W<ServiceSpot> serviceSpots = facilitiesResponseV4.getServiceSpots();
        if (serviceSpots != null) {
            W<ServiceSpot> serviceSpots2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxySn.getServiceSpots();
            serviceSpots2.clear();
            for (int i10 = 0; i10 < serviceSpots.size(); i10++) {
                ServiceSpot serviceSpot = serviceSpots.get(i10);
                ServiceSpot serviceSpot2 = (ServiceSpot) map.get(serviceSpot);
                if (serviceSpot2 != null) {
                    serviceSpots2.add(serviceSpot2);
                } else {
                    serviceSpots2.add(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.on(m, (jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.a) m.Y().h(ServiceSpot.class), serviceSpot, z, map, set));
                }
            }
        }
        W<HotelSpot> hotelSpots = facilitiesResponseV4.getHotelSpots();
        if (hotelSpots != null) {
            W<HotelSpot> hotelSpots2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxySn.getHotelSpots();
            hotelSpots2.clear();
            for (int i11 = 0; i11 < hotelSpots.size(); i11++) {
                HotelSpot hotelSpot = hotelSpots.get(i11);
                HotelSpot hotelSpot2 = (HotelSpot) map.get(hotelSpot);
                if (hotelSpot2 != null) {
                    hotelSpots2.add(hotelSpot2);
                } else {
                    hotelSpots2.add(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.kn(m, (jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.a) m.Y().h(HotelSpot.class), hotelSpot, z, map, set));
                }
            }
        }
        W<Station> stations = facilitiesResponseV4.getStations();
        if (stations != null) {
            W<Station> stations2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxySn.getStations();
            stations2.clear();
            for (int i12 = 0; i12 < stations.size(); i12++) {
                Station station = stations.get(i12);
                Station station2 = (Station) map.get(station);
                if (station2 != null) {
                    stations2.add(station2);
                } else {
                    stations2.add(jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.kn(m, (jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.a) m.Y().h(Station.class), station, z, map, set));
                }
            }
        }
        W<SnapPhoto> snapPhotos = facilitiesResponseV4.getSnapPhotos();
        if (snapPhotos != null) {
            W<SnapPhoto> snapPhotos2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxySn.getSnapPhotos();
            snapPhotos2.clear();
            for (int i13 = 0; i13 < snapPhotos.size(); i13++) {
                SnapPhoto snapPhoto = snapPhotos.get(i13);
                SnapPhoto snapPhoto2 = (SnapPhoto) map.get(snapPhoto);
                if (snapPhoto2 != null) {
                    snapPhotos2.add(snapPhoto2);
                } else {
                    snapPhotos2.add(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.ln(m, (jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.a) m.Y().h(SnapPhoto.class), snapPhoto, z, map, set));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxySn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilitiesResponseV4 jn(M m, a aVar, FacilitiesResponseV4 facilitiesResponseV4, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((facilitiesResponseV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilitiesResponseV4)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilitiesResponseV4;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return facilitiesResponseV4;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(facilitiesResponseV4);
        return z2 != null ? (FacilitiesResponseV4) z2 : in(m, aVar, facilitiesResponseV4, z, map, set);
    }

    public static a kn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FacilitiesResponseV4 ln(FacilitiesResponseV4 facilitiesResponseV4, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FacilitiesResponseV4 facilitiesResponseV5;
        if (i > i2 || facilitiesResponseV4 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(facilitiesResponseV4);
        if (aVar == null) {
            facilitiesResponseV5 = new FacilitiesResponseV4();
            map.put(facilitiesResponseV4, new io.realm.internal.o.a<>(i, facilitiesResponseV5));
        } else {
            if (i >= aVar.a) {
                return (FacilitiesResponseV4) aVar.b;
            }
            FacilitiesResponseV4 facilitiesResponseV6 = (FacilitiesResponseV4) aVar.b;
            aVar.a = i;
            facilitiesResponseV5 = facilitiesResponseV6;
        }
        if (i == i2) {
            facilitiesResponseV5.V3(null);
        } else {
            W<AttractionV2> attractions = facilitiesResponseV4.getAttractions();
            W<AttractionV2> w = new W<>();
            facilitiesResponseV5.V3(w);
            int i3 = i + 1;
            int size = attractions.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.sn(attractions.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            facilitiesResponseV5.E2(null);
        } else {
            W<Entertainment> entertainments = facilitiesResponseV4.getEntertainments();
            W<Entertainment> w2 = new W<>();
            facilitiesResponseV5.E2(w2);
            int i9 = i + 1;
            int size2 = entertainments.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.xn(entertainments.get(i10), i9, i2, map));
            }
        }
        if (i == i2) {
            facilitiesResponseV5.k2(null);
        } else {
            W<Greeting> greetings = facilitiesResponseV4.getGreetings();
            W<Greeting> w3 = new W<>();
            facilitiesResponseV5.k2(w3);
            int i11 = i + 1;
            int size3 = greetings.size();
            for (int i12 = 0; i12 < size3; i12++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.qn(greetings.get(i12), i11, i2, map));
            }
        }
        if (i == i2) {
            facilitiesResponseV5.L3(null);
        } else {
            W<Shop> shops = facilitiesResponseV4.getShops();
            W<Shop> w8 = new W<>();
            facilitiesResponseV5.L3(w8);
            int i13 = i + 1;
            int size4 = shops.size();
            for (int i14 = 0; i14 < size4; i14++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.un(shops.get(i14), i13, i2, map));
            }
        }
        if (i == i2) {
            facilitiesResponseV5.C2(null);
        } else {
            W<Restaurant> restaurants = facilitiesResponseV4.getRestaurants();
            W<Restaurant> w9 = new W<>();
            facilitiesResponseV5.C2(w9);
            int i15 = i + 1;
            int size5 = restaurants.size();
            for (int i16 = 0; i16 < size5; i16++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.yn(restaurants.get(i16), i15, i2, map));
            }
        }
        if (i == i2) {
            facilitiesResponseV5.k5(null);
        } else {
            W<ServiceSpot> serviceSpots = facilitiesResponseV4.getServiceSpots();
            W<ServiceSpot> w10 = new W<>();
            facilitiesResponseV5.k5(w10);
            int i17 = i + 1;
            int size6 = serviceSpots.size();
            for (int i18 = 0; i18 < size6; i18++) {
                w10.add(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.qn(serviceSpots.get(i18), i17, i2, map));
            }
        }
        if (i == i2) {
            facilitiesResponseV5.hc(null);
        } else {
            W<HotelSpot> hotelSpots = facilitiesResponseV4.getHotelSpots();
            W<HotelSpot> w11 = new W<>();
            facilitiesResponseV5.hc(w11);
            int i19 = i + 1;
            int size7 = hotelSpots.size();
            for (int i20 = 0; i20 < size7; i20++) {
                w11.add(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.mn(hotelSpots.get(i20), i19, i2, map));
            }
        }
        if (i == i2) {
            facilitiesResponseV5.s8(null);
        } else {
            W<Station> stations = facilitiesResponseV4.getStations();
            W<Station> w12 = new W<>();
            facilitiesResponseV5.s8(w12);
            int i21 = i + 1;
            int size8 = stations.size();
            for (int i22 = 0; i22 < size8; i22++) {
                w12.add(jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.mn(stations.get(i22), i21, i2, map));
            }
        }
        if (i == i2) {
            facilitiesResponseV5.H4(null);
            return facilitiesResponseV5;
        }
        W<SnapPhoto> snapPhotos = facilitiesResponseV4.getSnapPhotos();
        W<SnapPhoto> w13 = new W<>();
        facilitiesResponseV5.H4(w13);
        int i23 = i + 1;
        int size9 = snapPhotos.size();
        for (int i24 = 0; i24 < size9; i24++) {
            w13.add(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.nn(snapPhotos.get(i24), i23, i2, map));
        }
        return facilitiesResponseV5;
    }

    private static OsObjectSchemaInfo mn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FacilitiesResponseV4", false, 9, 0);
        RealmFieldType realmFieldType = RealmFieldType.LIST;
        bVar.a("", "attractions", realmFieldType, "AttractionV2");
        bVar.a("", "entertainments", realmFieldType, "Entertainment");
        bVar.a("", "greetings", realmFieldType, "Greeting");
        bVar.a("", "shops", realmFieldType, "Shop");
        bVar.a("", "restaurants", realmFieldType, "Restaurant");
        bVar.a("", "serviceSpots", realmFieldType, "ServiceSpot");
        bVar.a("", "hotelSpots", realmFieldType, "HotelSpot");
        bVar.a("", "stations", realmFieldType, "Station");
        bVar.a("", "snapPhotos", realmFieldType, "SnapPhoto");
        return bVar.d();
    }

    public static OsObjectSchemaInfo nn() {
        return u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, FacilitiesResponseV4 facilitiesResponseV4, Map<Z, Long> map) {
        if ((facilitiesResponseV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilitiesResponseV4)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilitiesResponseV4;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilitiesResponseV4.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilitiesResponseV4.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilitiesResponseV4, Long.valueOf(jCreateRow));
        W<AttractionV2> attractions = facilitiesResponseV4.getAttractions();
        if (attractions != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (AttractionV2 attractionV2 : attractions) {
                Long lValueOf = map.get(attractionV2);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.vn(m, attractionV2, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        W<Entertainment> entertainments = facilitiesResponseV4.getEntertainments();
        if (entertainments != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (Entertainment entertainment : entertainments) {
                Long lValueOf2 = map.get(entertainment);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.An(m, entertainment, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        W<Greeting> greetings = facilitiesResponseV4.getGreetings();
        if (greetings != null) {
            OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
            for (Greeting greeting : greetings) {
                Long lValueOf3 = map.get(greeting);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.tn(m, greeting, map));
                }
                osList3.k(lValueOf3.longValue());
            }
        }
        W<Shop> shops = facilitiesResponseV4.getShops();
        if (shops != null) {
            OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
            for (Shop shop : shops) {
                Long lValueOf4 = map.get(shop);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.xn(m, shop, map));
                }
                osList4.k(lValueOf4.longValue());
            }
        }
        W<Restaurant> restaurants = facilitiesResponseV4.getRestaurants();
        if (restaurants != null) {
            OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
            for (Restaurant restaurant : restaurants) {
                Long lValueOf5 = map.get(restaurant);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Bn(m, restaurant, map));
                }
                osList5.k(lValueOf5.longValue());
            }
        }
        W<ServiceSpot> serviceSpots = facilitiesResponseV4.getServiceSpots();
        if (serviceSpots != null) {
            OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
            for (ServiceSpot serviceSpot : serviceSpots) {
                Long lValueOf6 = map.get(serviceSpot);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.tn(m, serviceSpot, map));
                }
                osList6.k(lValueOf6.longValue());
            }
        }
        W<HotelSpot> hotelSpots = facilitiesResponseV4.getHotelSpots();
        if (hotelSpots != null) {
            OsList osList7 = new OsList(tableN1.v(jCreateRow), aVar.k);
            for (HotelSpot hotelSpot : hotelSpots) {
                Long lValueOf7 = map.get(hotelSpot);
                if (lValueOf7 == null) {
                    lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.pn(m, hotelSpot, map));
                }
                osList7.k(lValueOf7.longValue());
            }
        }
        W<Station> stations = facilitiesResponseV4.getStations();
        if (stations != null) {
            OsList osList8 = new OsList(tableN1.v(jCreateRow), aVar.l);
            for (Station station : stations) {
                Long lValueOf8 = map.get(station);
                if (lValueOf8 == null) {
                    lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.pn(m, station, map));
                }
                osList8.k(lValueOf8.longValue());
            }
        }
        W<SnapPhoto> snapPhotos = facilitiesResponseV4.getSnapPhotos();
        if (snapPhotos != null) {
            OsList osList9 = new OsList(tableN1.v(jCreateRow), aVar.m);
            for (SnapPhoto snapPhoto : snapPhotos) {
                Long lValueOf9 = map.get(snapPhoto);
                if (lValueOf9 == null) {
                    lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.qn(m, snapPhoto, map));
                }
                osList9.k(lValueOf9.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilitiesResponseV4.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilitiesResponseV4.class);
        while (it.hasNext()) {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) it.next();
            if (!map.containsKey(facilitiesResponseV4)) {
                if ((facilitiesResponseV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilitiesResponseV4)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilitiesResponseV4;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilitiesResponseV4, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilitiesResponseV4, Long.valueOf(jCreateRow));
                W<AttractionV2> attractions = facilitiesResponseV4.getAttractions();
                if (attractions != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (AttractionV2 attractionV2 : attractions) {
                        Long lValueOf = map.get(attractionV2);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.vn(m, attractionV2, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                W<Entertainment> entertainments = facilitiesResponseV4.getEntertainments();
                if (entertainments != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (Entertainment entertainment : entertainments) {
                        Long lValueOf2 = map.get(entertainment);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.An(m, entertainment, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
                W<Greeting> greetings = facilitiesResponseV4.getGreetings();
                if (greetings != null) {
                    OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
                    for (Greeting greeting : greetings) {
                        Long lValueOf3 = map.get(greeting);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.tn(m, greeting, map));
                        }
                        osList3.k(lValueOf3.longValue());
                    }
                }
                W<Shop> shops = facilitiesResponseV4.getShops();
                if (shops != null) {
                    OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
                    for (Shop shop : shops) {
                        Long lValueOf4 = map.get(shop);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.xn(m, shop, map));
                        }
                        osList4.k(lValueOf4.longValue());
                    }
                }
                W<Restaurant> restaurants = facilitiesResponseV4.getRestaurants();
                if (restaurants != null) {
                    OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
                    for (Restaurant restaurant : restaurants) {
                        Long lValueOf5 = map.get(restaurant);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Bn(m, restaurant, map));
                        }
                        osList5.k(lValueOf5.longValue());
                    }
                }
                W<ServiceSpot> serviceSpots = facilitiesResponseV4.getServiceSpots();
                if (serviceSpots != null) {
                    OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
                    for (ServiceSpot serviceSpot : serviceSpots) {
                        Long lValueOf6 = map.get(serviceSpot);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.tn(m, serviceSpot, map));
                        }
                        osList6.k(lValueOf6.longValue());
                    }
                }
                W<HotelSpot> hotelSpots = facilitiesResponseV4.getHotelSpots();
                if (hotelSpots != null) {
                    OsList osList7 = new OsList(tableN1.v(jCreateRow), aVar.k);
                    for (HotelSpot hotelSpot : hotelSpots) {
                        Long lValueOf7 = map.get(hotelSpot);
                        if (lValueOf7 == null) {
                            lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.pn(m, hotelSpot, map));
                        }
                        osList7.k(lValueOf7.longValue());
                    }
                }
                W<Station> stations = facilitiesResponseV4.getStations();
                if (stations != null) {
                    OsList osList8 = new OsList(tableN1.v(jCreateRow), aVar.l);
                    for (Station station : stations) {
                        Long lValueOf8 = map.get(station);
                        if (lValueOf8 == null) {
                            lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.pn(m, station, map));
                        }
                        osList8.k(lValueOf8.longValue());
                    }
                }
                W<SnapPhoto> snapPhotos = facilitiesResponseV4.getSnapPhotos();
                if (snapPhotos != null) {
                    OsList osList9 = new OsList(tableN1.v(jCreateRow), aVar.m);
                    for (SnapPhoto snapPhoto : snapPhotos) {
                        Long lValueOf9 = map.get(snapPhoto);
                        if (lValueOf9 == null) {
                            lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.qn(m, snapPhoto, map));
                        }
                        osList9.k(lValueOf9.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long qn(M m, FacilitiesResponseV4 facilitiesResponseV4, Map<Z, Long> map) {
        if ((facilitiesResponseV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilitiesResponseV4)) {
            io.realm.internal.o oVar = (io.realm.internal.o) facilitiesResponseV4;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FacilitiesResponseV4.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilitiesResponseV4.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(facilitiesResponseV4, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<AttractionV2> attractions = facilitiesResponseV4.getAttractions();
        if (attractions == null || attractions.size() != osList.Y()) {
            osList.K();
            if (attractions != null) {
                for (AttractionV2 attractionV2 : attractions) {
                    Long lValueOf = map.get(attractionV2);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.xn(m, attractionV2, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = attractions.size();
            for (int i = 0; i < size; i++) {
                AttractionV2 attractionV3 = attractions.get(i);
                Long lValueOf2 = map.get(attractionV3);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.xn(m, attractionV3, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<Entertainment> entertainments = facilitiesResponseV4.getEntertainments();
        if (entertainments == null || entertainments.size() != osList2.Y()) {
            osList2.K();
            if (entertainments != null) {
                for (Entertainment entertainment : entertainments) {
                    Long lValueOf3 = map.get(entertainment);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Cn(m, entertainment, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = entertainments.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Entertainment entertainment2 = entertainments.get(i2);
                Long lValueOf4 = map.get(entertainment2);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Cn(m, entertainment2, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
        W<Greeting> greetings = facilitiesResponseV4.getGreetings();
        if (greetings == null || greetings.size() != osList3.Y()) {
            osList3.K();
            if (greetings != null) {
                for (Greeting greeting : greetings) {
                    Long lValueOf5 = map.get(greeting);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.vn(m, greeting, map));
                    }
                    osList3.k(lValueOf5.longValue());
                }
            }
        } else {
            int size3 = greetings.size();
            for (int i3 = 0; i3 < size3; i3++) {
                Greeting greeting2 = greetings.get(i3);
                Long lValueOf6 = map.get(greeting2);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.vn(m, greeting2, map));
                }
                osList3.V(i3, lValueOf6.longValue());
            }
        }
        OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<Shop> shops = facilitiesResponseV4.getShops();
        if (shops == null || shops.size() != osList4.Y()) {
            osList4.K();
            if (shops != null) {
                for (Shop shop : shops) {
                    Long lValueOf7 = map.get(shop);
                    if (lValueOf7 == null) {
                        lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.zn(m, shop, map));
                    }
                    osList4.k(lValueOf7.longValue());
                }
            }
        } else {
            int size4 = shops.size();
            for (int i4 = 0; i4 < size4; i4++) {
                Shop shop2 = shops.get(i4);
                Long lValueOf8 = map.get(shop2);
                if (lValueOf8 == null) {
                    lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.zn(m, shop2, map));
                }
                osList4.V(i4, lValueOf8.longValue());
            }
        }
        OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
        W<Restaurant> restaurants = facilitiesResponseV4.getRestaurants();
        if (restaurants == null || restaurants.size() != osList5.Y()) {
            osList5.K();
            if (restaurants != null) {
                for (Restaurant restaurant : restaurants) {
                    Long lValueOf9 = map.get(restaurant);
                    if (lValueOf9 == null) {
                        lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Dn(m, restaurant, map));
                    }
                    osList5.k(lValueOf9.longValue());
                }
            }
        } else {
            int size5 = restaurants.size();
            for (int i9 = 0; i9 < size5; i9++) {
                Restaurant restaurant2 = restaurants.get(i9);
                Long lValueOf10 = map.get(restaurant2);
                if (lValueOf10 == null) {
                    lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Dn(m, restaurant2, map));
                }
                osList5.V(i9, lValueOf10.longValue());
            }
        }
        OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
        W<ServiceSpot> serviceSpots = facilitiesResponseV4.getServiceSpots();
        if (serviceSpots == null || serviceSpots.size() != osList6.Y()) {
            osList6.K();
            if (serviceSpots != null) {
                for (ServiceSpot serviceSpot : serviceSpots) {
                    Long lValueOf11 = map.get(serviceSpot);
                    if (lValueOf11 == null) {
                        lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.vn(m, serviceSpot, map));
                    }
                    osList6.k(lValueOf11.longValue());
                }
            }
        } else {
            int size6 = serviceSpots.size();
            for (int i10 = 0; i10 < size6; i10++) {
                ServiceSpot serviceSpot2 = serviceSpots.get(i10);
                Long lValueOf12 = map.get(serviceSpot2);
                if (lValueOf12 == null) {
                    lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.vn(m, serviceSpot2, map));
                }
                osList6.V(i10, lValueOf12.longValue());
            }
        }
        OsList osList7 = new OsList(tableN1.v(jCreateRow), aVar.k);
        W<HotelSpot> hotelSpots = facilitiesResponseV4.getHotelSpots();
        if (hotelSpots == null || hotelSpots.size() != osList7.Y()) {
            osList7.K();
            if (hotelSpots != null) {
                for (HotelSpot hotelSpot : hotelSpots) {
                    Long lValueOf13 = map.get(hotelSpot);
                    if (lValueOf13 == null) {
                        lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.rn(m, hotelSpot, map));
                    }
                    osList7.k(lValueOf13.longValue());
                }
            }
        } else {
            int size7 = hotelSpots.size();
            for (int i11 = 0; i11 < size7; i11++) {
                HotelSpot hotelSpot2 = hotelSpots.get(i11);
                Long lValueOf14 = map.get(hotelSpot2);
                if (lValueOf14 == null) {
                    lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.rn(m, hotelSpot2, map));
                }
                osList7.V(i11, lValueOf14.longValue());
            }
        }
        OsList osList8 = new OsList(tableN1.v(jCreateRow), aVar.l);
        W<Station> stations = facilitiesResponseV4.getStations();
        if (stations == null || stations.size() != osList8.Y()) {
            osList8.K();
            if (stations != null) {
                for (Station station : stations) {
                    Long lValueOf15 = map.get(station);
                    if (lValueOf15 == null) {
                        lValueOf15 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.rn(m, station, map));
                    }
                    osList8.k(lValueOf15.longValue());
                }
            }
        } else {
            int size8 = stations.size();
            for (int i12 = 0; i12 < size8; i12++) {
                Station station2 = stations.get(i12);
                Long lValueOf16 = map.get(station2);
                if (lValueOf16 == null) {
                    lValueOf16 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.rn(m, station2, map));
                }
                osList8.V(i12, lValueOf16.longValue());
            }
        }
        OsList osList9 = new OsList(tableN1.v(jCreateRow), aVar.m);
        W<SnapPhoto> snapPhotos = facilitiesResponseV4.getSnapPhotos();
        if (snapPhotos == null || snapPhotos.size() != osList9.Y()) {
            osList9.K();
            if (snapPhotos != null) {
                for (SnapPhoto snapPhoto : snapPhotos) {
                    Long lValueOf17 = map.get(snapPhoto);
                    if (lValueOf17 == null) {
                        lValueOf17 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.sn(m, snapPhoto, map));
                    }
                    osList9.k(lValueOf17.longValue());
                }
            }
        } else {
            int size9 = snapPhotos.size();
            for (int i13 = 0; i13 < size9; i13++) {
                SnapPhoto snapPhoto2 = snapPhotos.get(i13);
                Long lValueOf18 = map.get(snapPhoto2);
                if (lValueOf18 == null) {
                    lValueOf18 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.sn(m, snapPhoto2, map));
                }
                osList9.V(i13, lValueOf18.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void rn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FacilitiesResponseV4.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FacilitiesResponseV4.class);
        while (it.hasNext()) {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) it.next();
            if (!map.containsKey(facilitiesResponseV4)) {
                if ((facilitiesResponseV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(facilitiesResponseV4)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) facilitiesResponseV4;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(facilitiesResponseV4, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(facilitiesResponseV4, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<AttractionV2> attractions = facilitiesResponseV4.getAttractions();
                if (attractions == null || attractions.size() != osList.Y()) {
                    osList.K();
                    if (attractions != null) {
                        for (AttractionV2 attractionV2 : attractions) {
                            Long lValueOf = map.get(attractionV2);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.xn(m, attractionV2, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = attractions.size();
                    for (int i = 0; i < size; i++) {
                        AttractionV2 attractionV3 = attractions.get(i);
                        Long lValueOf2 = map.get(attractionV3);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_AttractionV2RealmProxy.xn(m, attractionV3, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<Entertainment> entertainments = facilitiesResponseV4.getEntertainments();
                if (entertainments == null || entertainments.size() != osList2.Y()) {
                    osList2.K();
                    if (entertainments != null) {
                        for (Entertainment entertainment : entertainments) {
                            Long lValueOf3 = map.get(entertainment);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Cn(m, entertainment, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = entertainments.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        Entertainment entertainment2 = entertainments.get(i2);
                        Long lValueOf4 = map.get(entertainment2);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntertainmentRealmProxy.Cn(m, entertainment2, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                    }
                }
                OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.g);
                W<Greeting> greetings = facilitiesResponseV4.getGreetings();
                if (greetings == null || greetings.size() != osList3.Y()) {
                    osList3.K();
                    if (greetings != null) {
                        for (Greeting greeting : greetings) {
                            Long lValueOf5 = map.get(greeting);
                            if (lValueOf5 == null) {
                                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.vn(m, greeting, map));
                            }
                            osList3.k(lValueOf5.longValue());
                        }
                    }
                } else {
                    int size3 = greetings.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        Greeting greeting2 = greetings.get(i3);
                        Long lValueOf6 = map.get(greeting2);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_GreetingRealmProxy.vn(m, greeting2, map));
                        }
                        osList3.V(i3, lValueOf6.longValue());
                    }
                }
                OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<Shop> shops = facilitiesResponseV4.getShops();
                if (shops == null || shops.size() != osList4.Y()) {
                    osList4.K();
                    if (shops != null) {
                        for (Shop shop : shops) {
                            Long lValueOf7 = map.get(shop);
                            if (lValueOf7 == null) {
                                lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.zn(m, shop, map));
                            }
                            osList4.k(lValueOf7.longValue());
                        }
                    }
                } else {
                    int size4 = shops.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        Shop shop2 = shops.get(i4);
                        Long lValueOf8 = map.get(shop2);
                        if (lValueOf8 == null) {
                            lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ShopRealmProxy.zn(m, shop2, map));
                        }
                        osList4.V(i4, lValueOf8.longValue());
                    }
                }
                OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.i);
                W<Restaurant> restaurants = facilitiesResponseV4.getRestaurants();
                if (restaurants == null || restaurants.size() != osList5.Y()) {
                    osList5.K();
                    if (restaurants != null) {
                        for (Restaurant restaurant : restaurants) {
                            Long lValueOf9 = map.get(restaurant);
                            if (lValueOf9 == null) {
                                lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Dn(m, restaurant, map));
                            }
                            osList5.k(lValueOf9.longValue());
                        }
                    }
                } else {
                    int size5 = restaurants.size();
                    for (int i9 = 0; i9 < size5; i9++) {
                        Restaurant restaurant2 = restaurants.get(i9);
                        Long lValueOf10 = map.get(restaurant2);
                        if (lValueOf10 == null) {
                            lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxy.Dn(m, restaurant2, map));
                        }
                        osList5.V(i9, lValueOf10.longValue());
                    }
                }
                OsList osList6 = new OsList(tableN1.v(jCreateRow), aVar.j);
                W<ServiceSpot> serviceSpots = facilitiesResponseV4.getServiceSpots();
                if (serviceSpots == null || serviceSpots.size() != osList6.Y()) {
                    osList6.K();
                    if (serviceSpots != null) {
                        for (ServiceSpot serviceSpot : serviceSpots) {
                            Long lValueOf11 = map.get(serviceSpot);
                            if (lValueOf11 == null) {
                                lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.vn(m, serviceSpot, map));
                            }
                            osList6.k(lValueOf11.longValue());
                        }
                    }
                } else {
                    int size6 = serviceSpots.size();
                    for (int i10 = 0; i10 < size6; i10++) {
                        ServiceSpot serviceSpot2 = serviceSpots.get(i10);
                        Long lValueOf12 = map.get(serviceSpot2);
                        if (lValueOf12 == null) {
                            lValueOf12 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotRealmProxy.vn(m, serviceSpot2, map));
                        }
                        osList6.V(i10, lValueOf12.longValue());
                    }
                }
                OsList osList7 = new OsList(tableN1.v(jCreateRow), aVar.k);
                W<HotelSpot> hotelSpots = facilitiesResponseV4.getHotelSpots();
                if (hotelSpots == null || hotelSpots.size() != osList7.Y()) {
                    osList7.K();
                    if (hotelSpots != null) {
                        for (HotelSpot hotelSpot : hotelSpots) {
                            Long lValueOf13 = map.get(hotelSpot);
                            if (lValueOf13 == null) {
                                lValueOf13 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.rn(m, hotelSpot, map));
                            }
                            osList7.k(lValueOf13.longValue());
                        }
                    }
                } else {
                    int size7 = hotelSpots.size();
                    for (int i11 = 0; i11 < size7; i11++) {
                        HotelSpot hotelSpot2 = hotelSpots.get(i11);
                        Long lValueOf14 = map.get(hotelSpot2);
                        if (lValueOf14 == null) {
                            lValueOf14 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelSpotRealmProxy.rn(m, hotelSpot2, map));
                        }
                        osList7.V(i11, lValueOf14.longValue());
                    }
                }
                OsList osList8 = new OsList(tableN1.v(jCreateRow), aVar.l);
                W<Station> stations = facilitiesResponseV4.getStations();
                if (stations == null || stations.size() != osList8.Y()) {
                    osList8.K();
                    if (stations != null) {
                        for (Station station : stations) {
                            Long lValueOf15 = map.get(station);
                            if (lValueOf15 == null) {
                                lValueOf15 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.rn(m, station, map));
                            }
                            osList8.k(lValueOf15.longValue());
                        }
                    }
                } else {
                    int size8 = stations.size();
                    for (int i12 = 0; i12 < size8; i12++) {
                        Station station2 = stations.get(i12);
                        Long lValueOf16 = map.get(station2);
                        if (lValueOf16 == null) {
                            lValueOf16 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_StationRealmProxy.rn(m, station2, map));
                        }
                        osList8.V(i12, lValueOf16.longValue());
                    }
                }
                OsList osList9 = new OsList(tableN1.v(jCreateRow), aVar.m);
                W<SnapPhoto> snapPhotos = facilitiesResponseV4.getSnapPhotos();
                if (snapPhotos == null || snapPhotos.size() != osList9.Y()) {
                    osList9.K();
                    if (snapPhotos != null) {
                        for (SnapPhoto snapPhoto : snapPhotos) {
                            Long lValueOf17 = map.get(snapPhoto);
                            if (lValueOf17 == null) {
                                lValueOf17 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.sn(m, snapPhoto, map));
                            }
                            osList9.k(lValueOf17.longValue());
                        }
                    }
                } else {
                    int size9 = snapPhotos.size();
                    for (int i13 = 0; i13 < size9; i13++) {
                        SnapPhoto snapPhoto2 = snapPhotos.get(i13);
                        Long lValueOf18 = map.get(snapPhoto2);
                        if (lValueOf18 == null) {
                            lValueOf18 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoRealmProxy.sn(m, snapPhoto2, map));
                        }
                        osList9.V(i13, lValueOf18.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy sn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FacilitiesResponseV4.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_facilitiesresponsev4realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    public void C2(W<Restaurant> w) {
        int i = 0;
        if (this.k.g()) {
            if (!this.k.c() || this.k.d().contains("restaurants")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.k.e();
                W<Restaurant> w2 = new W<>();
                for (Restaurant restaurant : w) {
                    if (restaurant == null || AbstractC1490c0.Wm(restaurant)) {
                        w2.add(restaurant);
                    } else {
                        w2.add((Restaurant) m.b1(restaurant, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.k.e().i();
        OsList osListG = this.k.f().G(this.j.i);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Restaurant) w.get(i);
                this.k.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (Restaurant) w.get(i);
            this.k.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    public void E2(W<Entertainment> w) {
        int i = 0;
        if (this.k.g()) {
            if (!this.k.c() || this.k.d().contains("entertainments")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.k.e();
                W<Entertainment> w2 = new W<>();
                for (Entertainment entertainment : w) {
                    if (entertainment == null || AbstractC1490c0.Wm(entertainment)) {
                        w2.add(entertainment);
                    } else {
                        w2.add((Entertainment) m.b1(entertainment, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.k.e().i();
        OsList osListG = this.k.f().G(this.j.f);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Entertainment) w.get(i);
                this.k.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (Entertainment) w.get(i);
            this.k.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    /* JADX INFO: renamed from: G4 */
    public W<ServiceSpot> getServiceSpots() {
        this.k.e().i();
        W<ServiceSpot> w = this.q;
        if (w != null) {
            return w;
        }
        W<ServiceSpot> w2 = new W<>(ServiceSpot.class, this.k.f().G(this.j.j), this.k.e());
        this.q = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    public void H4(W<SnapPhoto> w) {
        int i = 0;
        if (this.k.g()) {
            if (!this.k.c() || this.k.d().contains("snapPhotos")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.k.e();
                W<SnapPhoto> w2 = new W<>();
                for (SnapPhoto snapPhoto : w) {
                    if (snapPhoto == null || AbstractC1490c0.Wm(snapPhoto)) {
                        w2.add(snapPhoto);
                    } else {
                        w2.add((SnapPhoto) m.b1(snapPhoto, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.k.e().i();
        OsList osListG = this.k.f().G(this.j.m);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (SnapPhoto) w.get(i);
                this.k.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (SnapPhoto) w.get(i);
            this.k.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.k != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.j = (a) dVar.c();
        J<FacilitiesResponseV4> j = new J<>(this);
        this.k = j;
        j.m(dVar.e());
        this.k.n(dVar.f());
        this.k.j(dVar.b());
        this.k.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    public void L3(W<Shop> w) {
        int i = 0;
        if (this.k.g()) {
            if (!this.k.c() || this.k.d().contains("shops")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.k.e();
                W<Shop> w2 = new W<>();
                for (Shop shop : w) {
                    if (shop == null || AbstractC1490c0.Wm(shop)) {
                        w2.add(shop);
                    } else {
                        w2.add((Shop) m.b1(shop, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.k.e().i();
        OsList osListG = this.k.f().G(this.j.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Shop) w.get(i);
                this.k.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (Shop) w.get(i);
            this.k.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    /* JADX INFO: renamed from: Q1 */
    public W<Greeting> getGreetings() {
        this.k.e().i();
        W<Greeting> w = this.n;
        if (w != null) {
            return w;
        }
        W<Greeting> w2 = new W<>(Greeting.class, this.k.f().G(this.j.g), this.k.e());
        this.n = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    public void V3(W<AttractionV2> w) {
        int i = 0;
        if (this.k.g()) {
            if (!this.k.c() || this.k.d().contains("attractions")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.k.e();
                W<AttractionV2> w2 = new W<>();
                for (AttractionV2 attractionV2 : w) {
                    if (attractionV2 == null || AbstractC1490c0.Wm(attractionV2)) {
                        w2.add(attractionV2);
                    } else {
                        w2.add((AttractionV2) m.b1(attractionV2, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.k.e().i();
        OsList osListG = this.k.f().G(this.j.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (AttractionV2) w.get(i);
                this.k.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (AttractionV2) w.get(i);
            this.k.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    /* JADX INFO: renamed from: cd */
    public W<HotelSpot> getHotelSpots() {
        this.k.e().i();
        W<HotelSpot> w = this.r;
        if (w != null) {
            return w;
        }
        W<HotelSpot> w2 = new W<>(HotelSpot.class, this.k.f().G(this.j.k), this.k.e());
        this.r = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    public void hc(W<HotelSpot> w) {
        int i = 0;
        if (this.k.g()) {
            if (!this.k.c() || this.k.d().contains("hotelSpots")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.k.e();
                W<HotelSpot> w2 = new W<>();
                for (HotelSpot hotelSpot : w) {
                    if (hotelSpot == null || AbstractC1490c0.Wm(hotelSpot)) {
                        w2.add(hotelSpot);
                    } else {
                        w2.add((HotelSpot) m.b1(hotelSpot, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.k.e().i();
        OsList osListG = this.k.f().G(this.j.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (HotelSpot) w.get(i);
                this.k.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (HotelSpot) w.get(i);
            this.k.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    /* JADX INFO: renamed from: ik */
    public W<Station> getStations() {
        this.k.e().i();
        W<Station> w = this.s;
        if (w != null) {
            return w;
        }
        W<Station> w2 = new W<>(Station.class, this.k.f().G(this.j.l), this.k.e());
        this.s = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    public void k2(W<Greeting> w) {
        int i = 0;
        if (this.k.g()) {
            if (!this.k.c() || this.k.d().contains("greetings")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.k.e();
                W<Greeting> w2 = new W<>();
                for (Greeting greeting : w) {
                    if (greeting == null || AbstractC1490c0.Wm(greeting)) {
                        w2.add(greeting);
                    } else {
                        w2.add((Greeting) m.b1(greeting, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.k.e().i();
        OsList osListG = this.k.f().G(this.j.g);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Greeting) w.get(i);
                this.k.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (Greeting) w.get(i);
            this.k.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    public void k5(W<ServiceSpot> w) {
        int i = 0;
        if (this.k.g()) {
            if (!this.k.c() || this.k.d().contains("serviceSpots")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.k.e();
                W<ServiceSpot> w2 = new W<>();
                for (ServiceSpot serviceSpot : w) {
                    if (serviceSpot == null || AbstractC1490c0.Wm(serviceSpot)) {
                        w2.add(serviceSpot);
                    } else {
                        w2.add((ServiceSpot) m.b1(serviceSpot, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.k.e().i();
        OsList osListG = this.k.f().G(this.j.j);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (ServiceSpot) w.get(i);
                this.k.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (ServiceSpot) w.get(i);
            this.k.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    /* JADX INFO: renamed from: l3 */
    public W<Shop> getShops() {
        this.k.e().i();
        W<Shop> w = this.o;
        if (w != null) {
            return w;
        }
        W<Shop> w2 = new W<>(Shop.class, this.k.f().G(this.j.h), this.k.e());
        this.o = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    /* JADX INFO: renamed from: p2 */
    public W<Entertainment> getEntertainments() {
        this.k.e().i();
        W<Entertainment> w = this.m;
        if (w != null) {
            return w;
        }
        W<Entertainment> w2 = new W<>(Entertainment.class, this.k.f().G(this.j.f), this.k.e());
        this.m = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    /* JADX INFO: renamed from: r2 */
    public W<Restaurant> getRestaurants() {
        this.k.e().i();
        W<Restaurant> w = this.p;
        if (w != null) {
            return w;
        }
        W<Restaurant> w2 = new W<>(Restaurant.class, this.k.f().G(this.j.i), this.k.e());
        this.p = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    public void s8(W<Station> w) {
        int i = 0;
        if (this.k.g()) {
            if (!this.k.c() || this.k.d().contains("stations")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.k.e();
                W<Station> w2 = new W<>();
                for (Station station : w) {
                    if (station == null || AbstractC1490c0.Wm(station)) {
                        w2.add(station);
                    } else {
                        w2.add((Station) m.b1(station, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.k.e().i();
        OsList osListG = this.k.f().G(this.j.l);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Station) w.get(i);
                this.k.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (Station) w.get(i);
            this.k.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    /* JADX INFO: renamed from: v4 */
    public W<SnapPhoto> getSnapPhotos() {
        this.k.e().i();
        W<SnapPhoto> w = this.t;
        if (w != null) {
            return w;
        }
        W<SnapPhoto> w2 = new W<>(SnapPhoto.class, this.k.f().G(this.j.m), this.k.e());
        this.t = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4, io.realm.InterfaceC1606t0
    /* JADX INFO: renamed from: w3 */
    public W<AttractionV2> getAttractions() {
        this.k.e().i();
        W<AttractionV2> w = this.l;
        if (w != null) {
            return w;
        }
        W<AttractionV2> w2 = new W<>(AttractionV2.class, this.k.f().G(this.j.e), this.k.e());
        this.l = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.k;
    }
}
