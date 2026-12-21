package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: renamed from: io.realm.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardV3RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3497h2 {
    /* JADX INFO: renamed from: A0 */
    String getImageUrl();

    /* JADX INFO: renamed from: C7 */
    W<FastPassNonStandardAvailableFacility> getAvailableFacilityList();

    /* JADX INFO: renamed from: Fk */
    W<RealmString> getAvailableFacilityCodeList();

    void Fm(Date date);

    void G(String str);

    /* JADX INFO: renamed from: H8 */
    Date getReturnStartDate();

    void Hk(Date date);

    void Ie(Boolean bool);

    /* JADX INFO: renamed from: J */
    String getCaution();

    void K0(String str);

    /* JADX INFO: renamed from: Lc */
    String getFastPassNonStandardTypeValue();

    void R3(W<FastPassNonStandardEntitlementV3> w10);

    void Y2(Date date);

    /* JADX INFO: renamed from: Z2 */
    String getBookingId();

    /* JADX INFO: renamed from: a3 */
    W<FastPassNonStandardEntitlementV3> getEntitlements();

    void c3(String str);

    /* JADX INFO: renamed from: f4 */
    Date getStartDateTime();

    /* JADX INFO: renamed from: fn */
    Date getReturnEndDate();

    void g4(Date date);

    /* JADX INFO: renamed from: gd */
    int getUsesAllowed();

    void gf(String str);

    /* JADX INFO: renamed from: jh */
    String getRefundHtmlText();

    /* JADX INFO: renamed from: nb */
    Boolean getIsShowStartTime();

    void p7(String str);

    void qe(W<RealmString> w10);

    void qg(int i10);

    void ri(W<FastPassNonStandardAvailableFacility> w10);

    /* JADX INFO: renamed from: y3 */
    Date getEndDateTime();
}
