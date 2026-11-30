package qt;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.fragments.y0;
import cu.DashboardParkHourItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.inject.Inject;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class t0 implements i0 {
    private final Context context;
    private final y0 facilityConfig;
    private final js.m facilityRepository;
    private final js.n facilityStatusRepository;
    private final bp.l glueTextUtil;
    private g0 parkHoursConfig;
    private final js.d0 schedulesRepository;
    private final List<au.z> themeParks;
    private final com.disney.wdpro.commons.x time;
    Comparator<cu.f> parkHoursFacilityItemComparator = new Comparator() { // from class: qt.j0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return this.a.x((cu.f) obj, (cu.f) obj2);
        }
    };
    final Comparator<au.z> parkHoursDashboardItemComparator = new Comparator() { // from class: qt.k0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return this.a.y((au.z) obj, (au.z) obj2);
        }
    };

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType;

        static {
            int[] iArr = new int[Schedule.ScheduleType.values().length];
            $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType = iArr;
            try {
                iArr[Schedule.ScheduleType.OPERATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.EXTRA_MAGIC_HOURS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.EARLY_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.EVENING_ENTRY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.SPECIAL_TICKETING_EVENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.PARK_HOPPING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.REFURBISHMENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    @Inject
    public t0(Context context, js.m mVar, js.d0 d0Var, js.n nVar, com.disney.wdpro.commons.x xVar, List<au.z> list, y0 y0Var, bp.l lVar) {
        this.context = context;
        this.facilityRepository = mVar;
        this.schedulesRepository = d0Var;
        this.facilityStatusRepository = nVar;
        this.time = xVar;
        this.themeParks = list;
        this.parkHoursConfig = y0Var.g();
        this.glueTextUtil = lVar;
        this.facilityConfig = y0Var;
    }

    public static /* synthetic */ boolean g(ws.g gVar, Date date, cu.n nVar) {
        return (gVar.c(nVar.b().getId()).isEmpty() || gVar.d(nVar.b().getId()) || gVar.f(nVar.b(), date)) ? false : true;
    }

    public static /* synthetic */ boolean i(Set set, cu.f fVar) {
        Facility facilityB = fVar.b();
        return set.contains(facilityB.getAncestorResortAreaId()) || set.contains(facilityB.getAncestorResortId()) || set.contains(facilityB.getAncestorLandId()) || set.contains(facilityB.getAncestorEntertainmentVenueId()) || set.contains(facilityB.getAncestorThemeParkId());
    }

    public static /* synthetic */ boolean j(Facility facility) {
        return Facility.FacilityDataType.THEME_PARK.equals(facility.getType()) || Facility.FacilityDataType.WATER_PARK.equals(facility.getType()) || Facility.FacilityDataType.ENTERTAINMENT_VENUE.equals(facility.getType()) || Facility.FacilityDataType.RESORT_AREA.equals(facility.getType()) || Facility.FacilityDataType.LAND.equals(facility.getType());
    }

    public static /* synthetic */ boolean k(ws.g gVar, Date date, cu.a aVar) {
        return !gVar.f(aVar.b(), date);
    }

    private List<cu.e> m(Date date, List<au.z> list) {
        return n(date, list, this.schedulesRepository.c(date));
    }

    private List<cu.e> n(Date date, List<au.z> list, List<Schedule> list2) {
        com.google.common.base.p.s(date);
        ArrayList arrayListH = com.google.common.collect.u0.h();
        Iterator<au.z> it = list.iterator();
        while (it.hasNext()) {
            arrayListH.add(it.next().getFacilityId());
        }
        dp.g<WaitTimeInfo> gVarB = this.facilityStatusRepository.b((String[]) arrayListH.toArray(new String[0]));
        ArrayList arrayListH2 = com.google.common.collect.u0.h();
        Iterator<au.z> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayListH2.add(o(list2, it2.next(), this.themeParks.size(), gVarB));
        }
        return arrayListH2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private cu.e o(List<Schedule> list, au.z zVar, int i, List<WaitTimeInfo> list2) {
        String str;
        ArrayList arrayList;
        String strC;
        String strC2 = this.glueTextUtil.c(this.context.getString(n2.cb_schedule_unavailable));
        ArrayList arrayListH = com.google.common.collect.u0.h();
        ArrayList arrayListH2 = com.google.common.collect.u0.h();
        ArrayList arrayListH3 = com.google.common.collect.u0.h();
        ArrayList arrayListH4 = com.google.common.collect.u0.h();
        ArrayList arrayListH5 = com.google.common.collect.u0.h();
        ArrayList arrayListH6 = com.google.common.collect.u0.h();
        ArrayList arrayListH7 = com.google.common.collect.u0.h();
        String str2 = strC2;
        for (Schedule schedule : list) {
            if (schedule.getFacilityId().equalsIgnoreCase(zVar.getFacilityId())) {
                str = str2;
                String strC3 = gu.g.c(this.context, this.time, schedule.getStartDate());
                arrayList = arrayListH;
                String strC4 = gu.g.c(this.context, this.time, schedule.getEndDate());
                String strC5 = this.glueTextUtil.c(this.context.getString(n2.cb_time_to_time));
                switch (a.$SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[schedule.getType().ordinal()]) {
                    case 1:
                        strC = String.format(strC5, strC3, strC4);
                        str2 = strC;
                        break;
                    case 2:
                        arrayList.add(String.format(strC5, strC3, strC4));
                        arrayListH4.add(new Schedule.Builder(schedule).startTime(strC3).endTime(strC4).build());
                        break;
                    case 3:
                        arrayListH2.add(String.format(strC5, strC3, strC4));
                        arrayListH4.add(new Schedule.Builder(schedule).startTime(strC3).endTime(strC4).build());
                        break;
                    case 4:
                        arrayListH6.add(String.format(strC5, strC3, strC4));
                        break;
                    case 5:
                        arrayListH7.add(String.format(strC5, strC3, strC4));
                        break;
                    case 6:
                        arrayListH3.add(String.format(strC5, strC3, strC4));
                        break;
                    case 7:
                        arrayListH5.add(String.format(strC5, strC3, strC4));
                        break;
                    case 8:
                        strC = this.glueTextUtil.c(this.context.getString(n2.cb_closed));
                        str2 = strC;
                        break;
                    case 9:
                        strC = this.glueTextUtil.c(this.context.getString(n2.cb_closed_for_refurbishment));
                        str2 = strC;
                        break;
                }
                arrayListH = arrayList;
            } else {
                str = str2;
                arrayList = arrayListH;
            }
            str2 = str;
            arrayListH = arrayList;
        }
        String str3 = str2;
        ArrayList arrayList2 = arrayListH;
        cu.e.a aVar = new cu.e.a();
        for (WaitTimeInfo waitTimeInfo : list2) {
            if (zVar.getFacilityId().equals(waitTimeInfo.getFacilityId())) {
                aVar = v(waitTimeInfo);
                return new cu.e(zVar.getFacilityId(), this.context.getString(zVar.getNameResourceId()), zVar.getIconResourceId(), str3, arrayList2, arrayListH2, arrayListH6, arrayListH7, arrayListH3, i, arrayListH4, arrayListH5, aVar);
            }
        }
        return new cu.e(zVar.getFacilityId(), this.context.getString(zVar.getNameResourceId()), zVar.getIconResourceId(), str3, arrayList2, arrayListH2, arrayListH6, arrayListH7, arrayListH3, i, arrayListH4, arrayListH5, aVar);
    }

    private DashboardParkHourItem p(cu.e eVar, Date date) {
        Schedule next;
        List<Schedule> listH = eVar.h();
        if (listH == null || listH.isEmpty()) {
            next = null;
        } else {
            listH.sort(new Comparator() { // from class: qt.l0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Long.compare(((Schedule) obj).getStartDate(), ((Schedule) obj2).getStartDate());
                }
            });
            Iterator<Schedule> it = listH.iterator();
            next = null;
            while (it.hasNext()) {
                next = it.next();
                if (date.getTime() <= next.getEndDate() + com.disney.wdpro.commons.x.w(2)) {
                    break;
                }
            }
        }
        return new DashboardParkHourItem(eVar.e(), eVar.j(), eVar.g(), eVar.i(), next != null ? String.format(this.glueTextUtil.c(this.context.getString(n2.cb_time_to_time)), next.getStartTime(), next.getEndTime()) : null, next != null ? next.getType() : null);
    }

    private List<cu.n> q(List<Facility> list, ws.g gVar, String str) {
        ArrayList arrayList = new ArrayList();
        for (Facility facility : list) {
            if (facility.getType() == Facility.FacilityDataType.ENTERTAINMENT || facility.getType() == Facility.FacilityDataType.EVENTS) {
                if (!TextUtils.isEmpty(facility.getAncestorThemePark()) || !TextUtils.isEmpty(facility.getAncestorEntertainmentVenue())) {
                    arrayList.add(new cu.n.b(facility, this.context, this.time).h(gVar).g(str).f());
                }
            }
        }
        arrayList.sort(this.parkHoursFacilityItemComparator);
        return arrayList;
    }

    private List<? extends cu.f> r(List<? extends cu.f> list, au.q qVar) {
        if (qVar == null || qVar.i().isEmpty()) {
            return list;
        }
        final Set<String> setI = qVar.i();
        return com.google.common.collect.x.m(list).i(new com.google.common.base.q() { // from class: qt.q0
            public final boolean apply(Object obj) {
                return t0.i(setI, (cu.f) obj);
            }
        }).o();
    }

    private Set<String> s(List<Facility> list) {
        return com.google.common.collect.x.m(list).i(new com.google.common.base.q() { // from class: qt.r0
            public final boolean apply(Object obj) {
                return t0.j((Facility) obj);
            }
        }).r(new com.google.common.base.h() { // from class: qt.s0
            public final Object apply(Object obj) {
                return ((Facility) obj).getId();
            }
        }).p();
    }

    private List<cu.a> t(Date date, boolean z) {
        HashSet hashSet = new HashSet();
        Iterator<Schedule> it = this.schedulesRepository.b(date).iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getFacilityId());
        }
        ArrayList arrayList = new ArrayList();
        if (!hashSet.isEmpty()) {
            List<Facility> listB = this.facilityRepository.b(new ArrayList(hashSet), false);
            Set<String> setS = s(listB);
            for (Facility facility : listB) {
                if (w(facility, setS)) {
                    arrayList.add(z ? new cu.j(facility) : new cu.a(facility));
                }
            }
        }
        Collections.sort(arrayList, this.parkHoursFacilityItemComparator);
        return arrayList;
    }

    private List<cu.a> u(Date date, boolean z) {
        HashSet hashSet = new HashSet();
        com.google.common.collect.k kVarL = com.google.common.collect.k.L();
        for (Schedule schedule : this.schedulesRepository.f(date)) {
            hashSet.add(schedule.getFacilityId());
            if (Arrays.asList(Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING, Schedule.ScheduleType.EXTRA_MAGIC_HOURS, Schedule.ScheduleType.EVENING_ENTRY, Schedule.ScheduleType.EARLY_ENTRY, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT, Schedule.ScheduleType.ALL_DAY_EVENT, Schedule.ScheduleType.PERFORMANCE_TIME, Schedule.ScheduleType.PARK_HOPPING).contains(schedule.getType())) {
                kVarL.put(schedule.getFacilityId(), schedule);
            }
        }
        HashMap map = new HashMap();
        if (!hashSet.isEmpty()) {
            List<Facility> listB = this.facilityRepository.b(new ArrayList(hashSet), false);
            Set<String> setS = s(listB);
            for (Facility facility : listB) {
                if (w(facility, setS)) {
                    Collection<Schedule> collection = kVarL.get(facility.getId());
                    if (collection.isEmpty()) {
                        map.put(facility.getId(), z ? new cu.j(facility) : new cu.a(facility));
                    } else {
                        ArrayList arrayListH = com.google.common.collect.u0.h();
                        for (Schedule schedule2 : collection) {
                            String str = String.format(this.glueTextUtil.c(this.context.getString(n2.cb_time_to_time)), gu.g.c(this.context, this.time, schedule2.getStartDate()), gu.g.c(this.context, this.time, schedule2.getEndDate()));
                            arrayListH.add(str);
                            String strP = ns.d.p(arrayListH);
                            if (!str.isEmpty()) {
                                map.put(facility.getId(), z ? new cu.j(facility, strP) : new cu.a(facility));
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList(map.values());
        arrayList.sort(this.parkHoursFacilityItemComparator);
        return arrayList;
    }

    private cu.e.a v(WaitTimeInfo waitTimeInfo) {
        String icon;
        String iconColor;
        int i = n2.cb_empty_string;
        if (waitTimeInfo.isCapacity()) {
            String strA = gu.n.INSTANCE.a(waitTimeInfo.getFacilityId());
            strA.getClass();
            switch (strA) {
                case "Entertainment-Venue":
                    i = n2.cb_finder_park_hours_capacity_entertainment_venue;
                    break;
                case "theme-park":
                    i = n2.cb_finder_park_hours_capacity_theme_park;
                    break;
                case "water-park":
                    i = n2.cb_finder_park_hours_capacity_water_park;
                    break;
            }
        } else if (waitTimeInfo.isParkingLotAtCapacity()) {
            i = n2.cb_common_parking_at_capacity;
        }
        String strC = this.glueTextUtil.c(this.context.getResources().getString(i));
        g0 g0VarG = this.facilityConfig.g();
        this.parkHoursConfig = g0VarG;
        String textColor = "#253b56";
        if (g0VarG.h() == null || this.parkHoursConfig.h().getParkHoursStatus() == null) {
            icon = null;
            iconColor = "#253b56";
        } else {
            ExperienceInfo.StylesConfig.ParkHoursStatus parkHoursStatus = this.parkHoursConfig.h().getParkHoursStatus();
            icon = parkHoursStatus.getIcon();
            iconColor = parkHoursStatus.getIconColor() != null ? parkHoursStatus.getIconColor() : "#253b56";
            if (parkHoursStatus.getTextColor() != null) {
                textColor = parkHoursStatus.getTextColor();
            }
        }
        return new cu.e.a(strC, textColor, icon, iconColor);
    }

    private boolean w(Facility facility, Set<String> set) {
        return (Facility.FacilityDataType.THEME_PARK.equals(facility.getType()) || Facility.FacilityDataType.LAND.equals(facility.getType()) || Facility.FacilityDataType.ENTERTAINMENT_VENUE.equals(facility.getType()) || Facility.FacilityDataType.GUEST_SERVICES.equals(facility.getType()) || Facility.FacilityDataType.SPAS.equals(facility.getType()) || set.contains(facility.getAncestorEntertainmentVenueId()) || set.contains(facility.getAncestorLandId()) || set.contains(facility.getAncestorResortAreaId()) || set.contains(facility.getAncestorThemeParkId()) || set.contains(facility.getAncestorWaterParkId())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int x(cu.f fVar, cu.f fVar2) {
        int iIndexOf = this.parkHoursConfig.f().indexOf(fVar.d()) - this.parkHoursConfig.f().indexOf(fVar2.d());
        return iIndexOf == 0 ? fVar.b().getName().compareTo(fVar2.b().getName()) : iIndexOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int y(au.z zVar, au.z zVar2) {
        return this.parkHoursConfig.f().indexOf(zVar.getFacilityId()) - this.parkHoursConfig.f().indexOf(zVar2.getFacilityId());
    }

    private ws.g z() {
        return new ws.g(this.schedulesRepository.a());
    }

    @Override // qt.i0
    public List<DashboardParkHourItem> a(List<Schedule> list, Date date) {
        ArrayList arrayList = new ArrayList(this.parkHoursConfig.b());
        arrayList.sort(this.parkHoursDashboardItemComparator);
        List<cu.e> listN = n(date, arrayList, list);
        ArrayList arrayList2 = new ArrayList(listN.size());
        Iterator<cu.e> it = listN.iterator();
        while (it.hasNext()) {
            arrayList2.add(p(it.next(), date));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qt.i0
    public Future<i0.b> b(au.q qVar) {
        i0.b bVar = new i0.b();
        final ws.g gVarZ = z();
        final Date dateN = com.disney.wdpro.commons.x.n();
        js.m mVar = this.facilityRepository;
        Facility.FacilityDataType facilityDataType = Facility.FacilityDataType.ENTERTAINMENT;
        List<cu.n> listQ = q(mVar.f(facilityDataType, "Parade"), gVarZ, "parades");
        List<cu.n> listQ2 = q(this.facilityRepository.f(facilityDataType, "Fireworks", "Nighttime Spectacular"), gVarZ, "nighttime-spectacular-firework");
        List<cu.n> listQ3 = q(this.facilityRepository.f(facilityDataType, "Stage Show", "Show", "Storytelling", "Concert"), gVarZ, "shows");
        final com.google.common.base.q qVar2 = new com.google.common.base.q() { // from class: qt.m0
            public final boolean apply(Object obj) {
                return t0.g(gVarZ, dateN, (cu.n) obj);
            }
        };
        final com.google.common.base.q qVar3 = new com.google.common.base.q() { // from class: qt.n0
            public final boolean apply(Object obj) {
                return t0.k(gVarZ, dateN, (cu.a) obj);
            }
        };
        Iterable iterable = (Iterable) listQ.stream().filter(new Predicate() { // from class: qt.o0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return qVar2.apply((cu.n) obj);
            }
        }).collect(Collectors.toList());
        Iterable iterable2 = (Iterable) listQ2.stream().filter(new Predicate() { // from class: qt.o0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return qVar2.apply((cu.n) obj);
            }
        }).collect(Collectors.toList());
        Iterable iterable3 = (Iterable) listQ3.stream().filter(new Predicate() { // from class: qt.o0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return qVar2.apply((cu.n) obj);
            }
        }).collect(Collectors.toList());
        bVar.g(r(com.google.common.collect.u0.i(iterable), qVar));
        bVar.f(r(com.google.common.collect.u0.i(iterable2), qVar));
        bVar.k(r(com.google.common.collect.u0.i(iterable3), qVar));
        bVar.j(gVarZ);
        List<cu.a> listT = t(dateN, true);
        List<cu.a> listU = u(dateN, true);
        Iterable iterable4 = (Iterable) listT.stream().filter(new Predicate() { // from class: qt.p0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return qVar3.apply((cu.a) obj);
            }
        }).collect(Collectors.toList());
        Iterable iterable5 = (Iterable) listU.stream().filter(new Predicate() { // from class: qt.p0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return qVar3.apply((cu.a) obj);
            }
        }).collect(Collectors.toList());
        bVar.i(r(com.google.common.collect.u0.i(iterable4), qVar));
        bVar.h(r(com.google.common.collect.u0.i(iterable5), qVar));
        bVar.setResult(true);
        return com.google.common.util.concurrent.i.d(bVar);
    }

    @Override // qt.i0
    public dp.g<Schedule> c(Date date) {
        return (dp.g) this.schedulesRepository.c(date);
    }

    @Override // qt.i0
    public Future<i0.a> d(Date date) {
        com.google.common.base.p.s(date);
        i0.a aVar = new i0.a();
        List<cu.a> listT = t(date, false);
        List<cu.a> listU = u(date, false);
        aVar.d(m(date, this.themeParks));
        aVar.f(listT);
        aVar.e(listU);
        aVar.setResult(true);
        return com.google.common.util.concurrent.i.d(aVar);
    }
}
