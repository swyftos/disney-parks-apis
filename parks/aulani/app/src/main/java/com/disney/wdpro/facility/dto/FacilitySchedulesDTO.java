package com.disney.wdpro.facility.dto;

import android.text.TextUtils;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.model.Schedule;
import com.google.common.collect.Lists;
import com.google.gson.annotations.SerializedName;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class FacilitySchedulesDTO {
    private List<ScheduleEntryDTO> schedules;

    @SerializedName("iSO8601TimeZone")
    private String timeZone;

    public List<Schedule> getSchedules(Time time, String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        List<ScheduleEntryDTO> list = this.schedules;
        if (list != null) {
            for (ScheduleEntryDTO scheduleEntryDTO : list) {
                arrayListNewArrayList.add(new Schedule.Builder().facilityId(str).date(parseDate(time, scheduleEntryDTO.getDate())).startDate(scheduleEntryDTO.getStartTimeEpoc(this.timeZone)).endDate(scheduleEntryDTO.getEndTimeEpoc(this.timeZone)).type(scheduleEntryDTO.getType()).build());
            }
        }
        return arrayListNewArrayList;
    }

    private Date parseDate(Time time, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return time.getServiceDateFormatter().parse(str);
        } catch (ParseException unused) {
            return null;
        }
    }
}
