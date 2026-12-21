package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5;

/* JADX INFO: renamed from: io.realm.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_GreetingConditionV5RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3575r2 {
    /* JADX INFO: renamed from: F2 */
    CameramanConditionV2 getCameraman();

    void G2(Integer num);

    void H2(CameramanConditionV2 cameramanConditionV2);

    /* JADX INFO: renamed from: L2 */
    Integer getStandbyTime();

    void P1(String str);

    void V5(String str);

    /* JADX INFO: renamed from: Z0 */
    String getFacilityStatusMessage();

    /* JADX INFO: renamed from: a */
    long getId();

    /* JADX INFO: renamed from: a1 */
    String getFacilityStatusValue();

    /* JADX INFO: renamed from: a2 */
    String getStandbyTimeDisplayTypeValue();

    void d(long j10);

    /* JADX INFO: renamed from: f */
    String getFacilityCode();

    void g(String str);

    void j1(String str);

    /* JADX INFO: renamed from: k1 */
    W<GreetingOperatingV5> getOperatings();

    void m1(W<GreetingOperatingV5> w10);

    void n1(String str);

    /* JADX INFO: renamed from: x5 */
    String getEntryRequestConditionStatusValue();
}
