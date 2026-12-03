package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;

/* JADX INFO: renamed from: io.realm.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_AttractionConditionV7RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1617v1 {
    /* JADX INFO: renamed from: E3 */
    String getStandbyPassStatusValue();

    /* JADX INFO: renamed from: F2 */
    CameramanConditionV2 getCameraman();

    void Fm(String str);

    void G2(Integer num);

    void H2(CameramanConditionV2 cameramanConditionV2);

    /* JADX INFO: renamed from: Ii */
    String getPriorityPassStatusValue();

    /* JADX INFO: renamed from: L2 */
    Integer getStandbyTime();

    void N1(String str);

    void Q3(String str);

    void T5(String str);

    void V5(String str);

    /* JADX INFO: renamed from: Z0 */
    String getFacilityStatusMessage();

    /* JADX INFO: renamed from: Z1 */
    String getStandbyTimeDisplayTypeValue();

    /* JADX INFO: renamed from: a */
    long getId();

    /* JADX INFO: renamed from: a1 */
    String getFacilityStatusValue();

    /* JADX INFO: renamed from: c0 */
    Boolean getIsSunset();

    void d(long j);

    /* JADX INFO: renamed from: f */
    String getFacilityCode();

    void f6(Boolean bool);

    void g(String str);

    void j1(String str);

    /* JADX INFO: renamed from: k1 */
    W<AttractionConditionOperatingV5> getOperatings();

    void m1(W<AttractionConditionOperatingV5> w);

    void n1(String str);

    /* JADX INFO: renamed from: p4 */
    String getPremierAccessStatusValue();

    /* JADX INFO: renamed from: x5 */
    String getEntryRequestConditionStatusValue();
}
