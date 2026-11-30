package com.disney.wdpro.support.calendar.configurations;

import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes12.dex */
class g implements e {
    protected boolean accessibilityCategoryNameEnabled;
    protected int accessibleDateFormatId;
    protected int accessibleMonthFormatId;
    protected com.disney.wdpro.support.calendar.a adapter;
    protected List<n80.a> calendarCategoryList;
    protected com.disney.wdpro.support.calendar.b calendarMonthCellViewAdapter;
    protected boolean clearCalendarSelectionEnabled;
    protected f dateAccessibilitySuffixProvider;
    protected int dateFormatId;
    protected int dayHeaderStyle;
    protected int dayModeDateHeaderFormatId;
    protected boolean dayModeOn;
    protected n80.a defaultCalendarCategory;
    protected com.disney.wdpro.support.calendar.internal.k disabledDateStyle;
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
    protected int maxLegendsPerLine;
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

    public static abstract class a<T extends a> {
        protected com.disney.wdpro.support.calendar.a adapter;
        protected com.disney.wdpro.support.calendar.b calendarMonthCellViewAdapter;
        protected f dateAccessibilitySuffixProvider;
        protected com.disney.wdpro.support.calendar.internal.k disabledDateStyle;
        protected Calendar endDate;
        protected String endOfCalendarDescription;
        protected String endOfCalendarTitle;
        protected List<RecyclerView.p> itemDecorations;
        protected h monthCellRecyclerItemAnimatorProvider;
        protected List<n80.a> calendarCategoryList = q1.i();
        protected Locale locale = Locale.getDefault();
        protected TimeZone timeZone = TimeZone.getDefault();
        protected boolean hasMonthHeader = true;
        protected int monthHeaderStyle = h80.m.CalendarMonthHeader;
        protected int dateFormatId = h80.l.calendar_date_format;
        protected int monthHeaderFormatId = h80.l.calendar_month_header_format;
        protected int yearHeaderFormatId = h80.l.calendar_year_header_format;
        protected int accessibleMonthFormatId = h80.l.calendar_accessible_month_format;
        protected int accessibleDateFormatId = h80.l.calendar_accessible_date_format;
        protected int monthModeDateHeaderFormatId = h80.l.calendar_month_mode_date_header_format;
        protected int dayModeDateHeaderFormatId = h80.l.calendar_day_mode_date_header_format;
        protected int yearHeaderStyle = h80.m.CalendarYearHeader;
        protected boolean hasMainHeader = false;
        protected int mainHeaderStyle = h80.m.CalendarMainHeader;
        protected String mainHeaderLabel = null;
        protected int dayHeaderStyle = h80.m.CalendarDayHeader;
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
        protected int maxLegendsPerLine = 2;
        protected boolean hasPreviousForwardButton = false;
        protected Calendar startDate = new GregorianCalendar(this.timeZone);

        protected a() {
        }

        public T a(com.disney.wdpro.support.calendar.a aVar) {
            this.adapter = aVar;
            return this;
        }

        public T b(Calendar calendar) {
            this.endDate = calendar;
            return this;
        }

        public T c() {
            this.hasPreviousForwardButton = true;
            return this;
        }

        public T d(Calendar calendar) {
            this.startDate = calendar;
            return this;
        }

        public T e(TimeZone timeZone) {
            this.timeZone = timeZone;
            this.startDate = new GregorianCalendar(timeZone);
            return this;
        }
    }

