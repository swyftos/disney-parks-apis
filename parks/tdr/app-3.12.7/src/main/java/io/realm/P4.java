package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_realm_SmartKeyRealmObjectRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface P4 {
    /* JADX INFO: renamed from: Cl */
    Date getCheckOutDatetime();

    void Dg(W<OnlineCheckinGuide> w10);

    /* JADX INFO: renamed from: E8 */
    boolean getIsLounge();

    /* JADX INFO: renamed from: Gm */
    Date getKeyValidStartDatetime();

    void I(boolean z10);

    void Ic(Date date);

    void Ja(Date date);

    void K8(W<HotelRoomGuideRoute> w10);

    void Kh(Date date);

    /* JADX INFO: renamed from: L */
    boolean getOwner();

    /* JADX INFO: renamed from: Lk */
    int getHotelMapCoordinateY();

    void N(String str);

    void Ne(Long l10);

    /* JADX INFO: renamed from: Oj */
    boolean getIsUnlocked();

    void Ol(Integer num);

    void Om(boolean z10);

    /* JADX INFO: renamed from: P3 */
    String getHotelCodeValue();

    void Qi(W<OnlineCheckInNoticeInfo> w10);

    /* JADX INFO: renamed from: R6 */
    W<OnlineCheckinGuide> getGuides();

    /* JADX INFO: renamed from: R8 */
    Date getKeyValidEndDatetime();

    /* JADX INFO: renamed from: Rb */
    Date getDownloadableNoticeDateTime();

    void Si(boolean z10);

    void Sm(Date date);

    void Td(int i10);

    void Tg(Date date);

    /* JADX INFO: renamed from: Um */
    W<HotelRoomGuideRoute> getHotelRoomGuideRoutes();

    /* JADX INFO: renamed from: X8 */
    int getHotelMapCoordinateX();

    /* JADX INFO: renamed from: Zb */
    Integer getRoomNumber();

    /* JADX INFO: renamed from: Zd */
    W<OnlineCheckInNoticeInfo> getNotices();

    /* JADX INFO: renamed from: a */
    String getId();

    /* JADX INFO: renamed from: bh */
    String getKeyStateValue();

    void en(String str);

    void h0(String str);

    /* JADX INFO: renamed from: l0 */
    String getReceiptNo();

    /* JADX INFO: renamed from: l8 */
    Long getKeyId();

    void l9(String str);

    /* JADX INFO: renamed from: le */
    String getGuestNameKana();

    void m7(int i10);

    /* JADX INFO: renamed from: p9 */
    boolean getAssign();

    void pm(String str);

    void pn(boolean z10);

    /* JADX INFO: renamed from: qc */
    int getRoomFloor();

    /* JADX INFO: renamed from: se */
    String getHotelMapUrl();

    /* JADX INFO: renamed from: t8 */
    Date getCheckInDatetime();

    void uj(String str);

    /* JADX INFO: renamed from: x9 */
    String getBuildingCodeValue();

    void ya(int i10);

    void z3(String str);
}
