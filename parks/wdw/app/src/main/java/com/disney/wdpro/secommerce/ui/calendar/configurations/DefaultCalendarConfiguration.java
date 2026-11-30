package com.disney.wdpro.secommerce.ui.calendar.configurations;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.calendar.b;
import com.disney.wdpro.support.calendar.configurations.e;
import com.disney.wdpro.support.calendar.configurations.f;
import com.disney.wdpro.support.calendar.configurations.h;
import com.disney.wdpro.support.calendar.internal.k;
import com.google.common.base.y;
import com.google.common.collect.q1;
import h80.l;
import h80.m;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes27.dex */
public class DefaultCalendarConfiguration implements e {
    protected boolean accessibilityCategoryNameEnabled;
    protected int accessibleDateFormatId;
    protected int accessibleMonthFormatId;
    protected com.disney.wdpro.support.calendar.a adapter;
    protected List<n80.a> calendarCategoryList;
    protected b calendarMonthCellViewAdapter;
    protected boolean clearCalendarSelectionEnabled;
    protected f dateAccessibilitySuffixProvider;
    protected int dateFormatId;
    protected int dayHeaderStyle;
    protected int dayModeDateHeaderFormatId;
    protected boolean dayModeOn;
    protected n80.a defaultCalendarCategory;
    protected k disabledDateStyle;
    protected Calendar endDate;
    protected String endOfCalendarDescription;
    protected String endOfCalendarTitle;
    protected int firstDayOfWeek;
    protected boolean hasMainHeader;
    protected boolean hasMonthHeader;
    protected boolean hasPreviousForwardButton;
    protected List<RecyclerView.p> itemDecorations;
    protected String legendNote;
    protected int legendStyle;
    protected Locale locale;
    protected String mainHeaderLabel;
    protected int mainHeaderStyle;
    protected h monthCellRecyclerItemAnimatorProvider;
    protected String monthHeader;
    protected int monthHeaderFormatId;
    protected int monthHeaderStyle;
    protected int monthModeDateHeaderFormatId;
    protected boolean showLegend;
    protected Calendar startDate;
    protected TimeZone timeZone;
    protected boolean toggleModeOn;
    protected int yearHeaderFormatId;
    protected int yearHeaderStyle;

    public static abstract class BaseBuilder<T extends BaseBuilder> {
        protected com.disney.wdpro.support.calendar.a adapter;
        protected b calendarMonthCellViewAdapter;
        protected f dateAccessibilitySuffixProvider;
        protected k disabledDateStyle;
        protected Calendar endDate;
        protected String endOfCalendarDescription;
        protected String endOfCalendarTitle;
        protected List<RecyclerView.p> itemDecorations;
        protected h monthCellRecyclerItemAnimatorProvider;
        protected List<n80.a> calendarCategoryList = q1.i();
        protected Locale locale = Locale.getDefault();
        protected TimeZone timeZone = TimeZone.getDefault();
        protected boolean hasMonthHeader = true;
        protected int monthHeaderStyle = m.CalendarMonthHeader;
        protected int dateFormatId = l.calendar_date_format;
        protected int monthHeaderFormatId = l.calendar_month_header_format;
        protected int yearHeaderFormatId = l.calendar_year_header_format;
        protected int accessibleMonthFormatId = l.calendar_accessible_month_format;
        protected int accessibleDateFormatId = l.calendar_accessible_date_format;
        protected int monthModeDateHeaderFormatId = l.calendar_month_mode_date_header_format;
        protected int dayModeDateHeaderFormatId = l.calendar_day_mode_date_header_format;
        protected int yearHeaderStyle = m.CalendarYearHeader;
        protected boolean hasMainHeader = false;
        protected int mainHeaderStyle = m.CalendarMainHeader;
        protected String mainHeaderLabel = null;
        protected int dayHeaderStyle = m.CalendarDayHeader;
        protected int legendStyleId = 1;
        protected int firstDayOfWeek = 1;
        protected boolean showLegend = false;
        protected String legendNote = null;
        protected boolean dayModeOn = false;
        protected boolean toggleModeOn = false;
        protected n80.a defaultCalendarCategory = null;
        protected boolean accessibilityCategoryNameEnabled = true;
        protected boolean clearCalendarSelectionEnabled = true;
        protected boolean nonSelectableAccessible = false;
        protected boolean hasPreviousForwardButton = false;
        protected Calendar startDate = new GregorianCalendar(this.timeZone);

