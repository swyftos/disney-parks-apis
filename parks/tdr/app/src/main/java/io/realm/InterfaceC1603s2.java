package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: renamed from: io.realm.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_GreetingReservationV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1603s2 {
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

    void Hb(Greeting greeting);

    void I(boolean z);

    /* JADX INFO: renamed from: L */
    boolean getOwner();

    void N(String str);

    /* JADX INFO: renamed from: O2 */
    String getVenue();

    /* JADX INFO: renamed from: P0 */
    String getReservationName();

    void Q0(String str);

    void S3(String str);

    /* JADX INFO: renamed from: a */
    String getId();

    void a0(Date date);

    /* JADX INFO: renamed from: b1 */
    W<RealmString> getChildDetails();

    /* JADX INFO: renamed from: cb */
    String getGreetingName();

    /* JADX INFO: renamed from: d0 */
    W<RealmString> getDisplayDates();

    /* JADX INFO: renamed from: d1 */
    int getSeqNum();

    void g1(Date date);

    void h0(String str);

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

    void p(String str);

    /* JADX INFO: renamed from: pc */
    Greeting getGreeting();

    void q(String str);

    void q1(int i);

    /* JADX INFO: renamed from: r */
    String getAnalyticsName();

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

    void yg(String str);

    void z(String str);

    void z1(Integer num);
}
