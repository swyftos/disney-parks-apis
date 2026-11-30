package com.disney.wdpro.support.calendar.internal;

import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.DisneyCalendarUtils;
import com.disney.wdpro.support.calendar.model.DateRange;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
class MonthCellStyleFactory {
    private final HashMap<MonthCellViewStyle, List<DateRange>> categoryStyles;
    private final DateRange dateRange;
    private final MonthCellViewStyle dayHeaderStyle;
    private final MonthCellViewStyle defaultDateStyle;
    private final MonthCellViewStyle disabledDateStyle;
    private final Locale locale;
    private final MonthCellViewStyle notVisibleDateStyle;
    private final MonthCellViewStyle todayDateStyle;

    public static class Builder {
        private DateRange dateRange;
        private Locale locale;
        MonthCellViewStyle todayDateStyle;
        final HashMap<MonthCellViewStyle, List<DateRange>> categoryStyles = new HashMap<>();
        MonthCellViewStyle defaultDateStyle = new MonthCellViewStyle.Builder().fontStyle(R.style.CalendarDisabledDate).enabled(false).selectable(false).focusable(false).build();
        MonthCellViewStyle dayHeaderStyle = new MonthCellViewStyle.Builder().fontStyle(R.style.CalendarDayHeader).enabled(false).selectable(false).focusable(false).header(true).build();
        MonthCellViewStyle notVisibleDateStyle = new MonthCellViewStyle.Builder().fontStyle(R.style.CalendarDisabledDate).visible(false).enabled(false).selectable(false).focusable(false).build();
        MonthCellViewStyle disabledDateStyle = new MonthCellViewStyle.Builder().fontStyle(R.style.CalendarDisabledDate).selectable(false).focusable(false).build();

        public MonthCellStyleFactory build() {
            return new MonthCellStyleFactory(this);
        }

        public Builder categoryStyle(List<DateRange> list, MonthCellViewStyle monthCellViewStyle) {
            this.categoryStyles.put(monthCellViewStyle, list);
            return this;
        }

        public Builder dateRange(DateRange dateRange) {
            this.dateRange = dateRange;
            return this;
        }

        public Builder dayHeaderStyle(MonthCellViewStyle monthCellViewStyle) {
            this.dayHeaderStyle = monthCellViewStyle;
            return this;
        }

        public Builder defaultDateStyle(MonthCellViewStyle monthCellViewStyle) {
            this.defaultDateStyle = monthCellViewStyle;
            return this;
        }

        public Builder disabledDateStyle(MonthCellViewStyle monthCellViewStyle) {
            this.disabledDateStyle = monthCellViewStyle;
            return this;
        }

        public Builder locale(Locale locale) {
            this.locale = locale;
            return this;
        }

        public Builder notVisibleDateStyle(MonthCellViewStyle monthCellViewStyle) {
            this.notVisibleDateStyle = monthCellViewStyle;
            return this;
        }

        public Builder todayDateStyle(MonthCellViewStyle monthCellViewStyle) {
            this.todayDateStyle = monthCellViewStyle;
            return this;
        }
    }

    private MonthCellStyleFactory(Builder builder) {
        this.defaultDateStyle = builder.defaultDateStyle;
        this.dayHeaderStyle = builder.dayHeaderStyle;
        this.notVisibleDateStyle = builder.notVisibleDateStyle;
        this.disabledDateStyle = builder.disabledDateStyle;
        this.todayDateStyle = builder.todayDateStyle;
        this.categoryStyles = builder.categoryStyles;
        this.locale = builder.locale;
        this.dateRange = builder.dateRange;
    }

    public MonthCellViewStyle getDayHeaderStyle() {
        return this.dayHeaderStyle;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public MonthCellViewStyle getStyleType(MonthModel monthModel, Calendar calendar) {
        MonthCellViewStyle monthCellViewStyle;
        if (monthModel.isDateFromPreviousMonth(calendar) || monthModel.isDateFromNextMonth(calendar)) {
            return this.notVisibleDateStyle;
        }
        if (monthModel.isDateBeforeToday(calendar) || !DisneyCalendarUtils.isDateInRange(this.dateRange, calendar)) {
            return this.disabledDateStyle;
        }
        if (monthModel.isDateToday(calendar) && (monthCellViewStyle = this.todayDateStyle) != null) {
            return monthCellViewStyle;
        }
        for (MonthCellViewStyle monthCellViewStyle2 : this.categoryStyles.keySet()) {
            Iterator<DateRange> it = this.categoryStyles.get(monthCellViewStyle2).iterator();
            while (it.hasNext()) {
                if (DisneyCalendarUtils.isDateInRange(it.next(), calendar)) {
                    return monthCellViewStyle2;
                }
            }
        }
        return this.defaultDateStyle;
    }

    public MonthCellViewStyle getStyleType(Calendar calendar) {
        return getStyleType(new MonthModel(calendar), calendar);
    }

    public void updateDate(MonthCellViewStyle monthCellViewStyle, List<DateRange> list) {
        this.categoryStyles.put(monthCellViewStyle, list);
    }
}
