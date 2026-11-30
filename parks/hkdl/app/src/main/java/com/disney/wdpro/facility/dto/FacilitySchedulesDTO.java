package com.disney.wdpro.facility.dto;

import android.text.TextUtils;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Schedule;
import com.google.common.collect.u0;
import com.google.gson.annotations.SerializedName;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class FacilitySchedulesDTO {
    private List<ScheduleEntryDTO> schedules;

    @SerializedName("iSO8601TimeZone")
    private String timeZone;

    private Date parseDate(x xVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return xVar.q().parse(str);
        } catch (ParseException unused) {
            return null;
        }
    }

    public List<Schedule> getSchedules(x xVar, String str) {
        ArrayList arrayListH = u0.h();
        List<ScheduleEntryDTO> list = this.schedules;
        if (list != null) {
            for (ScheduleEntryDTO scheduleEntryDTO : list) {
                arrayListH.add(new Schedule.Builder().facilityId(str).date(parseDate(xVar, scheduleEntryDTO.getDate())).startDate(scheduleEntryDTO.getStartTimeEpoc(this.timeZone)).endDate(scheduleEntryDTO.getEndTimeEpoc(this.timeZone)).type(scheduleEntryDTO.getType()).build());
            }
        }
        return arrayListH;
    }
}
