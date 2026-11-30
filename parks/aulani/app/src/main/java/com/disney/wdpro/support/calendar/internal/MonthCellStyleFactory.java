package com.disney.wdpro.support.calendar.internal;

import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.DisneyCalendarUtils;
import com.disney.wdpro.support.calendar.model.DateRange;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class MonthCellStyleFactory {
    private final HashMap<MonthCellViewStyle, List<DateRange>> categoryStyles;
    private final DateRange dateRange;
    private final MonthCellViewStyle dayHeaderStyle;
    private final MonthCellViewStyle defaultDateStyle;
    private final MonthCellViewStyle disabledDateStyle;
    private final Locale locale;
    private final MonthCellViewStyle notVisibleDateStyle;
    private final MonthCellViewStyle todayDateStyle;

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

    public MonthCellViewStyle getStyleType(Calendar date) {
        return getStyleType(new MonthModel(date), date);
    }

    public MonthCellViewStyle getStyleType(MonthModel monthModel, Calendar date) {
        MonthCellViewStyle monthCellViewStyle;
        if (monthModel.isDateFromPreviousMonth(date) || monthModel.isDateFromNextMonth(date)) {
            return this.notVisibleDateStyle;
        }
        if (monthModel.isDateBeforeToday(date) || !DisneyCalendarUtils.isDateInRange(this.dateRange, date)) {
            return this.disabledDateStyle;
        }
        if (monthModel.isDateToday(date) && (monthCellViewStyle = this.todayDateStyle) != null) {
            return monthCellViewStyle;
        }
        for (MonthCellViewStyle monthCellViewStyle2 : this.categoryStyles.keySet()) {
            Iterator<DateRange> it = this.categoryStyles.get(monthCellViewStyle2).iterator();
            while (it.hasNext()) {
                if (DisneyCalendarUtils.isDateInRange(it.next(), date)) {
                    return monthCellViewStyle2;
                }
            }
        }
        return this.defaultDateStyle;
    }

    public MonthCellViewStyle getDayHeaderStyle() {
        return this.dayHeaderStyle;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public void updateDate(MonthCellViewStyle monthCellViewStyle, List<DateRange> dates) {
        this.categoryStyles.put(monthCellViewStyle, dates);
    }

    public static class Builder {
        private DateRange dateRange;
        private Locale locale;
        MonthCellViewStyle todayDateStyle;
        final HashMap<MonthCellViewStyle, List<DateRange>> categoryStyles = new HashMap<>();
        MonthCellViewStyle defaultDateStyle = new MonthCellViewStyle.Builder().fontStyle(R.style.CalendarDisabledDate).enabled(false).selectable(false).focusable(false).build();
        MonthCellViewStyle dayHeaderStyle = new MonthCellViewStyle.Builder().fontStyle(R.style.CalendarDayHeader).enabled(false).selectable(false).focusable(false).header(true).build();
        MonthCellViewStyle notVisibleDateStyle = new MonthCellViewStyle.Builder().fontStyle(R.style.CalendarDisabledDate).visible(false).enabled(false).selectable(false).focusable(false).build();
        MonthCellViewStyle disabledDateStyle = new MonthCellViewStyle.Builder().fontStyle(R.style.CalendarDisabledDate).selectable(false).focusable(false).build();

        public Builder categoryStyle(List<DateRange> dates, MonthCellViewStyle categoryStyle) {
            this.categoryStyles.put(categoryStyle, dates);
            return this;
        }

        public Builder defaultDateStyle(MonthCellViewStyle defaultDateStyle) {
            this.defaultDateStyle = defaultDateStyle;
            return this;
        }

        public Builder dayHeaderStyle(MonthCellViewStyle dayHeaderStyle) {
            this.dayHeaderStyle = dayHeaderStyle;
            return this;
        }

        public Builder notVisibleDateStyle(MonthCellViewStyle notVisibleDateStyle) {
            this.notVisibleDateStyle = notVisibleDateStyle;
            return this;
        }

        public Builder disabledDateStyle(MonthCellViewStyle disabledDateStyle) {
            this.disabledDateStyle = disabledDateStyle;
            return this;
        }

        public Builder todayDateStyle(MonthCellViewStyle todayDateStyle) {
            this.todayDateStyle = todayDateStyle;
            return this;
        }

        public Builder locale(Locale locale) {
            this.locale = locale;
            return this;
        }

        public Builder dateRange(DateRange dateRange) {
            this.dateRange = dateRange;
            return this;
        }

        public MonthCellStyleFactory build() {
            return new MonthCellStyleFactory(this);
        }
    }
}
