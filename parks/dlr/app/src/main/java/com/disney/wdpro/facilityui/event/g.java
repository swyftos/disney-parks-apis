package com.disney.wdpro.facilityui.event;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.google.common.base.t;
import com.google.common.collect.h1;
import com.google.common.collect.m;
import com.google.common.collect.t2;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class g implements Serializable {
    private static final Set<Schedule.ScheduleType> CLOSED_FACILITY_TYPES = t2.j(new Schedule.ScheduleType[]{Schedule.ScheduleType.CLOSED, Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT, Schedule.ScheduleType.REFURBISHMENT});
    private String eventCreatorName;
    private m<String, Schedule> groupedSchedules;
    private List<Schedule> schedules;

    public g(List<Schedule> list) {
        this.eventCreatorName = "";
        this.schedules = list;
        this.groupedSchedules = m.M();
        g();
    }

    private void g() {
        this.groupedSchedules.clear();
        List<Schedule> list = this.schedules;
        if (list != null) {
            for (Schedule schedule : list) {
                this.groupedSchedules.put(schedule.getFacilityId(), schedule);
            }
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.schedules = (List) objectInputStream.readObject();
        this.groupedSchedules = m.M();
        g();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(new ArrayList(this.schedules));
    }

    public String a() {
        return this.eventCreatorName;
    }

    public Schedule.ScheduleType b(String str) {
        Iterator it = h1.e(this.groupedSchedules.get(str), new t() { // from class: com.disney.wdpro.facilityui.event.f
            public final boolean apply(Object obj) {
                return com.disney.wdpro.facilityui.adapters.d.l((Schedule) obj);
            }
        }).iterator();
        if (it.hasNext()) {
            return ((Schedule) it.next()).getType();
        }
        return null;
    }

    public List<Schedule> c(String str) {
        return new ArrayList(this.groupedSchedules.get(str));
    }

    public boolean d(String str) {
        return CLOSED_FACILITY_TYPES.contains(b(str));
    }

    public boolean e(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.eventCreatorName.equals(obj.getClass().getName());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (Objects.equals(this.schedules, gVar.schedules)) {
            return this.eventCreatorName.equals(gVar.eventCreatorName);
        }
        return false;
    }

    public boolean f(Facility facility, Date date) {
        List list = this.groupedSchedules.get(facility.getLevelThreeAncestorId());
        long time = date.getTime();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Schedule) it.next()).getEndDate() > time) {
                return false;
            }
        }
        return true;
    }

    public g(List<Schedule> list, Object obj) {
        this(list);
        if (obj != null) {
            this.eventCreatorName = obj.getClass().getName();
        }
    }

    public g(List<Schedule> list, String str) {
        this(list);
        if (str != null) {
            this.eventCreatorName = str;
        }
    }

    public g(String str, List<Schedule> list) {
        this.eventCreatorName = "";
        this.schedules = list;
        this.groupedSchedules = m.M();
        g();
    }
}
