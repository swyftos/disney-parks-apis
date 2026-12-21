package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoom;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: renamed from: io.realm.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_HotelReservationV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3614y2 {
    /* JADX INFO: renamed from: A */
    String getUrl();

    void A1(Integer num);

    /* JADX INFO: renamed from: A6 */
    boolean getSmartCheckinFlag();

    void B0(Date date);

    /* JADX INFO: renamed from: C */
    String getMapId();

    /* JADX INFO: renamed from: D */
    int getSelectedIconRes();

    void D1(Integer num);

    void E0(boolean z10);

    void F0(String str);

    /* JADX INFO: renamed from: G0 */
    Date getChangeReceiptDatetime();

    /* JADX INFO: renamed from: H1 */
    Integer getChildNum();

    void I(boolean z10);

    /* JADX INFO: renamed from: J1 */
    Integer getAdultNum();

    /* JADX INFO: renamed from: L */
    boolean getOwner();

    void N(String str);

    /* JADX INFO: renamed from: N5 */
    HotelSpot getHotelSpot();

    void O4(HotelSpot hotelSpot);

    /* JADX INFO: renamed from: P0 */
    String getReservationName();

    /* JADX INFO: renamed from: P3 */
    String getHotelCodeValue();

    /* JADX INFO: renamed from: P5 */
    String getHotelName();

    void Q0(String str);

    /* JADX INFO: renamed from: S4 */
    HotelRoom getHotelRoom();

    void V4(boolean z10);

    void X5(String str);

    /* JADX INFO: renamed from: a */
    String getId();

    void a0(Date date);

    /* JADX INFO: renamed from: b1 */
    W<RealmString> getChildDetails();

    /* JADX INFO: renamed from: d0 */
    W<RealmString> getDisplayDates();

    void h(String str);

    void h0(String str);

    /* JADX INFO: renamed from: i */
    String getTitle();

    /* JADX INFO: renamed from: i0 */
    Date getUseDate();

    void k0(W<RealmString> w10);

    void kj(Integer num);

    /* JADX INFO: renamed from: l0 */
    String getReceiptNo();

    /* JADX INFO: renamed from: m */
    String getLatitude();

    /* JADX INFO: renamed from: n */
    String getLongitude();

    void o(String str);

    void o1(W<RealmString> w10);

    void of(HotelRoom hotelRoom);

    void p(String str);

    void q(String str);

    /* JADX INFO: renamed from: r */
    String getAnalyticsName();

    /* JADX INFO: renamed from: s */
    boolean getInsideMap();

    /* JADX INFO: renamed from: s0 */
    boolean getAllInclusive();

    void t(boolean z10);

    /* JADX INFO: renamed from: t0 */
    String getReservationNo();

    void u(String str);

    /* JADX INFO: renamed from: v */
    int getIconRes();

    /* JADX INFO: renamed from: v0 */
    Date getReceiptDatetime();

    /* JADX INFO: renamed from: v5 */
    Integer getStayDays();

    void w0(Date date);

    void x(int i10);

    void y(int i10);

    void z(String str);

    void z3(String str);
}
