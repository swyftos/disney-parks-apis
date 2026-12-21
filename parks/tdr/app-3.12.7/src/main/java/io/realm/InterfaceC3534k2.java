package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;

/* JADX INFO: renamed from: io.realm.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3534k2 {
    /* JADX INFO: renamed from: A0 */
    String getImageUrl();

    /* JADX INFO: renamed from: Da */
    String getStandardTypeValue();

    void Ee(String str);

    void G(String str);

    /* JADX INFO: renamed from: J */
    String getCaution();

    void K0(String str);

    /* JADX INFO: renamed from: K4 */
    Date getOperationalDate();

    void R3(W<FastPassStandardEntitlementV2> w10);

    void Y2(Date date);

    /* JADX INFO: renamed from: Z2 */
    String getBookingId();

    /* JADX INFO: renamed from: a3 */
    W<FastPassStandardEntitlementV2> getEntitlements();

    void c3(String str);

    /* JADX INFO: renamed from: f */
    String getFacilityCode();

    /* JADX INFO: renamed from: f4 */
    Date getStartDateTime();

    void f9(FastPassAvailableFacility fastPassAvailableFacility);

    void g(String str);

    void g4(Date date);

    void l4(Date date);

    /* JADX INFO: renamed from: o6 */
    FastPassAvailableFacility getAvailableFacility();

    /* JADX INFO: renamed from: y3 */
    Date getEndDateTime();
}
