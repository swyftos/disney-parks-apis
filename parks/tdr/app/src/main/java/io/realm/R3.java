package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface R3 {
    /* JADX INFO: renamed from: E3 */
    String getStandbyPassStatusValue();

    /* JADX INFO: renamed from: F2 */
    CameramanConditionV2 getCameraman();

    void G2(Integer num);

    void H2(CameramanConditionV2 cameramanConditionV2);

    /* JADX INFO: renamed from: L2 */
    Integer getStandbyTime();

    void N1(String str);

    void Q3(String str);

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
    W<ShopConditionOperatingV5> getOperatings();

    void m1(W<ShopConditionOperatingV5> w);

    void n1(String str);
}
