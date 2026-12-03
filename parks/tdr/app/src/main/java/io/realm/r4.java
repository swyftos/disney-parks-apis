package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface r4 {
    /* JADX INFO: renamed from: A */
    String getUrl();

    void B0(Date date);

    void E0(boolean z);

    /* JADX INFO: renamed from: E5 */
    Integer getValidTermDay();

    void F0(String str);

    /* JADX INFO: renamed from: G0 */
    Date getChangeReceiptDatetime();

    void H(String str);

    void I(boolean z);

    void I1(String str);

    void I4(String str);

    void J6(Date date);

    /* JADX INFO: renamed from: K */
    String getTicketNo();

    /* JADX INFO: renamed from: L */
    boolean getOwner();

    void N(String str);

    /* JADX INFO: renamed from: N3 */
    Date getExpirationDate();

    void O3(Date date);

    /* JADX INFO: renamed from: P0 */
    String getReservationName();

    void Q0(String str);

    void Rg(Boolean bool);

    /* JADX INFO: renamed from: Rh */
    String getTicketReservationPrintStatusValue();

    /* JADX INFO: renamed from: Rk */
    Boolean getUsed();

    /* JADX INFO: renamed from: Zl */
    Boolean getOpenTicket();

    /* JADX INFO: renamed from: a */
    String getId();

    void a8(String str);

    void c1(String str);

    /* JADX INFO: renamed from: d0 */
    W<RealmString> getDisplayDates();

    void h0(String str);

    void k0(W<RealmString> w);

    /* JADX INFO: renamed from: l0 */
    String getReceiptNo();

    /* JADX INFO: renamed from: l1 */
    String getEncryptTicketNo();

    /* JADX INFO: renamed from: s0 */
    boolean getAllInclusive();

    /* JADX INFO: renamed from: t0 */
    String getReservationNo();

    void t5(Integer num);

    void u(String str);

    /* JADX INFO: renamed from: u4 */
    String getVerificationValue();

    /* JADX INFO: renamed from: v0 */
    Date getReceiptDatetime();

    /* JADX INFO: renamed from: v1 */
    String getTicketName();

    void w0(Date date);

    /* JADX INFO: renamed from: w4 */
    Date getUseValidStartDate();

    void w8(Boolean bool);
}
