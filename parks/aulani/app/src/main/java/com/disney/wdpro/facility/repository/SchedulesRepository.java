package com.disney.wdpro.facility.repository;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface SchedulesRepository {
    List<Schedule> findParkHours(Date date);

    List<Schedule> findPrivateEvents(Date date);

    List<Schedule> findRefurbishments(Date date);

    List<Schedule> findTodayScheduleByFacilityId(String str);

    List<Schedule> findTodaySchedules();

    List<Schedule> findTodaySchedulesByFacilityIdAndCurrentTime(String str, long j);

    List<Schedule> findTodaySchedulesByFacilityType(Facility.FacilityDataType facilityDataType);
}
