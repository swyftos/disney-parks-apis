package io.realm;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;

/* JADX INFO: renamed from: io.realm.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_FastPassStandardV2RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1553j2 {
    /* JADX INFO: renamed from: A0 */
    String getImageUrl();

    void G(String str);

    /* JADX INFO: renamed from: J */
    String getCaution();

    void K0(String str);

    /* JADX INFO: renamed from: K4 */
    Date getOperationalDate();

    void R3(W<FastPassStandardEntitlementV2> w);

    void Y2(Date date);

    /* JADX INFO: renamed from: Z2 */
    String getBookingId();

    /* JADX INFO: renamed from: a3 */
    W<FastPassStandardEntitlementV2> getEntitlements();

    void b9(FastPassAvailableFacility fastPassAvailableFacility);

    void c3(String str);

    /* JADX INFO: renamed from: f */
    String getFacilityCode();

    /* JADX INFO: renamed from: f4 */
    Date getStartDateTime();

    void g(String str);

    void g4(Date date);

    void l4(Date date);

    /* JADX INFO: renamed from: o6 */
    FastPassAvailableFacility getAvailableFacility();

    void pe(String str);

    /* JADX INFO: renamed from: ua */
    String getStandardTypeValue();

    /* JADX INFO: renamed from: y3 */
    Date getEndDateTime();
}
