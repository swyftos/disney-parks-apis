package com.disney.wdpro.support.calendar.configurations;

import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
class i implements g {
    protected boolean accessibilityCategoryNameEnabled;
    protected int accessibleDateFormatId;
    protected int accessibleMonthFormatId;
    protected com.disney.wdpro.support.calendar.a adapter;
    protected List<n70.a> calendarCategoryList;
    protected com.disney.wdpro.support.calendar.b calendarMonthCellViewAdapter;
    protected boolean clearCalendarSelectionEnabled;
    protected h dateAccessibilitySuffixProvider;
    protected int dateFormatId;
    protected int dayHeaderStyle;
    protected int dayModeDateHeaderFormatId;
    protected boolean dayModeOn;
    protected n70.a defaultCalendarCategory;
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
    protected j monthCellRecyclerItemAnimatorProvider;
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
        protected h dateAccessibilitySuffixProvider;
        protected com.disney.wdpro.support.calendar.internal.k disabledDateStyle;
        protected Calendar endDate;
        protected String endOfCalendarDescription;
        protected String endOfCalendarTitle;
        protected List<RecyclerView.p> itemDecorations;
        protected j monthCellRecyclerItemAnimatorProvider;
        protected List<n70.a> calendarCategoryList = n1.i();
        protected Locale locale = Locale.getDefault();
        protected TimeZone timeZone = TimeZone.getDefault();
        protected boolean hasMonthHeader = true;
        protected int monthHeaderStyle = h70.m.CalendarMonthHeader;
        protected int dateFormatId = h70.l.calendar_date_format;
        protected int monthHeaderFormatId = h70.l.calendar_month_header_format;
        protected int yearHeaderFormatId = h70.l.calendar_year_header_format;
        protected int accessibleMonthFormatId = h70.l.calendar_accessible_month_format;
        protected int accessibleDateFormatId = h70.l.calendar_accessible_date_format;
        protected int monthModeDateHeaderFormatId = h70.l.calendar_month_mode_date_header_format;
        protected int dayModeDateHeaderFormatId = h70.l.calendar_day_mode_date_header_format;
        protected int yearHeaderStyle = h70.m.CalendarYearHeader;
        protected boolean hasMainHeader = false;
        protected int mainHeaderStyle = h70.m.CalendarMainHeader;
        protected String mainHeaderLabel = null;
        protected int dayHeaderStyle = h70.m.CalendarDayHeader;
        protected int legendStyleId = 1;
        protected int firstDayOfWeek = 1;
        protected boolean showLegend = false;
        protected String legendNote = null;
        protected boolean dayModeOn = false;
        protected boolean toggleModeOn = false;
        protected n70.a defaultCalendarCategory = null;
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

    i(a aVar) {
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

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int geMaxLegendsPerLine() {
        return this.maxLegendsPerLine;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int getAccessibleDateFormatId() {
        return this.accessibleDateFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int getAccessibleMonthFormatId() {
        return this.accessibleMonthFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public com.disney.wdpro.support.calendar.a getAdapter() {
        return this.adapter;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public List<n70.a> getCalendarCategoryList() {
        return this.calendarCategoryList;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public h getDateAccessibilitySuffixProvider() {
        return this.dateAccessibilitySuffixProvider;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int getDateFormatId() {
        return this.dateFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int getDayModeDateHeaderFormatId() {
        return this.dayModeDateHeaderFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public n70.a getDefaultCalendarCategory() {
        return this.defaultCalendarCategory;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public com.disney.wdpro.support.calendar.internal.k getDisabledDateStyle() {
        return this.disabledDateStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public Calendar getEndDate() {
        return this.endDate;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public String getEndOfCalendarDescription() {
        return this.endOfCalendarDescription;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public String getEndOfCalendarTitle() {
        return this.endOfCalendarTitle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public List<RecyclerView.p> getItemDecorations() {
        return this.itemDecorations;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public String getLegendNote() {
        return this.legendNote;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int getLegendStyle() {
        return this.legendStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public Locale getLocale() {
        return this.locale;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public String getMainHeaderLabel() {
        return this.mainHeaderLabel;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int getMainHeaderStyle() {
        return this.mainHeaderStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public j getMonthCellRecyclerItemAnimatorProvider() {
        return this.monthCellRecyclerItemAnimatorProvider;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public com.disney.wdpro.support.calendar.b getMonthCellViewAdapter() {
        return this.calendarMonthCellViewAdapter;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int getMonthHeaderFormatId() {
        return this.monthHeaderFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int getMonthHeaderStyle() {
        return this.monthHeaderStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int getMonthModeDateHeaderFormatId() {
        return this.monthModeDateHeaderFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public boolean getShowLegend() {
        return this.showLegend;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public Calendar getStartDate() {
        return this.startDate;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int getYearHeaderFormatId() {
        return this.yearHeaderFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int getYearHeaderStyle() {
        return this.yearHeaderStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public boolean hasMainHeader() {
        return this.hasMainHeader;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public boolean hasMonthHeader() {
        return this.hasMonthHeader;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public boolean isAccessibilityCategoryNameEnabled() {
        return this.accessibilityCategoryNameEnabled;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public boolean isClearCalendarSelectionEnabled() {
        return this.clearCalendarSelectionEnabled;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public boolean isDayModeOn() {
        return this.dayModeOn;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public boolean isEndOfCalendarOn() {
        return (y.b(this.endOfCalendarTitle) || y.b(this.endOfCalendarDescription)) ? false : true;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public boolean isPreviousForwardButtonOn() {
        return this.hasPreviousForwardButton;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public boolean isToggleModeOn() {
        return this.toggleModeOn;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.g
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