        public T adapter(com.disney.wdpro.support.calendar.a aVar) {
            this.adapter = aVar;
            return this;
        }

        public abstract DefaultCalendarConfiguration build();

        public T endDate(Calendar calendar) {
            this.endDate = calendar;
            return this;
        }

        public T locale(Locale locale) {
            this.locale = locale;
            return this;
        }

        public T previousForwardButtonOn() {
            this.hasPreviousForwardButton = true;
            return this;
        }

        public T showLegend(boolean z) {
            this.showLegend = z;
            return this;
        }

        public T startDate(Calendar calendar) {
            this.startDate = calendar;
            return this;
        }

        public T timeZone(TimeZone timeZone) {
            this.timeZone = timeZone;
            this.startDate = new GregorianCalendar(timeZone);
            return this;
        }

        public T withNonSelectableAccessible() {
            this.nonSelectableAccessible = true;
            return this;
        }
    }

    private DefaultCalendarConfiguration() {
        this.hasPreviousForwardButton = false;
    }

    public int geMaxLegendsPerLine() {
        return 0;
    }

    public int getAccessibleDateFormatId() {
        return this.accessibleDateFormatId;
    }

    public int getAccessibleMonthFormatId() {
        return this.accessibleMonthFormatId;
    }

    public com.disney.wdpro.support.calendar.a getAdapter() {
        return this.adapter;
    }

    public List<n80.a> getCalendarCategoryList() {
        return this.calendarCategoryList;
    }

    public f getDateAccessibilitySuffixProvider() {
        return this.dateAccessibilitySuffixProvider;
    }

    public int getDateFormatId() {
        return this.dateFormatId;
    }

    public int getDayHeaderStyle() {
        return this.dayHeaderStyle;
    }

    public int getDayModeDateHeaderFormatId() {
        return this.dayModeDateHeaderFormatId;
    }

    public n80.a getDefaultCalendarCategory() {
        return this.defaultCalendarCategory;
    }

    public k getDisabledDateStyle() {
        return this.disabledDateStyle;
    }

    public Calendar getEndDate() {
        return this.endDate;
    }

    public String getEndOfCalendarDescription() {
        return this.endOfCalendarDescription;
    }

    public String getEndOfCalendarTitle() {
        return this.endOfCalendarTitle;
    }

    public int getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    public List<RecyclerView.p> getItemDecorations() {
        return this.itemDecorations;
    }

    public String getLegendNote() {
        return this.legendNote;
    }

