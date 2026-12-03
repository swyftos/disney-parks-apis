package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;

/* JADX INFO: renamed from: io.realm.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1560k3 {
    /* JADX INFO: renamed from: A0 */
    String getImageUrl();

    /* JADX INFO: renamed from: Bd */
    String getPremierAccessAreaDetailImageUrl();

    /* JADX INFO: renamed from: Cl */
    Date getShowStartDateTime();

    void Dh(PremierAccessAvailableFacility premierAccessAvailableFacility);

    /* JADX INFO: renamed from: Em */
    String getPremierAccessAreaLatitude();

    void G(String str);

    void G3(Integer num);

    /* JADX INFO: renamed from: J */
    String getCaution();

    /* JADX INFO: renamed from: J3 */
    Integer getSeatAmount();

    void K0(String str);

    /* JADX INFO: renamed from: K4 */
    Date getOperationalDate();

    /* JADX INFO: renamed from: Ka */
    Date getShowEndDateTime();

    void Ma(Date date);

    void O9(String str);

    void R3(W<PremierAccessEntitlementV2> w);

    void Rb(String str);

    /* JADX INFO: renamed from: T3 */
    Integer getTicketUseSeatAmount();

    /* JADX INFO: renamed from: U9 */
    String getPremierAccessAreaName();

    /* JADX INFO: renamed from: Ub */
    String getPremierAccessAreaAllImageUrl();

    void V8(Date date);

    void Y2(Date date);

    void Yc(String str);

    /* JADX INFO: renamed from: Z2 */
    String getBookingId();

    void Zb(String str);

    /* JADX INFO: renamed from: a3 */
    W<PremierAccessEntitlementV2> getEntitlements();

    void c3(String str);

    /* JADX INFO: renamed from: e4 */
    Integer getAdditionalSeatAmount();

    /* JADX INFO: renamed from: f4 */
    Date getStartDateTime();

    void fl(String str);

    void g3(Integer num);

    void g4(Date date);

    /* JADX INFO: renamed from: ke */
    String getPremierAccessShowSeatTypeValue();

    void l4(Date date);

    /* JADX INFO: renamed from: o6 */
    PremierAccessAvailableFacility getAvailableFacility();

    void o9(String str);

    /* JADX INFO: renamed from: sc */
    String getPremierAccessAreaLongitude();

    void u3(Integer num);

    /* JADX INFO: renamed from: y3 */
    Date getEndDateTime();
}
