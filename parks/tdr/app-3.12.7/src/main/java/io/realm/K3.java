package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.Accessibility;
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOutArea;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantCategory;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantPrice;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantType;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_RestaurantRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface K3 {
    void B2(String str);

    /* JADX INFO: renamed from: C */
    String getMapId();

    /* JADX INFO: renamed from: C0 */
    W<Tag> getTags();

    /* JADX INFO: renamed from: D */
    int getSelectedIconRes();

    void D0(W<Announcement> w10);

    /* JADX INFO: renamed from: H0 */
    String getOverview();

    void I0(boolean z10);

    /* JADX INFO: renamed from: I1 */
    RestaurantConditionV5 getCondition();

    void J0(String str);

    void J2(String str);

    /* JADX INFO: renamed from: Ji */
    boolean getPrioritySeating();

    void L0(W<Accessibility> w10);

    void L1(W<RestaurantCategory> w10);

    void La(RestaurantType restaurantType);

    /* JADX INFO: renamed from: M */
    Area getArea();

    void M0(String str);

    void M5(W<RestaurantPrice> w10);

    /* JADX INFO: renamed from: N0 */
    W<Accessibility> getAccessibilities();

    void N2(boolean z10);

    /* JADX INFO: renamed from: O */
    String getThumbnail();

    /* JADX INFO: renamed from: O0 */
    Boolean getPhotoMapFlg();

    void Oa(String str);

    void P(Area area);

    /* JADX INFO: renamed from: Q */
    String getNameKana();

    void R(String str);

    /* JADX INFO: renamed from: R0 */
    W<Announcement> getAnnouncements();

    void S(String str);

    void S0(boolean z10);

    /* JADX INFO: renamed from: T */
    boolean getEntryRequest();

    void T0(Boolean bool);

    void U(W<RealmString> w10);

    /* JADX INFO: renamed from: W */
    String getSponsor();

    void X(String str);

    /* JADX INFO: renamed from: Z */
    W<RealmString> getImages();

    /* JADX INFO: renamed from: a */
    long getId();

    void b(String str);

    void b0(boolean z10);

    /* JADX INFO: renamed from: c */
    String getName();

    /* JADX INFO: renamed from: cd */
    String getMenuUrl();

    void d(long j10);

    /* JADX INFO: renamed from: e */
    long getWeight();

    void e0(String str);

    /* JADX INFO: renamed from: f */
    String getFacilityCode();

    /* JADX INFO: renamed from: f0 */
    boolean getPremierAccess();

    void g(String str);

    /* JADX INFO: renamed from: g0 */
    String getNote();

    void h(String str);

    /* JADX INFO: renamed from: i */
    String getTitle();

    void j(long j10);

    void jm(boolean z10);

    /* JADX INFO: renamed from: k */
    String getParkTypeValue();

    /* JADX INFO: renamed from: k3 */
    W<RestaurantPrice> getPrices();

    void l(String str);

    /* JADX INFO: renamed from: m */
    String getLatitude();

    void m0(W<RealmString> w10);

    /* JADX INFO: renamed from: m3 */
    RestaurantType getType();

    /* JADX INFO: renamed from: n */
    String getLongitude();

    /* JADX INFO: renamed from: n0 */
    W<RealmString> getFilters();

    /* JADX INFO: renamed from: n2 */
    boolean getReservation();

    void o(String str);

    /* JADX INFO: renamed from: o0 */
    boolean getStandbyPass();

    void p(String str);

    void pk(boolean z10);

    void q(String str);

    /* JADX INFO: renamed from: q0 */
    boolean getSouvenirMedal();

    void q3(ParkOutArea parkOutArea);

    /* JADX INFO: renamed from: r */
    String getAnalyticsName();

    void r0(boolean z10);

    /* JADX INFO: renamed from: s */
    boolean getInsideMap();

    void t(boolean z10);

    /* JADX INFO: renamed from: u0 */
    String getLocationCode();

    /* JADX INFO: renamed from: u2 */
    String getOnlineReservationTypeValue();

    /* JADX INFO: renamed from: v */
    int getIconRes();

    /* JADX INFO: renamed from: vg */
    boolean getMobileOrder();

    void w9(RestaurantConditionV5 restaurantConditionV5);

    void x(int i10);

    /* JADX INFO: renamed from: x0 */
    boolean getDummyFacility();

    /* JADX INFO: renamed from: x3 */
    ParkOutArea getParkOutArea();

    void y(int i10);

    void y0(boolean z10);

    void z(String str);

    void z0(W<Tag> w10);

    /* JADX INFO: renamed from: z1 */
    W<RestaurantCategory> getCategories();

    /* JADX INFO: renamed from: z2 */
    String getFacilityCodeForReservation();
}
