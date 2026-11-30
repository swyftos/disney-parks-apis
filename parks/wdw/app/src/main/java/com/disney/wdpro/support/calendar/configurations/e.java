package com.disney.wdpro.support.calendar.configurations;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes12.dex */
public interface e {
    int geMaxLegendsPerLine();

    int getAccessibleDateFormatId();

    int getAccessibleMonthFormatId();

    com.disney.wdpro.support.calendar.a getAdapter();

    List<n80.a> getCalendarCategoryList();

    f getDateAccessibilitySuffixProvider();

    int getDateFormatId();

    int getDayModeDateHeaderFormatId();

    n80.a getDefaultCalendarCategory();

    com.disney.wdpro.support.calendar.internal.k getDisabledDateStyle();

    Calendar getEndDate();

    String getEndOfCalendarDescription();

    String getEndOfCalendarTitle();

    int getFirstDayOfWeek();

    List<RecyclerView.p> getItemDecorations();

    String getLegendNote();

    int getLegendStyle();

    Locale getLocale();

    String getMainHeaderLabel();

    int getMainHeaderStyle();

    h getMonthCellRecyclerItemAnimatorProvider();

    com.disney.wdpro.support.calendar.b<com.disney.wdpro.support.calendar.internal.e> getMonthCellViewAdapter();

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

    boolean isAccessibilityCategoryNameEnabled();

    boolean isClearCalendarSelectionEnabled();

    boolean isDayModeOn();

    boolean isEndOfCalendarOn();

    default boolean isPreviousForwardButtonOn() {
        return false;
    }

    boolean isToggleModeOn();

    void setEndDate(Calendar calendar);
}
