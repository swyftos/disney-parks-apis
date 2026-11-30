package com.disney.wdpro.wayfindingui.utils;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.google.common.collect.w2;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes30.dex */
public final class f {
    private static final long CLOSING_SOON_THRESHOLD = x.N(60);

    public static /* synthetic */ int a(Schedule schedule, Schedule schedule2) {
        return (int) (schedule.getStartDate() - schedule2.getStartDate());
    }

    public static /* synthetic */ int b(Schedule schedule, Schedule schedule2) {
        return (int) (schedule.getStartDate() - schedule2.getStartDate());
    }

    public static /* synthetic */ boolean c(Schedule schedule) {
        return schedule.getType() == Schedule.ScheduleType.OPERATING || schedule.getType() == Schedule.ScheduleType.PERFORMANCE_TIME || schedule.getType() == Schedule.ScheduleType.EXTRA_MAGIC_HOURS || schedule.getType() == Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING || schedule.getType() == Schedule.ScheduleType.ALL_DAY_EVENT || schedule.getType() == Schedule.ScheduleType.SPECIAL_TICKETING_EVENT;
    }

    public static long d(long j, com.disney.wdpro.wayfinding.model.d dVar) {
        com.google.common.base.s.s(dVar);
        return j + (dVar.f() * 60000);
    }

    public static int e(long j, List<Schedule> list, List<WaitTimeInfo> list2, x xVar) {
        if (v(Schedule.ScheduleType.REFURBISHMENT, w(list))) {
            return r90.i.cb_facility_closed_for_refurbishment;
        }
        if (r(list2)) {
            return r90.i.cb_facility_temporary_closed;
        }
        SortedSet<Schedule> sortedSetO = o(j, list, xVar);
        if (v(Schedule.ScheduleType.CLOSED, sortedSetO)) {
            return r90.i.cb_operating_hours_closed;
        }
        SortedSet sortedSetC = w2.c(sortedSetO, new com.google.common.base.t() { // from class: com.disney.wdpro.wayfindingui.utils.b
            public final boolean apply(Object obj) {
                return f.c((Schedule) obj);
            }
        });
        boolean zV = v(Schedule.ScheduleType.PERFORMANCE_TIME, sortedSetC);
        long jK = k(j, sortedSetC);
        boolean z = jK != 0;
        boolean zU = u(j, sortedSetC);
        boolean zP = p(j, sortedSetC);
        if (!zV) {
            if (zU) {
                if (zP) {
                    return z ? r90.i.cb_operating_hours_reopening_at : r90.i.cb_operating_hours_closing_at;
                }
            } else {
                if (z) {
                    return t(jK, sortedSetC) ? r90.i.cb_facility_closed_next_opening : r90.i.cb_operating_hours_opening_at;
                }
                if (s(sortedSetC, j, xVar)) {
                    return r90.i.cb_operating_hours_closing_at;
                }
                if (q(sortedSetC, j, xVar)) {
                    return r90.i.cb_facility_closed_next_opening;
                }
            }
        }
        return 0;
    }

    public static long f(long j, List<Schedule> list, x xVar) {
        for (Schedule schedule : o(j, list, xVar)) {
            if (x(xVar.i().getTimeInMillis(), schedule)) {
                return schedule.getEndDate();
            }
        }
        return 0L;
    }

    public static long g(long j, List<Schedule> list, x xVar) {
        SortedSet<Schedule> sortedSetO = o(j, list, xVar);
        if (sortedSetO == null || sortedSetO.isEmpty()) {
            return 0L;
        }
        return sortedSetO.first().getStartDate();
    }

    public static long h(long j, List<Schedule> list, x xVar) {
        for (Schedule schedule : o(j, list, xVar)) {
            if (j <= schedule.getEndDate()) {
                return schedule.getEndDate();
            }
        }
        return 0L;
    }

    private static String i(long j, List<Schedule> list, x xVar) {
        return y(h(j, list, xVar), xVar);
    }

    public static long j(long j, List<Schedule> list, x xVar) {
        return k(j, o(j, list, xVar));
    }

    private static long k(long j, SortedSet<Schedule> sortedSet) {
        for (Schedule schedule : sortedSet) {
            if (j <= schedule.getStartDate()) {
                return schedule.getStartDate();
            }
        }
        return 0L;
    }

    private static String l(long j, List<Schedule> list, x xVar) {
        return y(j(j, list, xVar), xVar);
    }

    private static SortedSet<Schedule> m(SortedSet<Schedule> sortedSet, x xVar, long j) {
        Schedule scheduleLast = sortedSet.last();
        return !xVar.J(scheduleLast.getStartDate(), j) ? sortedSet.headSet(scheduleLast) : sortedSet;
    }

    public static String n(Context context, long j, com.disney.wdpro.wayfinding.model.d dVar, int i, List<Schedule> list, x xVar, com.disney.wdpro.commons.utils.l lVar) {
        com.google.common.base.s.s(dVar);
        if (list == null || i == 0) {
            return "";
        }
        long jD = d(j, dVar);
        String strL = l(jD, list, xVar);
        String strC = lVar.c(context.getResources().getString(i));
        if (i == r90.i.cb_operating_hours_opening_at || (i == r90.i.cb_facility_closed_next_opening && strL != null && strL.length() > 0)) {
            return String.format(strC, strL);
        }
        String strI = i(jD, list, xVar);
        if (i == r90.i.cb_operating_hours_closing_at && strI != null && strI.length() > 0) {
            return String.format(strC, strI);
        }
        if (i == r90.i.cb_operating_hours_reopening_at && strL != null && strL.length() > 0) {
            return String.format(strC, strI, strL);
        }
        if (i == r90.i.cb_operating_hours_closing_at) {
            return String.format(strC, y(f(jD, list, xVar), xVar));
        }
        return i == r90.i.cb_facility_closed_next_opening ? String.format(strC, y(g(jD, list, xVar), xVar)) : strC;
    }

