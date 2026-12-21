package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface M1 {
    void C6(W<EntertainmentOperatingHour> w10);

    /* JADX INFO: renamed from: G5 */
    W<EntertainmentOperatingHour> getOperatingHours();

    /* JADX INFO: renamed from: M */
    Area getArea();

    void P(Area area);

    void Sl(String str);

    /* JADX INFO: renamed from: Z3 */
    W<FacilityScheduleAnnotaion> getAnnotations();

    /* JADX INFO: renamed from: a */
    Long getId();

    void b(String str);

    /* JADX INFO: renamed from: c */
    String getName();

    /* JADX INFO: renamed from: f */
    String getFacilityCode();

    void g(String str);

    void h3(W<FacilityScheduleAnnotaion> w10);

    /* JADX INFO: renamed from: k */
    String getParkTypeValue();

    void l(String str);

    void n5(Long l10);

    /* JADX INFO: renamed from: q7 */
    boolean getIsShowRestaurant();

    void ta(boolean z10);

    /* JADX INFO: renamed from: tb */
    String getShowRestaurantMessage();

    void yj(String str);

    /* JADX INFO: renamed from: zl */
    String getEntryRequestStatusValue();
}
