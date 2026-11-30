package com.disney.wdpro.facilityui.event;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.google.common.base.Predicate;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class SchedulesEvent implements Serializable {
    private final ArrayListMultimap<String, Schedule> groupedSchedules;

    public SchedulesEvent(Multimap<String, Schedule> multimap) {
        this.groupedSchedules = ArrayListMultimap.create(multimap == null ? ArrayListMultimap.create() : multimap);
    }

    public SchedulesEvent(String str, List<Schedule> list) {
        ArrayListMultimap<String, Schedule> arrayListMultimapCreate = ArrayListMultimap.create();
        this.groupedSchedules = arrayListMultimapCreate;
        arrayListMultimapCreate.putAll(str, list);
    }

    private Schedule.ScheduleType getScheduleType(Iterable<Schedule> iterable) {
        ArrayList arrayListNewArrayList = Lists.newArrayList(iterable);
        if (arrayListNewArrayList.size() > 1) {
            Iterator it = arrayListNewArrayList.iterator();
            while (it.hasNext()) {
                Schedule.ScheduleType type = ((Schedule) it.next()).getType();
                Schedule.ScheduleType scheduleType = Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT;
                if (type.equals(scheduleType)) {
                    return scheduleType;
                }
            }
        }
        Iterator<Schedule> it2 = iterable.iterator();
        if (it2.hasNext()) {
            return it2.next().getType();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSameDay(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    public Schedule.ScheduleType getFacilityScheduleType(String str) {
        return getScheduleType(Iterables.filter(this.groupedSchedules.get((Object) str), new Predicate<Schedule>() { // from class: com.disney.wdpro.facilityui.event.SchedulesEvent.1
            @Override // com.google.common.base.Predicate
            public boolean apply(Schedule schedule) {
                return FinderAdapterUtils.isWithinSchedule(schedule);
            }
        }));
    }

    public Schedule.ScheduleType getFacilityScheduleType(String str, final Date date) {
        return getScheduleType(Iterables.filter(this.groupedSchedules.get((Object) str), new Predicate<Schedule>() { // from class: com.disney.wdpro.facilityui.event.SchedulesEvent.2
            @Override // com.google.common.base.Predicate
            public boolean apply(Schedule schedule) {
                return SchedulesEvent.this.isSameDay(schedule.getDate(), date);
            }
        }));
    }

    public List<Schedule> getSchedulesForFacility(String str) {
        return this.groupedSchedules.get((Object) str);
    }
}
