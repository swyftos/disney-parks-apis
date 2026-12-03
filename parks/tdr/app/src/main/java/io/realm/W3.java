package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_SnapPhotoConditionV5RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface W3 {
    /* JADX INFO: renamed from: F2 */
    CameramanConditionV2 getCameraman();

    void G2(Integer num);

    void H2(CameramanConditionV2 cameramanConditionV2);

    /* JADX INFO: renamed from: L2 */
    Integer getStandbyTime();

    void N1(String str);

    /* JADX INFO: renamed from: Z0 */
    String getFacilityStatusMessage();

    /* JADX INFO: renamed from: Z1 */
    String getStandbyTimeDisplayTypeValue();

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
    W<SnapPhotoOperatingV5> getOperatings();

    void m1(W<SnapPhotoOperatingV5> w);

    void n1(String str);
}