    g(a aVar) {
        this.startDate = aVar.startDate;
        this.endDate = aVar.endDate;
        this.calendarCategoryList = aVar.calendarCategoryList;
        this.locale = aVar.locale;
        this.timeZone = aVar.timeZone;
        this.hasMonthHeader = aVar.hasMonthHeader;
        this.monthHeaderStyle = aVar.monthHeaderStyle;
        this.dateFormatId = aVar.dateFormatId;
        this.monthHeaderFormatId = aVar.monthHeaderFormatId;
        this.yearHeaderFormatId = aVar.yearHeaderFormatId;
        this.accessibleMonthFormatId = aVar.accessibleMonthFormatId;
        this.accessibleDateFormatId = aVar.accessibleDateFormatId;
        this.yearHeaderStyle = aVar.yearHeaderStyle;
        this.hasMainHeader = aVar.hasMainHeader;
        this.mainHeaderStyle = aVar.mainHeaderStyle;
        this.mainHeaderLabel = aVar.mainHeaderLabel;
        this.monthModeDateHeaderFormatId = aVar.monthModeDateHeaderFormatId;
        this.dayModeDateHeaderFormatId = aVar.dayModeDateHeaderFormatId;
        this.dayHeaderStyle = aVar.dayHeaderStyle;
        this.legendStyle = aVar.legendStyleId;
        this.firstDayOfWeek = aVar.firstDayOfWeek;
        this.showLegend = aVar.showLegend;
        this.legendNote = aVar.legendNote;
        this.dayModeOn = aVar.dayModeOn;
        this.toggleModeOn = aVar.toggleModeOn;
        this.endOfCalendarTitle = aVar.endOfCalendarTitle;
        this.endOfCalendarDescription = aVar.endOfCalendarDescription;
        this.defaultCalendarCategory = aVar.defaultCalendarCategory;
        this.adapter = aVar.adapter;
        this.calendarMonthCellViewAdapter = aVar.calendarMonthCellViewAdapter;
        this.itemDecorations = aVar.itemDecorations;
        this.monthCellRecyclerItemAnimatorProvider = aVar.monthCellRecyclerItemAnimatorProvider;
        this.dateAccessibilitySuffixProvider = aVar.dateAccessibilitySuffixProvider;
        this.accessibilityCategoryNameEnabled = aVar.accessibilityCategoryNameEnabled;
        this.clearCalendarSelectionEnabled = aVar.clearCalendarSelectionEnabled;
        this.disabledDateStyle = aVar.disabledDateStyle;
        this.maxLegendsPerLine = aVar.maxLegendsPerLine;
        this.hasPreviousForwardButton = aVar.hasPreviousForwardButton;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int geMaxLegendsPerLine() {
        return this.maxLegendsPerLine;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int getAccessibleDateFormatId() {
        return this.accessibleDateFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int getAccessibleMonthFormatId() {
        return this.accessibleMonthFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public com.disney.wdpro.support.calendar.a getAdapter() {
        return this.adapter;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public List<n80.a> getCalendarCategoryList() {
        return this.calendarCategoryList;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public f getDateAccessibilitySuffixProvider() {
        return this.dateAccessibilitySuffixProvider;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int getDateFormatId() {
        return this.dateFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int getDayModeDateHeaderFormatId() {
        return this.dayModeDateHeaderFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public n80.a getDefaultCalendarCategory() {
        return this.defaultCalendarCategory;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public com.disney.wdpro.support.calendar.internal.k getDisabledDateStyle() {
        return this.disabledDateStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public Calendar getEndDate() {
        return this.endDate;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public String getEndOfCalendarDescription() {
        return this.endOfCalendarDescription;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public String getEndOfCalendarTitle() {
        return this.endOfCalendarTitle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public List<RecyclerView.p> getItemDecorations() {
        return this.itemDecorations;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public String getLegendNote() {
        return this.legendNote;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int getLegendStyle() {
        return this.legendStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public Locale getLocale() {
        return this.locale;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public String getMainHeaderLabel() {
        return this.mainHeaderLabel;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int getMainHeaderStyle() {
        return this.mainHeaderStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public h getMonthCellRecyclerItemAnimatorProvider() {
        return this.monthCellRecyclerItemAnimatorProvider;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public com.disney.wdpro.support.calendar.b getMonthCellViewAdapter() {
        return this.calendarMonthCellViewAdapter;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int getMonthHeaderFormatId() {
        return this.monthHeaderFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int getMonthHeaderStyle() {
        return this.monthHeaderStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int getMonthModeDateHeaderFormatId() {
        return this.monthModeDateHeaderFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public boolean getShowLegend() {
        return this.showLegend;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public Calendar getStartDate() {
        return this.startDate;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int getYearHeaderFormatId() {
        return this.yearHeaderFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public int getYearHeaderStyle() {
        return this.yearHeaderStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public boolean hasMainHeader() {
        return this.hasMainHeader;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public boolean hasMonthHeader() {
        return this.hasMonthHeader;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public boolean isAccessibilityCategoryNameEnabled() {
        return this.accessibilityCategoryNameEnabled;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public boolean isClearCalendarSelectionEnabled() {
        return this.clearCalendarSelectionEnabled;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public boolean isDayModeOn() {
        return this.dayModeOn;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public boolean isEndOfCalendarOn() {
        return (y.b(this.endOfCalendarTitle) || y.b(this.endOfCalendarDescription)) ? false : true;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public boolean isPreviousForwardButtonOn() {
        return this.hasPreviousForwardButton;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public boolean isToggleModeOn() {
        return this.toggleModeOn;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.e
    public void setEndDate(Calendar calendar) {
        if (this.dayModeOn || this.toggleModeOn) {
            throw new UnsupportedOperationException("Dynamic end date changes are not supported for Day Mode.");
        }
        if (calendar == null || !calendar.after(this.startDate)) {
            throw new UnsupportedOperationException("Invalid end date.");
        }
        this.endDate = calendar;
    }
}
