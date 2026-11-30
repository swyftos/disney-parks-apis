package com.disney.wdpro.support.calendar.configurations;

import com.disney.wdpro.support.calendar.CalendarCategoryAdapter;
import com.disney.wdpro.support.calendar.model.CalendarCategory;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface CalendarConfiguration {
    int getAccessibleDateFormatId();

    int getAccessibleMonthFormatId();

    CalendarCategoryAdapter getAdapter();

    List<CalendarCategory> getCalendarCategoryList();

    int getDateFormatId();

    int getDayHeaderStyle();

    int getDayModeDateHeaderFormatId();

    CalendarCategory getDefaultCalendarCategory();

    Calendar getEndDate();

    int getEndOfCalendarDescription();

    int getEndOfCalendarTitle();

    int getFirstDayOfWeek();

    String getLegendNote();

    int getLegendStyle();

    Locale getLocale();

    String getMainHeaderLabel();

    int getMainHeaderStyle();

    int getMonthHeaderFormatId();

    int getMonthHeaderStyle();

    int getMonthModeDateHeaderFormatId();

    boolean getShowLegend();

    Calendar getStartDate();

    TimeZone getTimeZone();

    int getYearHeaderFormatId();

    int getYearHeaderStyle();

    boolean hasMainHeader();

    boolean hasMonthHeader();

    boolean isDayModeOn();

    boolean isEndOfCalendarOn();

    boolean isToggleModeOn();
}
