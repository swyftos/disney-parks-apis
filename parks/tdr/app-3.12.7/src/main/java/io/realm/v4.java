package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.AvailablePark;
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface v4 {
    /* JADX INFO: renamed from: A0 */
    String getImageUrl();

    void B9(String str);

    /* JADX INFO: renamed from: C9 */
    Date getUseValidEndDate();

    /* JADX INFO: renamed from: Ck */
    String getTicketPrintStatusValue();

    /* JADX INFO: renamed from: E5 */
    Integer getValidTermDay();

    /* JADX INFO: renamed from: E7 */
    Boolean getIsValidTicket();

    /* JADX INFO: renamed from: Fb */
    Boolean getParkEnterSecurityFlg();

    /* JADX INFO: renamed from: Ff */
    String getNoticeHtml();

    /* JADX INFO: renamed from: Gl */
    Boolean getAnnualPass();

    void H(String str);

    void I4(String str);

    /* JADX INFO: renamed from: I7 */
    String getQrCodeWithMargin();

    void Ig(String str);

    void J6(Date date);

    void Jm(Boolean bool);

    /* JADX INFO: renamed from: K */
    String getTicketNo();

    void K0(String str);

    void K1(String str);

    void Li(Boolean bool);

    void N1(String str);

    /* JADX INFO: renamed from: N3 */
    Date getExpirationDate();

    /* JADX INFO: renamed from: N9 */
    String getShoppingUseStatusValue();

    void Na(String str);

    /* JADX INFO: renamed from: O1 */
    String getAgeDivName();

    void O3(Date date);

    void Pa(Date date);

    void Pi(Boolean bool);

    void Q1(String str);

    /* JADX INFO: renamed from: Q7 */
    String getTicketSpecificCategoryValue();

    /* JADX INFO: renamed from: Rc */
    String getAnnotationHtml();

    /* JADX INFO: renamed from: S6 */
    Boolean getFsATicketFlg();

    void Se(W<SpecifiedUseDate> w10);

    void Tj(boolean z10);

    void U1(String str);

    void Ub(Boolean bool);

    /* JADX INFO: renamed from: Va */
    TicketUsedStatusResponseV3 getUses();

    void Vi(Date date);

    /* JADX INFO: renamed from: Xf */
    W<AvailablePark> getAvailableParks();

    void Z1(String str);

    void bg(String str);

    void c1(String str);

    void cn(Boolean bool);

    void ee(String str);

    /* JADX INFO: renamed from: f2 */
    String getNickname();

    void fl(String str);

    /* JADX INFO: renamed from: g8 */
    Date getShoppingUseDateTime();

    /* JADX INFO: renamed from: h2 */
    String getQrCode();

    void hg(Boolean bool);

    /* JADX INFO: renamed from: ik */
    boolean getAvailableAllNight();

    /* JADX INFO: renamed from: kd */
    Boolean getIsLinkedOtherAccount();

    void kl(String str);

    /* JADX INFO: renamed from: l1 */
    String getEncryptTicketNo();

    /* JADX INFO: renamed from: l2 */
    String getTicketAgeTypeValue();

    /* JADX INFO: renamed from: lm */
    Boolean getIsAdmitted();

    void m8(Boolean bool);

    void oc(W<AvailablePark> w10);

    /* JADX INFO: renamed from: qm */
    W<SpecifiedUseDate> getSpecifiedUseDates();

    void rk(Integer num);

    void sd(TicketUsedStatusResponseV3 ticketUsedStatusResponseV3);

    /* JADX INFO: renamed from: si */
    String getTicketCode();

    void t5(Integer num);

    /* JADX INFO: renamed from: u4 */
    String getVerificationValue();

    void uf(String str);

    /* JADX INFO: renamed from: v1 */
    String getTicketName();

    /* JADX INFO: renamed from: w4 */
    Date getUseValidStartDate();

    void w7(Boolean bool);

    /* JADX INFO: renamed from: xi */
    Integer getTicketPrice();

    /* JADX INFO: renamed from: yc */
    String getBuyerName();

    /* JADX INFO: renamed from: z7 */
    Boolean getDesignatedDateTicket();

    /* JADX INFO: renamed from: zd */
    Boolean getTicketUsed();
}
