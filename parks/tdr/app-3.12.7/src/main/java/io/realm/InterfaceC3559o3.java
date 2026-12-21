package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessEntitlementV2;

/* JADX INFO: renamed from: io.realm.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_PremierAccessContentV3RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3559o3 {
    /* JADX INFO: renamed from: A0 */
    String getImageUrl();

    /* JADX INFO: renamed from: Ec */
    String getPremierAccessAreaLongitude();

    void G(String str);

    void G3(Integer num);

    void Hl(String str);

    /* JADX INFO: renamed from: J */
    String getCaution();

    /* JADX INFO: renamed from: J3 */
    Integer getSeatAmount();

    void K0(String str);

    /* JADX INFO: renamed from: K4 */
    Date getOperationalDate();

    /* JADX INFO: renamed from: Pd */
    String getPremierAccessAreaDetailImageUrl();

    void R3(W<PremierAccessEntitlementV2> w10);

    /* JADX INFO: renamed from: T3 */
    Integer getTicketUseSeatAmount();

    /* JADX INFO: renamed from: Ua */
    Date getShowEndDateTime();

    void V9(String str);

    void Wa(Date date);

    void Y2(Date date);

    /* JADX INFO: renamed from: Z2 */
    String getBookingId();

    void Z8(Date date);

    void Zh(PremierAccessAvailableFacility premierAccessAvailableFacility);

    /* JADX INFO: renamed from: a3 */
    W<PremierAccessEntitlementV2> getEntitlements();

    /* JADX INFO: renamed from: ba */
    String getPremierAccessAreaName();

    void c3(String str);

    void cc(String str);

    /* JADX INFO: renamed from: e4 */
    Integer getAdditionalSeatAmount();

    /* JADX INFO: renamed from: f4 */
    Date getStartDateTime();

    /* JADX INFO: renamed from: fc */
    String getPremierAccessAreaAllImageUrl();

    /* JADX INFO: renamed from: fm */
    Date getShowStartDateTime();

    void g3(Integer num);

    void g4(Date date);

    /* JADX INFO: renamed from: in */
    String getPremierAccessAreaLatitude();

    void l4(Date date);

    void lc(String str);

    void ld(String str);

    /* JADX INFO: renamed from: o6 */
    PremierAccessAvailableFacility getAvailableFacility();

    void s9(String str);

    void u3(Integer num);

    /* JADX INFO: renamed from: y3 */
    Date getEndDateTime();

    /* JADX INFO: renamed from: ye */
    String getPremierAccessShowSeatTypeValue();
}
