package com.disney.wdpro.facility.dto;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ScheduleDTO {
    private List<ScheduleDTO> childSchedules;
    private String id;
    private Schedule schedule;

    public static class Schedule {
        private List<ScheduleEntryDTO> schedules = new ArrayList();
        private String timeZone;

        public List<ScheduleEntryDTO> getSchedules() {
            return this.schedules;
        }

        public String getTimeZone() {
            return this.timeZone;
        }
    }

    public List<ScheduleDTO> getChildSchedules() {
        return this.childSchedules;
    }

    public String getId() {
        return this.id;
    }

    public Schedule getSchedule() {
        return this.schedule;
    }
}
