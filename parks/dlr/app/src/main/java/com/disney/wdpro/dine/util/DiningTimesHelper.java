package com.disney.wdpro.dine.util;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.model.DineTimeComparator;
import com.disney.wdpro.dine.model.MealPeriodDineTime;
import com.disney.wdpro.dine.model.TimeIntervalDineTime;
import com.disney.wdpro.dine.service.manager.DineFacilityManagerImpl;
import com.disney.wdpro.dine.ui.R;
import com.google.common.base.t;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
public class DiningTimesHelper {
    private static final String BREAKFAST_SERVER_ID = "80000712";
    private static final String BRUNCH_SERVER_ID = "80000713";
    public static final String DINNER_SERVER_ID = "80000714";
    public static final int FIRST_DAY = 1;
    private static final String HAPPY_HOUR_SERVER_ID = "80000715";
    private static final String LATE_NIGHT_DINING_SERVER_ID = "80000716";
    private static final String LOUNGE_SERVER_ID = "51572";
    private static final String LUNCH_SERVER_ID = "80000717";
    private static final String NIGHTCLUB_SERVER_ID = "51581";
    private static final String POOL_BAR_SERVER_ID = "51582";
    private static final String SNACK_SERVER_ID = "80000718";
    private static final String SPECIAL_DINING_SERVER_ID = "347692";
    private static final String SPECIAL_HOLIDAY_SERVER_ID = "281817";
    public static final int YEAR_0 = 1970;
    private static Map<String, String> mealPeriodNameIdMap;
    private List<DineTime> dineTimeList;

    static {
        HashMap map = new HashMap();
        mealPeriodNameIdMap = map;
        map.put(DineFacilityManagerImpl.MEAL_TYPE_BREAKFAST, BREAKFAST_SERVER_ID);
        mealPeriodNameIdMap.put(DineFacilityManagerImpl.MEAL_TYPE_BRUNCH, BRUNCH_SERVER_ID);
        mealPeriodNameIdMap.put(DineFacilityManagerImpl.MEAL_TYPE_LUNCH, LUNCH_SERVER_ID);
        mealPeriodNameIdMap.put(DineFacilityManagerImpl.MEAL_TYPE_DINNER, DINNER_SERVER_ID);
        mealPeriodNameIdMap.put("Lounge", LOUNGE_SERVER_ID);
        mealPeriodNameIdMap.put("Nightclub", NIGHTCLUB_SERVER_ID);
        mealPeriodNameIdMap.put("Pool Bar", POOL_BAR_SERVER_ID);
        mealPeriodNameIdMap.put("Special Holiday", SPECIAL_HOLIDAY_SERVER_ID);
        mealPeriodNameIdMap.put(DineFacilityManagerImpl.MEAL_TYPE_SPECIAL, SPECIAL_DINING_SERVER_ID);
        mealPeriodNameIdMap.put("Happy Hour/Receptions", HAPPY_HOUR_SERVER_ID);
        mealPeriodNameIdMap.put("Late Night Dining", LATE_NIGHT_DINING_SERVER_ID);
        mealPeriodNameIdMap.put("Snack", SNACK_SERVER_ID);
    }

    @Inject
    public DiningTimesHelper(x xVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        MealPeriodDineTime mealPeriodDineTime = new MealPeriodDineTime(xVar, R.string.meal_period_breakfast, BREAKFAST_SERVER_ID, 6, 30, 11, 29);
        MealPeriodDineTime mealPeriodDineTime2 = new MealPeriodDineTime(xVar, R.string.meal_period_brunch, BRUNCH_SERVER_ID, 7, 0, 15, 0);
        MealPeriodDineTime mealPeriodDineTime3 = new MealPeriodDineTime(xVar, R.string.meal_period_lunch, LUNCH_SERVER_ID, 11, 30, 16, 29);
        MealPeriodDineTime mealPeriodDineTime4 = new MealPeriodDineTime(xVar, R.string.meal_period_dinner, DINNER_SERVER_ID, 16, 30, 23, 59);
        this.dineTimeList = new ArrayList();
        if (aVar.b((String) remoteConfiguration.getAsType("minAppVersionForDineSearchByMealPeriod", String.class), false)) {
            this.dineTimeList.add(mealPeriodDineTime);
            this.dineTimeList.add(mealPeriodDineTime2);
            this.dineTimeList.add(mealPeriodDineTime3);
            this.dineTimeList.add(mealPeriodDineTime4);
        }
        this.dineTimeList.addAll(generateTimesFromMealPeriod(mealPeriodDineTime));
        this.dineTimeList.addAll(generateTimesFromMealPeriod(mealPeriodDineTime3));
        this.dineTimeList.addAll(generateTimesFromMealPeriod(mealPeriodDineTime4));
        Collections.sort(this.dineTimeList, new DineTimeComparator());
    }

    public static /* synthetic */ boolean a(Calendar calendar, DineTime dineTime) {
        if (dineTime == null) {
            return false;
        }
        return dineTime.isValidAtTime(calendar);
    }

    public static List<DineTime> filterDineTimesFromStartTime(x xVar, List<DineTime> list, int i, int i2) {
        final Calendar calendarI = xVar.i();
        calendarI.set(YEAR_0, 0, 1, i, i2);
        return e0.p(list).k(new t() { // from class: com.disney.wdpro.dine.util.c
            public final boolean apply(Object obj) {
                return DiningTimesHelper.a(calendarI, (DineTime) obj);
            }
        }).t();
    }

    public static List<TimeIntervalDineTime> generateTimesFromMealPeriod(MealPeriodDineTime mealPeriodDineTime) {
        if (mealPeriodDineTime == null || mealPeriodDineTime.getStartTime() == null || mealPeriodDineTime.getEndTime() == null || mealPeriodDineTime.getStartTime().after(mealPeriodDineTime.getEndTime())) {
            return n1.i();
        }
        ArrayList arrayListI = n1.i();
        Calendar calendar = (Calendar) mealPeriodDineTime.getStartTime().clone();
        do {
            arrayListI.add(new TimeIntervalDineTime(calendar));
            calendar.add(12, 30);
        } while (!calendar.after(mealPeriodDineTime.getEndTime()));
        return arrayListI;
    }

    public static String getAssociatedMealPeriodId(String str) {
        return mealPeriodNameIdMap.get(str);
    }

    public static boolean isCalendarHourAfterReference(Calendar calendar, Calendar calendar2) {
        return (calendar == null || calendar2 == null || calendar.get(11) <= calendar2.get(11)) ? false : true;
    }

    public static boolean isCalendarMinuteAfterReference(Calendar calendar, Calendar calendar2) {
        return calendar != null && calendar2 != null && calendar.get(11) == calendar2.get(11) && calendar.get(12) > calendar2.get(12);
    }

    public static void toHourMinuteCalendar(Calendar calendar) {
        calendar.set(YEAR_0, 0, 1);
    }

    public List<DineTime> getAllDineTimes() {
        return this.dineTimeList;
    }
}
