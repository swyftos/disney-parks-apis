package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: renamed from: io.realm.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1516g2 {
    /* JADX INFO: renamed from: A0 */
    String getImageUrl();

    /* JADX INFO: renamed from: A7 */
    W<FastPassNonStandardAvailableFacility> getAvailableFacilityList();

    /* JADX INFO: renamed from: Bm */
    Date getReturnEndDate();

    /* JADX INFO: renamed from: D8 */
    Date getReturnStartDate();

    void G(String str);

    /* JADX INFO: renamed from: J */
    String getCaution();

    void K0(String str);

    void Qe(String str);

    /* JADX INFO: renamed from: Qg */
    String getRefundHtmlText();

    void R3(W<FastPassNonStandardEntitlementV3> w);

    /* JADX INFO: renamed from: Tc */
    int getUsesAllowed();

    void Vh(W<FastPassNonStandardAvailableFacility> w);

    void Y2(Date date);

    /* JADX INFO: renamed from: Z2 */
    String getBookingId();

    void Zf(int i);

    /* JADX INFO: renamed from: a3 */
    W<FastPassNonStandardEntitlementV3> getEntitlements();

    void bm(Date date);

    void c3(String str);

    void ce(W<RealmString> w);

    /* JADX INFO: renamed from: db */
    Boolean getIsShowStartTime();

    /* JADX INFO: renamed from: f4 */
    Date getStartDateTime();

    /* JADX INFO: renamed from: fk */
    W<RealmString> getAvailableFacilityCodeList();

    void g4(Date date);

    void hk(Date date);

    void o7(String str);

    void te(Boolean bool);

    /* JADX INFO: renamed from: y3 */
    Date getEndDateTime();

    /* JADX INFO: renamed from: yc */
    String getFastPassNonStandardTypeValue();
}