    private static SortedSet<Schedule> o(long j, List<Schedule> list, x xVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        calendar.add(5, 1);
        calendar.set(11, calendar.getActualMinimum(11));
        calendar.set(12, calendar.getActualMinimum(12));
        calendar.set(13, calendar.getActualMinimum(13));
        long timeInMillis = calendar.getTimeInMillis();
        TreeSet treeSet = new TreeSet(new Comparator() { // from class: com.disney.wdpro.wayfindingui.utils.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return f.b((Schedule) obj, (Schedule) obj2);
            }
        });
        for (Schedule schedule : list) {
            boolean zJ = xVar.J(j, schedule.getStartDate());
            boolean zX = x(timeInMillis, schedule);
            if (zJ || zX) {
                treeSet.add(schedule);
            }
        }
        if (!treeSet.isEmpty() && x(timeInMillis, (Schedule) treeSet.last())) {
            Schedule schedule2 = (Schedule) treeSet.last();
            SortedSet<Schedule> sortedSetM = m(treeSet, xVar, j);
            Schedule scheduleLast = (sortedSetM == null || sortedSetM.isEmpty()) ? null : sortedSetM.last();
            calendar.setTime(new Date(j));
            calendar.set(11, calendar.getActualMaximum(11));
            calendar.set(12, calendar.getActualMaximum(12));
            long timeInMillis2 = calendar.getTimeInMillis();
            if (scheduleLast != null && x(timeInMillis2, scheduleLast)) {
                calendar.setTimeInMillis(scheduleLast.getStartDate());
                Schedule.Builder builder = new Schedule.Builder();
                builder.facilityId(scheduleLast.getFacilityId());
                builder.id(scheduleLast.getId());
                builder.type(scheduleLast.getType());
                builder.date(calendar.getTime());
                builder.startTime(scheduleLast.getStartTime());
                builder.startDate(scheduleLast.getStartDate());
                builder.endTime(schedule2.getEndTime());
                builder.endDate(schedule2.getEndDate());
                Schedule scheduleBuild = builder.build();
                treeSet.remove(schedule2);
                treeSet.remove(scheduleLast);
                treeSet.add(scheduleBuild);
                return treeSet;
            }
            treeSet.remove(schedule2);
        }
        return treeSet;
    }

    private static boolean p(long j, SortedSet<Schedule> sortedSet) {
        for (Schedule schedule : sortedSet) {
            if (schedule.getEndDate() - CLOSING_SOON_THRESHOLD < j && j < schedule.getEndDate()) {
                return true;
            }
        }
        return false;
    }

    private static boolean q(SortedSet<Schedule> sortedSet, long j, x xVar) {
        return sortedSet != null && !sortedSet.isEmpty() && j > sortedSet.first().getEndDate() && xVar.i().getTimeInMillis() > sortedSet.first().getEndDate();
    }

    private static boolean r(List<WaitTimeInfo> list) {
        return ((List) list.stream().filter(new Predicate() { // from class: com.disney.wdpro.wayfindingui.utils.d
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((WaitTimeInfo) obj).isDown();
            }
        }).collect(Collectors.toList())).size() > 0;
    }

    private static boolean s(SortedSet<Schedule> sortedSet, long j, x xVar) {
        if (sortedSet == null || sortedSet.isEmpty() || j <= sortedSet.first().getEndDate()) {
            return false;
        }
        return x(xVar.i().getTimeInMillis(), sortedSet.first());
    }

    private static boolean t(long j, SortedSet<Schedule> sortedSet) {
        return sortedSet.first().getStartDate() == j;
    }

    private static boolean u(long j, SortedSet<Schedule> sortedSet) {
        Iterator<Schedule> it = sortedSet.iterator();
        while (it.hasNext()) {
            if (x(j, it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean v(Schedule.ScheduleType scheduleType, SortedSet<Schedule> sortedSet) {
        Iterator<Schedule> it = sortedSet.iterator();
        while (it.hasNext()) {
            if (it.next().getType() == scheduleType) {
                return true;
            }
        }
        return false;
    }

    private static SortedSet<Schedule> w(List<Schedule> list) {
        TreeSet treeSet = new TreeSet(new Comparator() { // from class: com.disney.wdpro.wayfindingui.utils.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return f.a((Schedule) obj, (Schedule) obj2);
            }
        });
        treeSet.addAll(list);
        return treeSet;
    }

    private static boolean x(long j, Schedule schedule) {
        return schedule.getStartDate() <= j && j <= schedule.getEndDate();
    }

    public static String y(long j, x xVar) {
        return j == 0 ? "" : xVar.h(new Date(j), "hh:mm a");
    }

    public static String z(Context context, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.wayfinding.model.f fVar, List<String> list, com.disney.wdpro.commons.utils.l lVar) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            WaitTimeInfo waitTimeInfoH = iVar.h(it.next());
            if (waitTimeInfoH != null && waitTimeInfoH.isClosed() && fVar == com.disney.wdpro.wayfinding.model.f.SKYLINER) {
                return lVar.c(context.getResources().getString(r90.i.cb_skyliner_service_down));
            }
        }
        return null;
    }
}
