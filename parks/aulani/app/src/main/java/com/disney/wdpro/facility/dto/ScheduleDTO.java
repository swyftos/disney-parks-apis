package com.disney.wdpro.facility.dto;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ScheduleDTO {
    private List<ScheduleDTO> childSchedules;
    private String id;
    private Schedule schedule;

    public String getId() {
        return this.id;
    }

    public Schedule getSchedule() {
        return this.schedule;
    }

    public List<ScheduleDTO> getChildSchedules() {
        return this.childSchedules;
    }

    public static class Schedule {
        private List<ScheduleEntryDTO> schedules = new ArrayList();
        private String timeZone;

        public String getTimeZone() {
            return this.timeZone;
        }

        public List<ScheduleEntryDTO> getSchedules() {
            return this.schedules;
        }
    }
}
