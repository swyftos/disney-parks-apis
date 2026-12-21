package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_EntertainmentConditionV7RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface H1 {
    void T5(String str);

    /* JADX INFO: renamed from: Z0 */
    String getFacilityStatusMessage();

    /* JADX INFO: renamed from: a */
    long getId();

    /* JADX INFO: renamed from: a1 */
    String getFacilityStatusValue();

    void d(long j10);

    /* JADX INFO: renamed from: f */
    String getFacilityCode();

    void g(String str);

    void j1(String str);

    /* JADX INFO: renamed from: k1 */
    W<EntertainmentOperatingV7> getOperatings();

    void m1(W<EntertainmentOperatingV7> w10);

    void n1(String str);

    /* JADX INFO: renamed from: p4 */
    String getPremierAccessStatusValue();
}
