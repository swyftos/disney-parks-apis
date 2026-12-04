package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOperatingV5;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_RestaurantConditionV5RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface C3 {
    void Aj(String str);

    void Bk(Integer num);

    /* JADX INFO: renamed from: E3 */
    String getStandbyPassStatusValue();

    /* JADX INFO: renamed from: Jc */
    Integer getStandbyTimeMax();

    void N1(String str);

    void Q3(String str);

    /* JADX INFO: renamed from: Y8 */
    String getFlavor();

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

    void jj(Integer num);

    /* JADX INFO: renamed from: k1 */
    W<RestaurantOperatingV5> getOperatings();

    void m1(W<RestaurantOperatingV5> w);

    void n1(String str);

    /* JADX INFO: renamed from: td */
    Integer getStandbyTimeMin();
}
