package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityScheduleAnnotaion;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour;

/* JADX INFO: renamed from: io.realm.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_data_GreetingScheduleRealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface InterfaceC1608t2 {
    void C6(W<GreetingOperatingHour> w);

    /* JADX INFO: renamed from: G5 */
    W<GreetingOperatingHour> getOperatingHours();

    /* JADX INFO: renamed from: M */
    Area getArea();

    void P(Area area);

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

    /* JADX INFO: renamed from: k */
    String getParkTypeValue();

    void l(String str);

    void n5(Long l);
}
