package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOption;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_RestaurantReservationV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface H3 {
    /* JADX INFO: renamed from: A */
    String getUrl();

    void B0(Date date);

    /* JADX INFO: renamed from: C */
    String getMapId();

    void C1(Integer num);

    /* JADX INFO: renamed from: D */
    int getSelectedIconRes();

    void E0(boolean z);

    void F0(String str);

    /* JADX INFO: renamed from: F1 */
    Integer getChildNum();

    /* JADX INFO: renamed from: G0 */
    Date getChangeReceiptDatetime();

    /* JADX INFO: renamed from: H1 */
    Integer getAdultNum();

    void I(boolean z);

    void I2(String str);

    /* JADX INFO: renamed from: K5 */
    W<RestaurantOption> getOptions();

    /* JADX INFO: renamed from: L */
    boolean getOwner();

    void N(String str);

    /* JADX INFO: renamed from: P0 */
    String getReservationName();

    void Q0(String str);

    void R2(Integer num);

    /* JADX INFO: renamed from: S2 */
    String getProductName();

    void W4(W<RestaurantOption> w);

    /* JADX INFO: renamed from: a */
    String getId();

    void a0(Date date);

    /* JADX INFO: renamed from: b1 */
    W<RealmString> getChildDetails();

    /* JADX INFO: renamed from: b5 */
    Restaurant getRestaurant();

    /* JADX INFO: renamed from: d0 */
    W<RealmString> getDisplayDates();

    /* JADX INFO: renamed from: d1 */
    int getSeqNum();

    void g1(Date date);

    void h0(String str);

    void h4(Restaurant restaurant);

    void i(String str);

    /* JADX INFO: renamed from: i0 */
    Date getUseDate();

    /* JADX INFO: renamed from: i1 */
    Date getUseDateTime();

    /* JADX INFO: renamed from: j */
    String getTitle();

    void k0(W<RealmString> w);

    /* JADX INFO: renamed from: l0 */
    String getReceiptNo();

    /* JADX INFO: renamed from: m */
    String getLatitude();

    /* JADX INFO: renamed from: n */
    String getLongitude();

    void o(String str);

    void o1(W<RealmString> w);

    /* JADX INFO: renamed from: o3 */
    Integer getStretcherNum();

    void p(String str);

    void q(String str);

    void q1(int i);

    /* JADX INFO: renamed from: r */
    String getAnalyticsName();

    void r3(Integer num);

    /* JADX INFO: renamed from: s */
    boolean getInsideMap();

    /* JADX INFO: renamed from: s0 */
    boolean getAllInclusive();

    void t(boolean z);

    /* JADX INFO: renamed from: t0 */
    String getReservationNo();

    void u(String str);

    /* JADX INFO: renamed from: v */
    int getIconRes();

    /* JADX INFO: renamed from: v0 */
    Date getReceiptDatetime();

    void w0(Date date);

    void x(int i);

    void y(int i);

    /* JADX INFO: renamed from: y2 */
    Integer getWheelChairNum();

    void z(String str);

    void z1(Integer num);
}
