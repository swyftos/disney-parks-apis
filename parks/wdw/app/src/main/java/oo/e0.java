package oo;

import com.disney.wdpro.facility.model.CalendarFacilitySchedules;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface e0 {
    List<Schedule> a();

    List<Schedule> b(Date date);

    com.disney.wdpro.dash.g<CalendarFacilitySchedules> c(Date date);

    com.disney.wdpro.dash.g<Schedule> d();

    List<Schedule> e(Date date);

    List<Schedule> f(Facility.FacilityDataType facilityDataType);

    List<Schedule> findParkHours(Date date);

    List<Schedule> g(String str);

    List<Schedule> h(String str, Date date);
}
