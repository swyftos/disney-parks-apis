package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.Station;

/* JADX INFO: renamed from: io.realm.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilitiesResponseV4RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1606t0 {
    void C2(W<Restaurant> w);

    void E2(W<Entertainment> w);

    /* JADX INFO: renamed from: G4 */
    W<ServiceSpot> getServiceSpots();

    void H4(W<SnapPhoto> w);

    void L3(W<Shop> w);

    /* JADX INFO: renamed from: Q1 */
    W<Greeting> getGreetings();

    void V3(W<AttractionV2> w);

    /* JADX INFO: renamed from: cd */
    W<HotelSpot> getHotelSpots();

    void hc(W<HotelSpot> w);

    /* JADX INFO: renamed from: ik */
    W<Station> getStations();

    void k2(W<Greeting> w);

    void k5(W<ServiceSpot> w);

    /* JADX INFO: renamed from: l3 */
    W<Shop> getShops();

    /* JADX INFO: renamed from: p2 */
    W<Entertainment> getEntertainments();

    /* JADX INFO: renamed from: r2 */
    W<Restaurant> getRestaurants();

    void s8(W<Station> w);

    /* JADX INFO: renamed from: v4 */
    W<SnapPhoto> getSnapPhotos();

    /* JADX INFO: renamed from: w3 */
    W<AttractionV2> getAttractions();
}
