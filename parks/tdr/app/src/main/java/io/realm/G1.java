package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface G1 {
    void T5(String str);

    /* JADX INFO: renamed from: Z0 */
    String getFacilityStatusMessage();

    /* JADX INFO: renamed from: a */
    long getId();

    /* JADX INFO: renamed from: a1 */
    String getFacilityStatusValue();

    void d(long j);

    /* JADX INFO: renamed from: f */
    String getFacilityCode();

    void g(String str);

    void j1(String str);

    /* JADX INFO: renamed from: k1 */
    W<EntertainmentOperatingV7> getOperatings();

    void m1(W<EntertainmentOperatingV7> w);

    void n1(String str);

    /* JADX INFO: renamed from: p4 */
    String getPremierAccessStatusValue();
}
