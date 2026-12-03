package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_EntertainmentScheduleRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface L1 {
    void C6(W<EntertainmentOperatingHour> w);

    /* JADX INFO: renamed from: G5 */
    W<EntertainmentOperatingHour> getOperatingHours();

    /* JADX INFO: renamed from: M */
    Area getArea();

    void P(Area area);

    /* JADX INFO: renamed from: Xk */
    String getEntryRequestStatusValue();

    void Yi(String str);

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

    void h3(W<FacilityScheduleAnnotaion> w);

    /* JADX INFO: renamed from: jb */
    String getShowRestaurantMessage();

    /* JADX INFO: renamed from: k */
    String getParkTypeValue();

    void l(String str);

    void ma(boolean z);

    void n5(Long l);

    /* JADX INFO: renamed from: p7 */
    boolean getIsShowRestaurant();

    void ql(String str);
}
