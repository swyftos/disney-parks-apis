package ws;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.google.common.base.q;
import com.google.common.collect.k;
import com.google.common.collect.r0;
import com.google.common.collect.u1;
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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class g implements Serializable {
    private static final Set<Schedule.ScheduleType> CLOSED_FACILITY_TYPES = u1.g(new Schedule.ScheduleType[]{Schedule.ScheduleType.CLOSED, Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT, Schedule.ScheduleType.REFURBISHMENT});
    private String eventCreatorName;
    private k<String, Schedule> groupedSchedules;
    private List<Schedule> schedules;

    public g(List<Schedule> list) {
        this.eventCreatorName = "";
        this.schedules = list;
        this.groupedSchedules = k.L();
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
        this.groupedSchedules = k.L();
        g();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(new ArrayList(this.schedules));
    }

    public String a() {
        return this.eventCreatorName;
    }

    public Schedule.ScheduleType b(String str) {
        Iterator it = r0.e(this.groupedSchedules.J(str), new q() { // from class: ws.f
            public final boolean apply(Object obj) {
                return ns.d.l((Schedule) obj);
            }
        }).iterator();
        if (it.hasNext()) {
            return ((Schedule) it.next()).getType();
        }
        return null;
    }

    public List<Schedule> c(String str) {
        return new ArrayList(this.groupedSchedules.J(str));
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
        List listJ = this.groupedSchedules.J(facility.getLevelThreeAncestorId());
        long time = date.getTime();
        Iterator it = listJ.iterator();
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
        this.groupedSchedules = k.L();
        g();
    }
}
