package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5;

/* JADX INFO: renamed from: io.realm.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_FacilityConditionResponseV7RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3591u0 {
    void C2(W<RestaurantConditionV5> w10);

    void E2(W<EntertainmentConditionV7> w10);

    void H4(W<SnapPhotoConditionV5> w10);

    void L3(W<ShopConditionV5> w10);

    /* JADX INFO: renamed from: S1 */
    W<GreetingConditionV5> getGreetings();

    void V3(W<AttractionConditionV7> w10);

    void k2(W<GreetingConditionV5> w10);

    /* JADX INFO: renamed from: l3 */
    W<ShopConditionV5> getShops();

    /* JADX INFO: renamed from: p2 */
    W<EntertainmentConditionV7> getEntertainments();

    /* JADX INFO: renamed from: r2 */
    W<RestaurantConditionV5> getRestaurants();

    /* JADX INFO: renamed from: v4 */
    W<SnapPhotoConditionV5> getSnapPhotos();

    /* JADX INFO: renamed from: w3 */
    W<AttractionConditionV7> getAttractions();
}