    public int getLegendStyle() {
        return this.legendStyle;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public String getMainHeaderLabel() {
        return this.mainHeaderLabel;
    }

    public int getMainHeaderStyle() {
        return this.mainHeaderStyle;
    }

    public h getMonthCellRecyclerItemAnimatorProvider() {
        return this.monthCellRecyclerItemAnimatorProvider;
    }

    public b getMonthCellViewAdapter() {
        return this.calendarMonthCellViewAdapter;
    }

    public int getMonthHeaderFormatId() {
        return this.monthHeaderFormatId;
    }

    public int getMonthHeaderStyle() {
        return this.monthHeaderStyle;
    }

    public int getMonthModeDateHeaderFormatId() {
        return this.monthModeDateHeaderFormatId;
    }

    public boolean getShowLegend() {
        return this.showLegend;
    }

    public Calendar getStartDate() {
        return this.startDate;
    }

    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    public int getYearHeaderFormatId() {
        return this.yearHeaderFormatId;
    }

    public int getYearHeaderStyle() {
        return this.yearHeaderStyle;
    }

    public boolean hasMainHeader() {
        return this.hasMainHeader;
    }

    public boolean hasMonthHeader() {
        return this.hasMonthHeader;
    }

    public boolean isAccessibilityCategoryNameEnabled() {
        return this.accessibilityCategoryNameEnabled;
    }

    public boolean isClearCalendarSelectionEnabled() {
        return this.clearCalendarSelectionEnabled;
    }

    public boolean isDayModeOn() {
        return this.dayModeOn;
    }

    public boolean isEndOfCalendarOn() {
        return (y.b(this.endOfCalendarTitle) || y.b(this.endOfCalendarDescription)) ? false : true;
    }

    public boolean isPreviousForwardButtonOn() {
        return this.hasPreviousForwardButton;
    }

    public boolean isToggleModeOn() {
        return this.toggleModeOn;
    }

    public void setEndDate(Calendar calendar) {
        if (this.dayModeOn || this.toggleModeOn) {
            throw new UnsupportedOperationException("Dynamic end date changes are not supported for Day Mode.");
        }
        if (calendar == null || !calendar.after(this.startDate)) {
            throw new UnsupportedOperationException("Invalid end date.");
        }
        this.endDate = calendar;
    }

    DefaultCalendarConfiguration(BaseBuilder baseBuilder) {
        this.hasPreviousForwardButton = false;
        this.startDate = baseBuilder.startDate;
        this.endDate = baseBuilder.endDate;
        this.calendarCategoryList = baseBuilder.calendarCategoryList;
        this.locale = baseBuilder.locale;
        this.timeZone = baseBuilder.timeZone;
        this.hasMonthHeader = baseBuilder.hasMonthHeader;
        this.monthHeaderStyle = baseBuilder.monthHeaderStyle;
        this.dateFormatId = baseBuilder.dateFormatId;
        this.monthHeaderFormatId = baseBuilder.monthHeaderFormatId;
        this.yearHeaderFormatId = baseBuilder.yearHeaderFormatId;
        this.accessibleMonthFormatId = baseBuilder.accessibleMonthFormatId;
        this.accessibleDateFormatId = baseBuilder.accessibleDateFormatId;
        this.yearHeaderStyle = baseBuilder.yearHeaderStyle;
        this.hasMainHeader = baseBuilder.hasMainHeader;
        this.mainHeaderStyle = baseBuilder.mainHeaderStyle;
        this.mainHeaderLabel = baseBuilder.mainHeaderLabel;
        this.monthModeDateHeaderFormatId = baseBuilder.monthModeDateHeaderFormatId;
        this.dayModeDateHeaderFormatId = baseBuilder.dayModeDateHeaderFormatId;
        this.dayHeaderStyle = baseBuilder.dayHeaderStyle;
        this.legendStyle = baseBuilder.legendStyleId;
        this.firstDayOfWeek = baseBuilder.firstDayOfWeek;
        this.showLegend = baseBuilder.showLegend;
        this.legendNote = baseBuilder.legendNote;
        this.dayModeOn = baseBuilder.dayModeOn;
        this.toggleModeOn = baseBuilder.toggleModeOn;
        this.endOfCalendarTitle = baseBuilder.endOfCalendarTitle;
        this.endOfCalendarDescription = baseBuilder.endOfCalendarDescription;
        this.defaultCalendarCategory = baseBuilder.defaultCalendarCategory;
        this.adapter = baseBuilder.adapter;
        this.calendarMonthCellViewAdapter = baseBuilder.calendarMonthCellViewAdapter;
        this.itemDecorations = baseBuilder.itemDecorations;
        this.monthCellRecyclerItemAnimatorProvider = baseBuilder.monthCellRecyclerItemAnimatorProvider;
        this.dateAccessibilitySuffixProvider = baseBuilder.dateAccessibilitySuffixProvider;
        this.accessibilityCategoryNameEnabled = baseBuilder.accessibilityCategoryNameEnabled;
        this.clearCalendarSelectionEnabled = baseBuilder.clearCalendarSelectionEnabled;
        this.disabledDateStyle = baseBuilder.disabledDateStyle;
        this.hasPreviousForwardButton = baseBuilder.hasPreviousForwardButton;
    }
}
