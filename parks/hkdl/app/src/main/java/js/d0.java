package js;

import com.disney.wdpro.facility.model.CalendarFacilitySchedules;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface d0 {
    List<Schedule> a();

    List<Schedule> b(Date date);

    List<Schedule> c(Date date);

    dp.g<CalendarFacilitySchedules> d(Date date);

    dp.g<Schedule> e();

    List<Schedule> f(Date date);

    List<Schedule> g(Facility.FacilityDataType facilityDataType);

    List<Schedule> h(String str);
}
