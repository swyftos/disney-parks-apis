package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.AdapterKeys;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.model.parkhours.DashboardParkHourItem;
import com.disney.wdpro.facilityui.o2;
import com.google.common.collect.q1;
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

/* JADX INFO: loaded from: classes3.dex */
public class a1 implements p0 {
    static final int HOURS_AFTER_EXTRA_MAGIC_MORNING = 2;
    private static final String TYPE_EVENT_NIGHTTIME_FIREWORKS = "nighttime-spectacular-firework";
    private static final String TYPE_EVENT_PARADES = "parades";
    private static final String TYPE_EVENT_SHOWS = "shows";
    private static final String TYPE_FACILITY_ID_ENTERTAINMENT_VENUE = "Entertainment-Venue";
    private static final String TYPE_FACILITY_ID_THEME_PARK = "theme-park";
    private static final String TYPE_FACILITY_ID_WATER_PARK = "water-park";
    private final Context context;
    private final com.disney.wdpro.facilityui.fragments.y0 facilityConfig;
    private final oo.m facilityRepository;
    private final oo.n facilityStatusRepository;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;
    private n0 parkHoursConfig;
    private final oo.e0 schedulesRepository;
    private final List<gp.a0> themeParks;
    private final com.disney.wdpro.commons.x time;
    Comparator<com.disney.wdpro.facilityui.model.parkhours.f> parkHoursFacilityItemComparator = new Comparator() { // from class: com.disney.wdpro.facilityui.manager.q0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return this.a.x((com.disney.wdpro.facilityui.model.parkhours.f) obj, (com.disney.wdpro.facilityui.model.parkhours.f) obj2);
        }
    };
    final Comparator<gp.a0> parkHoursDashboardItemComparator = new Comparator() { // from class: com.disney.wdpro.facilityui.manager.r0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return this.a.y((gp.a0) obj, (gp.a0) obj2);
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
    public a1(Context context, oo.m mVar, oo.e0 e0Var, oo.n nVar, com.disney.wdpro.commons.x xVar, List<gp.a0> list, com.disney.wdpro.facilityui.fragments.y0 y0Var, com.disney.wdpro.commons.utils.l lVar) {
        this.context = context;
        this.facilityRepository = mVar;
        this.schedulesRepository = e0Var;
        this.facilityStatusRepository = nVar;
        this.time = xVar;
        this.themeParks = list;
        this.parkHoursConfig = y0Var.d();
        this.glueTextUtil = lVar;
        this.facilityConfig = y0Var;
    }

    public static /* synthetic */ boolean g(com.disney.wdpro.facilityui.event.g gVar, Date date, com.disney.wdpro.facilityui.model.parkhours.n nVar) {
        return (gVar.c(nVar.b().getId()).isEmpty() || gVar.d(nVar.b().getId()) || gVar.f(nVar.b(), date)) ? false : true;
    }

    public static /* synthetic */ boolean i(Set set, com.disney.wdpro.facilityui.model.parkhours.f fVar) {
        Facility facilityB = fVar.b();
        return set.contains(facilityB.getAncestorResortAreaId()) || set.contains(facilityB.getAncestorResortId()) || set.contains(facilityB.getAncestorLandId()) || set.contains(facilityB.getAncestorEntertainmentVenueId()) || set.contains(facilityB.getAncestorThemeParkId());
    }

    public static /* synthetic */ boolean j(Facility facility) {
        return Facility.FacilityDataType.THEME_PARK.equals(facility.getType()) || Facility.FacilityDataType.WATER_PARK.equals(facility.getType()) || Facility.FacilityDataType.ENTERTAINMENT_VENUE.equals(facility.getType()) || Facility.FacilityDataType.RESORT_AREA.equals(facility.getType()) || Facility.FacilityDataType.LAND.equals(facility.getType());
    }

    public static /* synthetic */ boolean k(com.disney.wdpro.facilityui.event.g gVar, Date date, com.disney.wdpro.facilityui.model.parkhours.a aVar) {
        return !gVar.f(aVar.b(), date);
    }

    private List<com.disney.wdpro.facilityui.model.parkhours.e> m(Date date, List<gp.a0> list) {
        return n(date, list, this.schedulesRepository.findParkHours(date));
    }

    private List<com.disney.wdpro.facilityui.model.parkhours.e> n(Date date, List<gp.a0> list, List<Schedule> list2) {
        com.google.common.base.s.s(date);
        ArrayList arrayListI = q1.i();
        Iterator<gp.a0> it = list.iterator();
        while (it.hasNext()) {
            arrayListI.add(it.next().getFacilityId());
        }
        com.disney.wdpro.dash.g<WaitTimeInfo> gVarB = this.facilityStatusRepository.b((String[]) arrayListI.toArray(new String[0]));
        ArrayList arrayListI2 = q1.i();
        Iterator<gp.a0> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayListI2.add(o(list2, it2.next(), this.themeParks.size(), gVarB));
        }
        return arrayListI2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private com.disney.wdpro.facilityui.model.parkhours.e o(List<Schedule> list, gp.a0 a0Var, int i, List<WaitTimeInfo> list2) {
        String str;
        ArrayList arrayList;
        String strC;
        String strC2 = this.glueTextUtil.c(this.context.getString(o2.cb_schedule_unavailable));
        ArrayList arrayListI = q1.i();
        ArrayList arrayListI2 = q1.i();
        ArrayList arrayListI3 = q1.i();
        ArrayList arrayListI4 = q1.i();
        ArrayList arrayListI5 = q1.i();
        ArrayList arrayListI6 = q1.i();
        ArrayList arrayListI7 = q1.i();
        String str2 = strC2;
        for (Schedule schedule : list) {
            if (schedule.getFacilityId().equalsIgnoreCase(a0Var.getFacilityId())) {
                str = str2;
                String strC3 = com.disney.wdpro.facilityui.util.g.c(this.context, this.time, schedule.getStartDate());
                arrayList = arrayListI;
                String strC4 = com.disney.wdpro.facilityui.util.g.c(this.context, this.time, schedule.getEndDate());
                String strC5 = this.glueTextUtil.c(this.context.getString(o2.cb_time_to_time));
                switch (a.$SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[schedule.getType().ordinal()]) {
                    case 1:
                        strC = String.format(strC5, strC3, strC4);
                        str2 = strC;
                        break;
                    case 2:
                        arrayList.add(String.format(strC5, strC3, strC4));
                        arrayListI4.add(new Schedule.Builder(schedule).startTime(strC3).endTime(strC4).build());
                        break;
                    case 3:
                        arrayListI2.add(String.format(strC5, strC3, strC4));
                        arrayListI4.add(new Schedule.Builder(schedule).startTime(strC3).endTime(strC4).build());
                        break;
                    case 4:
                        arrayListI6.add(String.format(strC5, strC3, strC4));
                        break;
                    case 5:
                        arrayListI7.add(String.format(strC5, strC3, strC4));
                        break;
                    case 6:
                        arrayListI3.add(String.format(strC5, strC3, strC4));
                        break;
                    case 7:
                        arrayListI5.add(String.format(strC5, strC3, strC4));
                        break;
                    case 8:
                        strC = this.glueTextUtil.c(this.context.getString(o2.cb_closed));
                        str2 = strC;
                        break;
                    case AdapterKeys.KEY_REVIEW_SERVICE_YOUR_WAY /* 9 */:
                        strC = this.glueTextUtil.c(this.context.getString(o2.cb_closed_for_refurbishment));
                        str2 = strC;
                        break;
                }
                arrayListI = arrayList;
            } else {
                str = str2;
                arrayList = arrayListI;
            }
            str2 = str;
            arrayListI = arrayList;
        }
        String str3 = str2;
        ArrayList arrayList2 = arrayListI;
        com.disney.wdpro.facilityui.model.parkhours.e.a aVar = new com.disney.wdpro.facilityui.model.parkhours.e.a();
        for (WaitTimeInfo waitTimeInfo : list2) {
            if (a0Var.getFacilityId().equals(waitTimeInfo.getFacilityId())) {
                aVar = v(waitTimeInfo);
                return new com.disney.wdpro.facilityui.model.parkhours.e(a0Var.getFacilityId(), this.context.getString(a0Var.getNameResourceId()), a0Var.getIconResourceId(), str3, arrayList2, arrayListI2, arrayListI6, arrayListI7, arrayListI3, i, arrayListI4, arrayListI5, aVar);
            }
        }
        return new com.disney.wdpro.facilityui.model.parkhours.e(a0Var.getFacilityId(), this.context.getString(a0Var.getNameResourceId()), a0Var.getIconResourceId(), str3, arrayList2, arrayListI2, arrayListI6, arrayListI7, arrayListI3, i, arrayListI4, arrayListI5, aVar);
    }

    private DashboardParkHourItem p(com.disney.wdpro.facilityui.model.parkhours.e eVar, Date date) {
        Schedule next;
        List<Schedule> listH = eVar.h();
        if (listH == null || listH.isEmpty()) {
            next = null;
        } else {
            listH.sort(new Comparator() { // from class: com.disney.wdpro.facilityui.manager.w0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Long.compare(((Schedule) obj).getStartDate(), ((Schedule) obj2).getStartDate());
                }
            });
            Iterator<Schedule> it = listH.iterator();
            next = null;
            while (it.hasNext()) {
                next = it.next();
                if (date.getTime() <= next.getEndDate() + com.disney.wdpro.commons.x.I(2)) {
                    break;
                }
            }
        }
        return new DashboardParkHourItem(eVar.e(), eVar.j(), eVar.g(), eVar.i(), next != null ? String.format(this.glueTextUtil.c(this.context.getString(o2.cb_time_to_time)), next.getStartTime(), next.getEndTime()) : null, next != null ? next.getType() : null);
    }

    private List<com.disney.wdpro.facilityui.model.parkhours.n> q(List<Facility> list, com.disney.wdpro.facilityui.event.g gVar, String str) {
        ArrayList arrayList = new ArrayList();
        for (Facility facility : list) {
            if (facility.getType() == Facility.FacilityDataType.ENTERTAINMENT || facility.getType() == Facility.FacilityDataType.EVENTS) {
                if (!TextUtils.isEmpty(facility.getAncestorThemePark()) || !TextUtils.isEmpty(facility.getAncestorEntertainmentVenue())) {
                    arrayList.add(new com.disney.wdpro.facilityui.model.parkhours.n.b(facility, this.context, this.time).h(gVar).g(str).f());
                }
            }
        }
        arrayList.sort(this.parkHoursFacilityItemComparator);
        return arrayList;
    }

    private List<? extends com.disney.wdpro.facilityui.model.parkhours.f> r(List<? extends com.disney.wdpro.facilityui.model.parkhours.f> list, gp.q qVar) {
        if (qVar == null || qVar.j().isEmpty()) {
            return list;
        }
        final Set<String> setJ = qVar.j();
        return com.google.common.collect.g0.q(list).k(new com.google.common.base.t() { // from class: com.disney.wdpro.facilityui.manager.z0
            public final boolean apply(Object obj) {
                return a1.i(setJ, (com.disney.wdpro.facilityui.model.parkhours.f) obj);
            }
        }).u();
    }

    private Set<String> s(List<Facility> list) {
        return com.google.common.collect.g0.q(list).k(new com.google.common.base.t() { // from class: com.disney.wdpro.facilityui.manager.x0
            public final boolean apply(Object obj) {
                return a1.j((Facility) obj);
            }
        }).y(new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.manager.y0
            public final Object apply(Object obj) {
                return ((Facility) obj).getId();
            }
        }).w();
    }

    private List<com.disney.wdpro.facilityui.model.parkhours.a> t(Date date, boolean z) {
        HashSet hashSet = new HashSet();
        Iterator<Schedule> it = this.schedulesRepository.b(date).iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getFacilityId());
        }
        ArrayList arrayList = new ArrayList();
        if (!hashSet.isEmpty()) {
            List<Facility> listC = this.facilityRepository.c(new ArrayList(hashSet), false);
            Set<String> setS = s(listC);
            for (Facility facility : listC) {
                if (w(facility, setS)) {
                    arrayList.add(z ? new com.disney.wdpro.facilityui.model.parkhours.j(facility) : new com.disney.wdpro.facilityui.model.parkhours.a(facility));
                }
            }
        }
        Collections.sort(arrayList, this.parkHoursFacilityItemComparator);
        return arrayList;
    }

    private List<com.disney.wdpro.facilityui.model.parkhours.a> u(Date date, boolean z) {
        HashSet hashSet = new HashSet();
        com.google.common.collect.o oVarK = com.google.common.collect.o.K();
        for (Schedule schedule : this.schedulesRepository.e(date)) {
            hashSet.add(schedule.getFacilityId());
            if (Arrays.asList(Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING, Schedule.ScheduleType.EXTRA_MAGIC_HOURS, Schedule.ScheduleType.EVENING_ENTRY, Schedule.ScheduleType.EARLY_ENTRY, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT, Schedule.ScheduleType.ALL_DAY_EVENT, Schedule.ScheduleType.PERFORMANCE_TIME, Schedule.ScheduleType.PARK_HOPPING).contains(schedule.getType())) {
                oVarK.put(schedule.getFacilityId(), schedule);
            }
        }
        HashMap map = new HashMap();
        if (!hashSet.isEmpty()) {
            List<Facility> listC = this.facilityRepository.c(new ArrayList(hashSet), false);
            Set<String> setS = s(listC);
            for (Facility facility : listC) {
                if (w(facility, setS)) {
                    Collection<Schedule> collection = oVarK.get(facility.getId());
                    if (collection.isEmpty()) {
                        map.put(facility.getId(), z ? new com.disney.wdpro.facilityui.model.parkhours.j(facility) : new com.disney.wdpro.facilityui.model.parkhours.a(facility));
                    } else {
                        ArrayList arrayListI = q1.i();
                        for (Schedule schedule2 : collection) {
                            String str = String.format(this.glueTextUtil.c(this.context.getString(o2.cb_time_to_time)), com.disney.wdpro.facilityui.util.g.c(this.context, this.time, schedule2.getStartDate()), com.disney.wdpro.facilityui.util.g.c(this.context, this.time, schedule2.getEndDate()));
                            arrayListI.add(str);
                            String strP = com.disney.wdpro.facilityui.adapters.d.p(arrayListI);
                            if (!str.isEmpty()) {
                                map.put(facility.getId(), z ? new com.disney.wdpro.facilityui.model.parkhours.j(facility, strP) : new com.disney.wdpro.facilityui.model.parkhours.a(facility));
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

    private com.disney.wdpro.facilityui.model.parkhours.e.a v(WaitTimeInfo waitTimeInfo) {
        String icon;
        String iconColor;
        int i = o2.cb_empty_string;
        if (waitTimeInfo.isCapacity()) {
            String strA = com.disney.wdpro.facilityui.util.n.INSTANCE.a(waitTimeInfo.getFacilityId());
            strA.getClass();
            switch (strA) {
                case "Entertainment-Venue":
                    i = o2.cb_finder_park_hours_capacity_entertainment_venue;
                    break;
                case "theme-park":
                    i = o2.cb_finder_park_hours_capacity_theme_park;
                    break;
                case "water-park":
                    i = o2.cb_finder_park_hours_capacity_water_park;
                    break;
            }
        } else if (waitTimeInfo.isParkingLotAtCapacity()) {
            i = o2.cb_common_parking_at_capacity;
        }
        String strC = this.glueTextUtil.c(this.context.getResources().getString(i));
        n0 n0VarD = this.facilityConfig.d();
        this.parkHoursConfig = n0VarD;
        ExperienceInfo.StylesConfig stylesConfigH = n0VarD.h();
        String textColor = com.disney.wdpro.facilityui.model.parkhours.e.a.DEFAULT_COLOR;
        if (stylesConfigH == null || this.parkHoursConfig.h().getParkHoursStatus() == null) {
            icon = null;
            iconColor = com.disney.wdpro.facilityui.model.parkhours.e.a.DEFAULT_COLOR;
        } else {
            ExperienceInfo.StylesConfig.ParkHoursStatus parkHoursStatus = this.parkHoursConfig.h().getParkHoursStatus();
            icon = parkHoursStatus.getIcon();
            iconColor = parkHoursStatus.getIconColor() != null ? parkHoursStatus.getIconColor() : com.disney.wdpro.facilityui.model.parkhours.e.a.DEFAULT_COLOR;
            if (parkHoursStatus.getTextColor() != null) {
                textColor = parkHoursStatus.getTextColor();
            }
        }
        return new com.disney.wdpro.facilityui.model.parkhours.e.a(strC, textColor, icon, iconColor);
    }

    private boolean w(Facility facility, Set<String> set) {
        return (Facility.FacilityDataType.THEME_PARK.equals(facility.getType()) || Facility.FacilityDataType.LAND.equals(facility.getType()) || Facility.FacilityDataType.ENTERTAINMENT_VENUE.equals(facility.getType()) || Facility.FacilityDataType.GUEST_SERVICES.equals(facility.getType()) || Facility.FacilityDataType.SPAS.equals(facility.getType()) || set.contains(facility.getAncestorEntertainmentVenueId()) || set.contains(facility.getAncestorLandId()) || set.contains(facility.getAncestorResortAreaId()) || set.contains(facility.getAncestorThemeParkId()) || set.contains(facility.getAncestorWaterParkId())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int x(com.disney.wdpro.facilityui.model.parkhours.f fVar, com.disney.wdpro.facilityui.model.parkhours.f fVar2) {
        int iIndexOf = this.parkHoursConfig.f().indexOf(fVar.d()) - this.parkHoursConfig.f().indexOf(fVar2.d());
        return iIndexOf == 0 ? fVar.b().getName().compareTo(fVar2.b().getName()) : iIndexOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int y(gp.a0 a0Var, gp.a0 a0Var2) {
        return this.parkHoursConfig.f().indexOf(a0Var.getFacilityId()) - this.parkHoursConfig.f().indexOf(a0Var2.getFacilityId());
    }

    private com.disney.wdpro.facilityui.event.g z() {
        return new com.disney.wdpro.facilityui.event.g(this.schedulesRepository.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facilityui.manager.p0
    public Future<p0.b> a(gp.q qVar) {
        p0.b bVar = new p0.b();
        final com.disney.wdpro.facilityui.event.g gVarZ = z();
        final Date dateV = com.disney.wdpro.commons.x.v();
        oo.m mVar = this.facilityRepository;
        Facility.FacilityDataType facilityDataType = Facility.FacilityDataType.ENTERTAINMENT;
        List<com.disney.wdpro.facilityui.model.parkhours.n> listQ = q(mVar.g(facilityDataType, n0.PARADES), gVarZ, TYPE_EVENT_PARADES);
        List<com.disney.wdpro.facilityui.model.parkhours.n> listQ2 = q(this.facilityRepository.g(facilityDataType, n0.FIREWORKS, n0.NIGHTTIME_SPECTACULAR), gVarZ, TYPE_EVENT_NIGHTTIME_FIREWORKS);
        List<com.disney.wdpro.facilityui.model.parkhours.n> listQ3 = q(this.facilityRepository.g(facilityDataType, n0.STAGE_SHOW, n0.SHOW, n0.STORYTELLING, n0.CONCERT), gVarZ, TYPE_EVENT_SHOWS);
        final com.google.common.base.t tVar = new com.google.common.base.t() { // from class: com.disney.wdpro.facilityui.manager.s0
            public final boolean apply(Object obj) {
                return a1.g(gVarZ, dateV, (com.disney.wdpro.facilityui.model.parkhours.n) obj);
            }
        };
        final com.google.common.base.t tVar2 = new com.google.common.base.t() { // from class: com.disney.wdpro.facilityui.manager.t0
            public final boolean apply(Object obj) {
                return a1.k(gVarZ, dateV, (com.disney.wdpro.facilityui.model.parkhours.a) obj);
            }
        };
        Iterable iterable = (Iterable) listQ.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.u0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return tVar.apply((com.disney.wdpro.facilityui.model.parkhours.n) obj);
            }
        }).collect(Collectors.toList());
        Iterable iterable2 = (Iterable) listQ2.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.u0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return tVar.apply((com.disney.wdpro.facilityui.model.parkhours.n) obj);
            }
        }).collect(Collectors.toList());
        Iterable iterable3 = (Iterable) listQ3.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.u0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return tVar.apply((com.disney.wdpro.facilityui.model.parkhours.n) obj);
            }
        }).collect(Collectors.toList());
        bVar.g(r(q1.j(iterable), qVar));
        bVar.f(r(q1.j(iterable2), qVar));
        bVar.k(r(q1.j(iterable3), qVar));
        bVar.j(gVarZ);
        List<com.disney.wdpro.facilityui.model.parkhours.a> listT = t(dateV, true);
        List<com.disney.wdpro.facilityui.model.parkhours.a> listU = u(dateV, true);
        Iterable iterable4 = (Iterable) listT.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.v0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return tVar2.apply((com.disney.wdpro.facilityui.model.parkhours.a) obj);
            }
        }).collect(Collectors.toList());
        Iterable iterable5 = (Iterable) listU.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.v0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return tVar2.apply((com.disney.wdpro.facilityui.model.parkhours.a) obj);
            }
        }).collect(Collectors.toList());
        bVar.i(r(q1.j(iterable4), qVar));
        bVar.h(r(q1.j(iterable5), qVar));
        bVar.setResult(true);
        return com.google.common.util.concurrent.i.e(bVar);
    }

    @Override // com.disney.wdpro.facilityui.manager.p0
    public List<DashboardParkHourItem> b(List<Schedule> list, Date date) {
        ArrayList arrayList = new ArrayList(this.parkHoursConfig.b());
        arrayList.sort(this.parkHoursDashboardItemComparator);
        List<com.disney.wdpro.facilityui.model.parkhours.e> listN = n(date, arrayList, list);
        ArrayList arrayList2 = new ArrayList(listN.size());
        Iterator<com.disney.wdpro.facilityui.model.parkhours.e> it = listN.iterator();
        while (it.hasNext()) {
            arrayList2.add(p(it.next(), date));
        }
        return arrayList2;
    }

    @Override // com.disney.wdpro.facilityui.manager.p0
    public com.disney.wdpro.dash.g<Schedule> c(Date date) {
        return this.schedulesRepository.findParkHours(date);
    }

    @Override // com.disney.wdpro.facilityui.manager.p0
    public Future<p0.a> d(Date date) {
        com.google.common.base.s.s(date);
        p0.a aVar = new p0.a();
        List<com.disney.wdpro.facilityui.model.parkhours.a> listT = t(date, false);
        List<com.disney.wdpro.facilityui.model.parkhours.a> listU = u(date, false);
        aVar.d(m(date, this.themeParks));
        aVar.f(listT);
        aVar.e(listU);
        aVar.setResult(true);
        return com.google.common.util.concurrent.i.e(aVar);
    }
}
