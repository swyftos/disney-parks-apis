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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface G3 {
    void B2(String str);

    /* JADX INFO: renamed from: C */
    String getMapId();

    /* JADX INFO: renamed from: C0 */
    W<Tag> getTags();

    void Ca(RestaurantType restaurantType);

    /* JADX INFO: renamed from: D */
    int getSelectedIconRes();

    void D0(W<Announcement> w);

    void Fa(String str);

    /* JADX INFO: renamed from: G1 */
    RestaurantConditionV5 getCondition();

    void Gl(boolean z);

    /* JADX INFO: renamed from: H0 */
    String getOverview();

    void I0(boolean z);

    void J0(String str);

    void J1(W<RestaurantCategory> w);

    void J2(String str);

    void L0(W<Accessibility> w);

    /* JADX INFO: renamed from: M */
    Area getArea();

    void M0(String str);

    void M5(W<RestaurantPrice> w);

    /* JADX INFO: renamed from: N0 */
    W<Accessibility> getAccessibilities();

    void N2(boolean z);

    /* JADX INFO: renamed from: O */
    String getThumbnail();

    /* JADX INFO: renamed from: O0 */
    Boolean getPhotoMapFlg();

    void P(Area area);

    /* JADX INFO: renamed from: Pc */
    String getMenuUrl();

    void Pj(boolean z);

    /* JADX INFO: renamed from: Q */
    String getNameKana();

    void R(String str);

    /* JADX INFO: renamed from: R0 */
    W<Announcement> getAnnouncements();

    void S(String str);

    void S0(boolean z);

    /* JADX INFO: renamed from: T */
    boolean getEntryRequest();

    void T0(Boolean bool);

    void U(W<RealmString> w);

    /* JADX INFO: renamed from: W */
    String getSponsor();

    void X(String str);

    /* JADX INFO: renamed from: Z */
    W<RealmString> getImages();

    /* JADX INFO: renamed from: a */
    long getId();

    void b(String str);

    void b0(boolean z);

    /* JADX INFO: renamed from: c */
    String getName();

    void d(long j);

    /* JADX INFO: renamed from: dg */
    boolean getMobileOrder();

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

    void h(long j);

    void i(String str);

    /* JADX INFO: renamed from: j */
    String getTitle();

    /* JADX INFO: renamed from: k */
    String getParkTypeValue();

    /* JADX INFO: renamed from: k3 */
    W<RestaurantPrice> getPrices();

    void l(String str);

    /* JADX INFO: renamed from: m */
    String getLatitude();

    void m0(W<RealmString> w);

    /* JADX INFO: renamed from: m3 */
    RestaurantType getType();

    /* JADX INFO: renamed from: mi */
    boolean getPrioritySeating();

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

    void q(String str);

    /* JADX INFO: renamed from: q0 */
    boolean getSouvenirMedal();

    void q3(ParkOutArea parkOutArea);

    /* JADX INFO: renamed from: r */
    String getAnalyticsName();

    void r0(boolean z);

    /* JADX INFO: renamed from: s */
    boolean getInsideMap();

    void s9(RestaurantConditionV5 restaurantConditionV5);

    void t(boolean z);

    /* JADX INFO: renamed from: u0 */
    String getLocationCode();

    /* JADX INFO: renamed from: u2 */
    String getOnlineReservationTypeValue();

    /* JADX INFO: renamed from: v */
    int getIconRes();

    void x(int i);

    /* JADX INFO: renamed from: x0 */
    boolean getDummyFacility();

    /* JADX INFO: renamed from: x3 */
    ParkOutArea getParkOutArea();

    void y(int i);

    void y0(boolean z);

    /* JADX INFO: renamed from: y1 */
    W<RestaurantCategory> getCategories();

    void z(String str);

    void z0(W<Tag> w);

    /* JADX INFO: renamed from: z2 */
    String getFacilityCodeForReservation();
}
