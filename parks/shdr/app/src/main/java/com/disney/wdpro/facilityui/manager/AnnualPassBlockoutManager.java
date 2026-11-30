package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.views.ParkHoursHeader;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface AnnualPassBlockoutManager {

    public static class BlockoutDatesEvent extends ResponseEvent<List<Date>> {
    }

    @UIEvent
    BlockoutDatesEvent fetchBlockoutDates(Schedule.ScheduleType scheduleType, int i);

    @UIEvent
    BlockoutDatesEvent fetchBlockoutDates(ParkHoursHeader.Filter filter);

    @UIEvent
    BlockoutDatesEvent fetchBlockoutDates(ParkHoursHeader.Filter filter, int i);

    List<Date> loadBlockoutDates(Schedule.ScheduleType scheduleType, int i);
}
