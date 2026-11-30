package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.model.DineTimeComparator;
import com.disney.wdpro.dine.model.MealPeriodDineTime;
import com.disney.wdpro.dine.util.DiningTimesHelper;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facility.model.Schedule;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.g0;
import com.google.common.collect.g2;
import com.google.common.collect.q1;
import com.google.common.collect.u;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import oo.a0;

/* JADX INFO: loaded from: classes33.dex */
public class DineFacilityManagerImpl implements DineFacilityManager {
    public static final String DINING_EVENT_EXPERIENCE = "Dining Event";
    public static final String MEAL_TYPE_BREAKFAST = "Breakfast";
    public static final String MEAL_TYPE_BRUNCH = "Brunch";
    public static final String MEAL_TYPE_DINNER = "Dinner";
    public static final String MEAL_TYPE_LUNCH = "Lunch";
    public static final String MEAL_TYPE_SPECIAL = "Special";
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private final DiningTimesHelper diningTimesHelper;
    private final a0 mMealPeriodRepository;
    private final x mTime;
    private final RemoteConfiguration remoteConfiguration;
    private t<MealPeriod> operatingMealsFilter = new t() { // from class: com.disney.wdpro.dine.service.manager.j
        public final boolean apply(Object obj) {
            return DineFacilityManagerImpl.a((MealPeriod) obj);
        }
    };
    private final DineTimeComparator dineTimeComparator = new DineTimeComparator();

    @Inject
    DineFacilityManagerImpl(x xVar, a0 a0Var, DiningTimesHelper diningTimesHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        this.mTime = xVar;
        this.mMealPeriodRepository = a0Var;
        this.diningTimesHelper = diningTimesHelper;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    public static /* synthetic */ boolean a(MealPeriod mealPeriod) {
        return mealPeriod != null && Schedule.ScheduleType.OPERATING.getType().equals(mealPeriod.getScheduleType());
    }

    public static /* synthetic */ boolean b(String str, MealPeriod mealPeriod) {
        return str != null && str.contains(mealPeriod.getId());
    }

    public static /* synthetic */ int c(MealPeriod mealPeriod, MealPeriod mealPeriod2) {
        String startTime = mealPeriod.getStartTime();
        String startTime2 = mealPeriod2.getStartTime();
        if (y.b(startTime) || y.b(startTime2)) {
            return 0;
        }
        return startTime.compareTo(startTime2);
    }

    private List<MealPeriodDineTime> filterAndTransformToMealPeriodDineTimes(String str, List<MealPeriod> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (MealPeriod mealPeriod : list) {
            if (mealPeriod != null && isValidMealPeriod(mealPeriod) && isValidExperience(str, mealPeriod)) {
                try {
                    if (!arrayList2.contains(mealPeriod.getMealType())) {
                        arrayList2.add(mealPeriod.getMealType());
                        arrayList.add(new MealPeriodDineTime(this.mTime, mealPeriod));
                    }
                } catch (RuntimeException e) {
                    e.getMessage();
                }
            }
        }
        return arrayList;
    }

    private List<DineTime> getDineTimesFilteredBySelectedDay(Calendar calendar) {
        return getDineTimesFilteredBySelectedDay(calendar, this.diningTimesHelper.getAllDineTimes());
    }

    private List<MealPeriod> getMealPeriodsForFacility(String str, Calendar calendar) {
        return g2.from(new Comparator() { // from class: com.disney.wdpro.dine.service.manager.k
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DineFacilityManagerImpl.c((MealPeriod) obj, (MealPeriod) obj2);
            }
        }).sortedCopy(u.b(this.mMealPeriodRepository.c(str, calendar), this.operatingMealsFilter));
    }

    private boolean isValidExperience(String str, MealPeriod mealPeriod) {
        if (mealPeriod.getExperience().contains(DINING_EVENT_EXPERIENCE)) {
            return str.contains("Dining-Event");
        }
        return true;
    }

    private boolean isValidMealPeriod(MealPeriod mealPeriod) {
        String mealType = mealPeriod.getMealType();
        mealType.getClass();
        switch (mealType) {
            case "Special":
            case "Lunch":
            case "Breakfast":
            case "Brunch":
            case "Dinner":
                return true;
            default:
                return false;
        }
    }

    @Override // com.disney.wdpro.dine.service.manager.DineFacilityManager
    public DineFacilityManager.FetchTimesForFacilityEvent fetchAllTimes(Calendar calendar) {
        DineFacilityManager.FetchTimesForFacilityEvent fetchTimesForFacilityEvent = new DineFacilityManager.FetchTimesForFacilityEvent();
        fetchTimesForFacilityEvent.setResult(getDineTimesFilteredBySelectedDay(calendar));
        return fetchTimesForFacilityEvent;
    }

