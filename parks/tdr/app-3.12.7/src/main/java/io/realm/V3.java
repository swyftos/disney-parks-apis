package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionOperatingV5;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_ShopConditionV5RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface V3 {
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

    void j1(String str);

    /* JADX INFO: renamed from: k1 */
    W<ShopConditionOperatingV5> getOperatings();

    void m1(W<ShopConditionOperatingV5> w10);

    void n1(String str);
}
