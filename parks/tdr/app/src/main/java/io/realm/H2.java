package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.NehopsHotelRoom;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_NehopsHotelReservationRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface H2 {
    /* JADX INFO: renamed from: A */
    String getUrl();

    /* JADX INFO: renamed from: A6 */
    boolean getSmartCheckinFlag();

    /* JADX INFO: renamed from: C */
    String getMapId();

    /* JADX INFO: renamed from: D */
    int getSelectedIconRes();

    void Fg(String str);

    void I(boolean z);

    /* JADX INFO: renamed from: L */
    boolean getOwner();

    void N(String str);

    /* JADX INFO: renamed from: N5 */
    HotelSpot getHotelSpot();

    void O4(HotelSpot hotelSpot);

    /* JADX INFO: renamed from: P3 */
    String getHotelCodeValue();

    /* JADX INFO: renamed from: P5 */
    String getHotelName();

    /* JADX INFO: renamed from: Qi */
    String getNehopsReservationNo();

    /* JADX INFO: renamed from: S4 */
    NehopsHotelRoom getHotelRoom();

    void S8(String str);

    /* JADX INFO: renamed from: Uj */
    int getUseGuestNum();

    void V4(boolean z);

    void X5(String str);

    /* JADX INFO: renamed from: a */
    String getId();

    void a0(Date date);

    /* JADX INFO: renamed from: d0 */
    W<RealmString> getDisplayDates();

    /* JADX INFO: renamed from: fh */
    String getAgencyName();

    /* JADX INFO: renamed from: gi */
    String getNehopsAccountNo();

    void i(String str);

    /* JADX INFO: renamed from: i0 */
    Date getUseDate();

    void i7(String str);

    /* JADX INFO: renamed from: j */
    String getTitle();

    void jd(NehopsHotelRoom nehopsHotelRoom);

    void k0(W<RealmString> w);

    /* JADX INFO: renamed from: m */
    String getLatitude();

    /* JADX INFO: renamed from: n */
    String getLongitude();

    void o(String str);

    void ol(int i);

    void p(String str);

    void q(String str);

    /* JADX INFO: renamed from: r */
    String getAnalyticsName();

    /* JADX INFO: renamed from: s */
    boolean getInsideMap();

    void t(boolean z);

    void u(String str);

    /* JADX INFO: renamed from: v */
    int getIconRes();

    /* JADX INFO: renamed from: v5 */
    int getStayDays();

    void vf(int i);

    void x(int i);

    void y(int i);

    void z(String str);

    void z3(String str);
}
