package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_TicketReservationV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface w4 {
    /* JADX INFO: renamed from: A */
    String getUrl();

    void A8(Boolean bool);

    void B0(Date date);

    /* JADX INFO: renamed from: Cm */
    Boolean getOpenTicket();

    void E0(boolean z10);

    /* JADX INFO: renamed from: E5 */
    Integer getValidTermDay();

    void F0(String str);

    /* JADX INFO: renamed from: G0 */
    Date getChangeReceiptDatetime();

    void H(String str);

    void I(boolean z10);

    void I4(String str);

    void J6(Date date);

    /* JADX INFO: renamed from: K */
    String getTicketNo();

    void K1(String str);

    /* JADX INFO: renamed from: L */
    boolean getOwner();

    void N(String str);

    /* JADX INFO: renamed from: N3 */
    Date getExpirationDate();

    void O3(Date date);

    /* JADX INFO: renamed from: P0 */
    String getReservationName();

    void Q0(String str);

    /* JADX INFO: renamed from: a */
    String getId();

    void c1(String str);

    /* JADX INFO: renamed from: d0 */
    W<RealmString> getDisplayDates();

    void e8(String str);

    void h0(String str);

    void k0(W<RealmString> w10);

    void kh(Boolean bool);

    /* JADX INFO: renamed from: l0 */
    String getReceiptNo();

    /* JADX INFO: renamed from: l1 */
    String getEncryptTicketNo();

    /* JADX INFO: renamed from: ni */
    String getTicketReservationPrintStatusValue();

    /* JADX INFO: renamed from: s0 */
    boolean getAllInclusive();

    /* JADX INFO: renamed from: t0 */
    String getReservationNo();

    void t5(Integer num);

    /* JADX INFO: renamed from: tl */
    Boolean getUsed();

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
}
