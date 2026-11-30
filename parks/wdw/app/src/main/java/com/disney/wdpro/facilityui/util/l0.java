package com.disney.wdpro.facilityui.util;

import com.disney.wdpro.facility.model.Schedule;
import com.google.common.collect.q1;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class l0 {
    private final com.disney.wdpro.commons.x time;

    class a implements com.google.common.base.t<Schedule> {
        final /* synthetic */ Schedule.ScheduleType[] val$types;

        a(Schedule.ScheduleType[] scheduleTypeArr) {
            this.val$types = scheduleTypeArr;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Schedule schedule) {
            for (Schedule.ScheduleType scheduleType : this.val$types) {
                if (scheduleType == schedule.getType()) {
                    return true;
                }
            }
            return false;
        }
    }

    class b implements com.google.common.base.t<Schedule> {
        final /* synthetic */ Date val$day;

        b(Date date) {
            this.val$day = date;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Schedule schedule) {
            if (schedule != null) {
                return l0.this.time.K(this.val$day, schedule.getDate()) || l0.this.time.M(schedule.getDate().getTime());
            }
            return false;
        }
    }

    @Inject
    public l0(com.disney.wdpro.commons.x xVar) {
        this.time = xVar;
    }

    public List<Schedule> b(Date date, List<Schedule> list) {
        return list == null ? Collections.EMPTY_LIST : q1.j(com.google.common.collect.u.b(list, new b(date)));
    }

    public List<Schedule> c(Date date, List<Schedule> list, Schedule.ScheduleType... scheduleTypeArr) {
        return d(b(date, list), scheduleTypeArr);
    }

    public List<Schedule> d(List<Schedule> list, Schedule.ScheduleType... scheduleTypeArr) {
        com.google.common.base.s.s(scheduleTypeArr);
        return list == null ? Collections.EMPTY_LIST : q1.j(com.google.common.collect.u.b(list, new a(scheduleTypeArr)));
    }
}
