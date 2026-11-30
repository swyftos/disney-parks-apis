package com.disney.wdpro.dine.service.manager;

import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.service.ResponseEvent;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface DineFacilityManager {

    public static class FetchTimesForFacilityEvent extends ResponseEvent<List<DineTime>> {
    }

    public static class ListMealPeriodRetrieveEvent extends ResponseEvent<List<MealPeriod>> {
    }

    public static class MealPeriodRetrieveEvent extends ResponseEvent<MealPeriod> {
    }

    @UIEvent
    FetchTimesForFacilityEvent fetchAllTimes(Calendar calendar);

    @UIEvent
    FetchTimesForFacilityEvent fetchTimesForFacilityByDate(String str, Calendar calendar);

    MealPeriodRetrieveEvent retrieveMealPeriodForFacilityDateTimeMealPeriodIdSync(String str, String str2, Calendar calendar);

    MealPeriodRetrieveEvent retrieveMealPeriodForFacilityDateTimeSync(String str, Calendar calendar);

    @UIEvent
    ListMealPeriodRetrieveEvent retrieveMealPeriodsForDay(String str, Calendar calendar);
}
