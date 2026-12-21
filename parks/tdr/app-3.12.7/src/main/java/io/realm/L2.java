package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface L2 {
    /* JADX INFO: renamed from: A */
    String getUrl();

    /* JADX INFO: renamed from: A6 */
    boolean getSmartCheckinFlag();

    /* JADX INFO: renamed from: Ah */
    String getAgencyName();

    /* JADX INFO: renamed from: C */
    String getMapId();

    /* JADX INFO: renamed from: Ci */
    String getNehopsAccountNo();

    /* JADX INFO: renamed from: D */
    int getSelectedIconRes();

    void I(boolean z10);

    /* JADX INFO: renamed from: L */
    boolean getOwner();

    void Mf(int i10);

    void N(String str);

    /* JADX INFO: renamed from: N5 */
    HotelSpot getHotelSpot();

    void O4(HotelSpot hotelSpot);

    /* JADX INFO: renamed from: P3 */
    String getHotelCodeValue();

    /* JADX INFO: renamed from: P5 */
    String getHotelName();

    void Ql(int i10);

    /* JADX INFO: renamed from: S4 */
    NehopsHotelRoom getHotelRoom();

    void V4(boolean z10);

    void W8(String str);

    void X5(String str);

    void Yg(String str);

    /* JADX INFO: renamed from: a */
    String getId();

    void a0(Date date);

    /* JADX INFO: renamed from: d0 */
    W<RealmString> getDisplayDates();

    void h(String str);

    /* JADX INFO: renamed from: i */
    String getTitle();

    /* JADX INFO: renamed from: i0 */
    Date getUseDate();

    void j7(String str);

    void k0(W<RealmString> w10);

    /* JADX INFO: renamed from: m */
    String getLatitude();

    /* JADX INFO: renamed from: n */
    String getLongitude();

    void o(String str);

    void p(String str);

    /* JADX INFO: renamed from: pj */
    String getNehopsReservationNo();

    void q(String str);

    /* JADX INFO: renamed from: r */
    String getAnalyticsName();

    /* JADX INFO: renamed from: s */
    boolean getInsideMap();

    void t(boolean z10);

    void u(String str);

    /* JADX INFO: renamed from: uk */
    int getUseGuestNum();

    /* JADX INFO: renamed from: v */
    int getIconRes();

    /* JADX INFO: renamed from: v5 */
    int getStayDays();

    void x(int i10);

    void xd(NehopsHotelRoom nehopsHotelRoom);

    void y(int i10);

    void z(String str);

    void z3(String str);
}
