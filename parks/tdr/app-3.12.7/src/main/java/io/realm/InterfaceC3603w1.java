package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;

/* JADX INFO: renamed from: io.realm.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3603w1 {
    /* JADX INFO: renamed from: E3 */
    String getStandbyPassStatusValue();

    /* JADX INFO: renamed from: F2 */
    CameramanConditionV2 getCameraman();

    void G2(Integer num);

    void H2(CameramanConditionV2 cameramanConditionV2);

    /* JADX INFO: renamed from: L2 */
    Integer getStandbyTime();

    void P1(String str);

    void Q3(String str);

    void T5(String str);

    void V5(String str);

    /* JADX INFO: renamed from: Z0 */
    String getFacilityStatusMessage();

    /* JADX INFO: renamed from: a */
    long getId();

    /* JADX INFO: renamed from: a1 */
    String getFacilityStatusValue();

    /* JADX INFO: renamed from: a2 */
    String getStandbyTimeDisplayTypeValue();

    /* JADX INFO: renamed from: c0 */
    Boolean getIsSunset();

    void d(long j10);

    /* JADX INFO: renamed from: f */
    String getFacilityCode();

    void f6(Boolean bool);

    void g(String str);

    /* JADX INFO: renamed from: gj */
    String getPriorityPassStatusValue();

    void j1(String str);

    void jn(String str);

    /* JADX INFO: renamed from: k1 */
    W<AttractionConditionOperatingV5> getOperatings();

    void m1(W<AttractionConditionOperatingV5> w10);

    void n1(String str);

    /* JADX INFO: renamed from: p4 */
    String getPremierAccessStatusValue();

    /* JADX INFO: renamed from: x5 */
    String getEntryRequestConditionStatusValue();
}
