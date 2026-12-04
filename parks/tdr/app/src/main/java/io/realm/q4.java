package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.AvailablePark;
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.TicketUsedStatusResponseV3;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_TicketInfoV7RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface q4 {
    /* JADX INFO: renamed from: A0 */
    String getImageUrl();

    /* JADX INFO: renamed from: C7 */
    Boolean getIsValidTicket();

    void Ce(W<SpecifiedUseDate> w);

    /* JADX INFO: renamed from: E5 */
    Integer getValidTermDay();

    void Ea(String str);

    /* JADX INFO: renamed from: Ec */
    String getAnnotationHtml();

    void Ek(String str);

    /* JADX INFO: renamed from: G7 */
    String getQrCodeWithMargin();

    /* JADX INFO: renamed from: G9 */
    String getShoppingUseStatusValue();

    void Ga(Date date);

    /* JADX INFO: renamed from: Gf */
    W<AvailablePark> getAvailableParks();

    void H(String str);

    void I1(String str);

    void I4(String str);

    /* JADX INFO: renamed from: Ij */
    boolean getAvailableAllNight();

    /* JADX INFO: renamed from: Il */
    Boolean getIsAdmitted();

    void J6(Date date);

    void Jb(Boolean bool);

    void Jk(String str);

    /* JADX INFO: renamed from: K */
    String getTicketNo();

    void K0(String str);

    void Kf(String str);

    void L1(String str);

    /* JADX INFO: renamed from: La */
    TicketUsedStatusResponseV3 getUses();

    /* JADX INFO: renamed from: M1 */
    String getAgeDivName();

    /* JADX INFO: renamed from: N3 */
    Date getExpirationDate();

    /* JADX INFO: renamed from: N7 */
    String getTicketSpecificCategoryValue();

    /* JADX INFO: renamed from: Nl */
    W<SpecifiedUseDate> getSpecifiedUseDates();

    void O1(String str);

    void O3(Date date);

    void Qd(String str);

    void Qf(Boolean bool);

    void Rj(Integer num);

    void S1(String str);

    /* JADX INFO: renamed from: S6 */
    Boolean getFsATicketFlg();

    /* JADX INFO: renamed from: Wh */
    String getTicketCode();

    /* JADX INFO: renamed from: Xc */
    Boolean getIsLinkedOtherAccount();

    void Y1(String str);

    /* JADX INFO: renamed from: bi */
    Integer getTicketPrice();

    void c1(String str);

    /* JADX INFO: renamed from: c8 */
    Date getShoppingUseDateTime();

    void cc(W<AvailablePark> w);

    /* JADX INFO: renamed from: ck */
    String getTicketPrintStatusValue();

    /* JADX INFO: renamed from: e2 */
    String getNickname();

    void ed(TicketUsedStatusResponseV3 ticketUsedStatusResponseV3);

    void ef(String str);

    /* JADX INFO: renamed from: el */
    Boolean getAnnualPass();

    void fm(Boolean bool);

    /* JADX INFO: renamed from: g2 */
    String getQrCode();

    void i8(Boolean bool);

    /* JADX INFO: renamed from: l1 */
    String getEncryptTicketNo();

    /* JADX INFO: renamed from: l2 */
    String getTicketAgeTypeValue();

    /* JADX INFO: renamed from: ld */
    Boolean getTicketUsed();

    /* JADX INFO: renamed from: mc */
    String getBuyerName();

    void oi(Boolean bool);

    /* JADX INFO: renamed from: pf */
    String getNoticeHtml();

    void qg(String str);

    void ri(Boolean bool);

    void t5(Integer num);

    void tj(boolean z);

    /* JADX INFO: renamed from: u4 */
    String getVerificationValue();

    /* JADX INFO: renamed from: v1 */
    String getTicketName();

    void v7(Boolean bool);

    void v9(String str);

    /* JADX INFO: renamed from: vb */
    Boolean getParkEnterSecurityFlg();

    /* JADX INFO: renamed from: w4 */
    Date getUseValidStartDate();

    /* JADX INFO: renamed from: w9 */
    Date getUseValidEndDate();

    /* JADX INFO: renamed from: x7 */
    Boolean getDesignatedDateTicket();

    void xi(Date date);

    void ym(Boolean bool);
}