    @Override // com.disney.wdpro.dine.service.manager.DineFacilityManager
    public DineFacilityManager.FetchTimesForFacilityEvent fetchTimesForFacilityByDate(String str, Calendar calendar) {
        DineFacilityManager.FetchTimesForFacilityEvent fetchTimesForFacilityEvent = new DineFacilityManager.FetchTimesForFacilityEvent();
        if (!y.b(str) && calendar != null) {
            List<MealPeriod> listC = this.mMealPeriodRepository.c(str, this.mTime.Q(calendar));
            if (com.disney.wdpro.commons.utils.d.a(listC)) {
                fetchTimesForFacilityEvent.setResult(getDineTimesFilteredBySelectedDay(calendar));
                return fetchTimesForFacilityEvent;
            }
            List<MealPeriodDineTime> listFilterAndTransformToMealPeriodDineTimes = filterAndTransformToMealPeriodDineTimes(str, listC);
            if (com.disney.wdpro.commons.utils.d.a(listFilterAndTransformToMealPeriodDineTimes)) {
                fetchTimesForFacilityEvent.setResult(getDineTimesFilteredBySelectedDay(calendar));
                return fetchTimesForFacilityEvent;
            }
            Collections.sort(listFilterAndTransformToMealPeriodDineTimes, this.dineTimeComparator);
            List<DineTime> listI = q1.i();
            ArrayList arrayListI = q1.i();
            boolean zB = this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForDineSearchByMealPeriod", String.class), false);
            for (MealPeriodDineTime mealPeriodDineTime : listFilterAndTransformToMealPeriodDineTimes) {
                if (!listI.contains(mealPeriodDineTime)) {
                    if (zB) {
                        listI.add(mealPeriodDineTime);
                    }
                    arrayListI.addAll(DiningTimesHelper.generateTimesFromMealPeriod(mealPeriodDineTime));
                }
            }
            listI.addAll(arrayListI);
            if (com.disney.wdpro.commons.utils.d.a(listI)) {
                fetchTimesForFacilityEvent.setResult(getDineTimesFilteredBySelectedDay(calendar));
                return fetchTimesForFacilityEvent;
            }
            fetchTimesForFacilityEvent.setResult(getDineTimesFilteredBySelectedDay(calendar, listI));
        }
        return fetchTimesForFacilityEvent;
    }

    @Override // com.disney.wdpro.dine.service.manager.DineFacilityManager
    public DineFacilityManager.MealPeriodRetrieveEvent retrieveMealPeriodForFacilityDateTimeMealPeriodIdSync(String str, final String str2, Calendar calendar) {
        DineFacilityManager.MealPeriodRetrieveEvent mealPeriodRetrieveEvent = new DineFacilityManager.MealPeriodRetrieveEvent();
        List listB = this.mMealPeriodRepository.b(str, calendar);
        if (!com.disney.wdpro.commons.utils.d.a(listB)) {
            com.google.common.base.p pVarP = g0.q(listB).p(new t() { // from class: com.disney.wdpro.dine.service.manager.l
                public final boolean apply(Object obj) {
                    return DineFacilityManagerImpl.b(str2, (MealPeriod) obj);
                }
            });
            if (pVarP.d()) {
                mealPeriodRetrieveEvent.setResult((MealPeriod) pVarP.c());
            }
        }
        return mealPeriodRetrieveEvent;
    }

    @Override // com.disney.wdpro.dine.service.manager.DineFacilityManager
    public DineFacilityManager.MealPeriodRetrieveEvent retrieveMealPeriodForFacilityDateTimeSync(String str, Calendar calendar) {
        DineFacilityManager.MealPeriodRetrieveEvent mealPeriodRetrieveEvent = new DineFacilityManager.MealPeriodRetrieveEvent();
        List listB = this.mMealPeriodRepository.b(str, calendar);
        if (com.disney.wdpro.commons.utils.d.a(listB)) {
            return mealPeriodRetrieveEvent;
        }
        mealPeriodRetrieveEvent.setResult((MealPeriod) listB.get(0));
        return mealPeriodRetrieveEvent;
    }

    @Override // com.disney.wdpro.dine.service.manager.DineFacilityManager
    public DineFacilityManager.ListMealPeriodRetrieveEvent retrieveMealPeriodsForDay(String str, Calendar calendar) {
        DineFacilityManager.ListMealPeriodRetrieveEvent listMealPeriodRetrieveEvent = new DineFacilityManager.ListMealPeriodRetrieveEvent();
        List<MealPeriod> mealPeriodsForFacility = getMealPeriodsForFacility(str, calendar);
        if (com.disney.wdpro.commons.utils.d.a(mealPeriodsForFacility)) {
            mealPeriodsForFacility = new ArrayList<>();
        }
        listMealPeriodRetrieveEvent.setResult(mealPeriodsForFacility);
        return listMealPeriodRetrieveEvent;
    }

    protected List<DineTime> getDineTimesFilteredBySelectedDay(Calendar calendar, List<DineTime> list) {
        Calendar calendarI = this.mTime.i();
        Calendar calendarI2 = this.mTime.i();
        calendarI2.set(1, calendar.get(1));
        calendarI2.set(2, calendar.get(2));
        calendarI2.set(5, calendar.get(5));
        if (calendarI2.getTime().after(calendarI.getTime())) {
            return list;
        }
        return DiningTimesHelper.filterDineTimesFromStartTime(this.mTime, list, calendarI.get(11), calendarI.get(12));
    }
}
