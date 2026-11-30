package com.disney.wdpro.secommerce.ui.calendar.configurations;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.calendar.b;
import com.disney.wdpro.support.calendar.configurations.g;
import com.disney.wdpro.support.calendar.configurations.h;
import com.disney.wdpro.support.calendar.configurations.j;
import com.disney.wdpro.support.calendar.internal.k;
import com.google.common.base.y;
import com.google.common.collect.n1;
import h70.l;
import h70.m;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DefaultCalendarConfiguration implements g {
    protected boolean accessibilityCategoryNameEnabled;
    protected int accessibleDateFormatId;
    protected int accessibleMonthFormatId;
    protected com.disney.wdpro.support.calendar.a adapter;
    protected List<n70.a> calendarCategoryList;
    protected b calendarMonthCellViewAdapter;
    protected boolean clearCalendarSelectionEnabled;
    protected h dateAccessibilitySuffixProvider;
    protected int dateFormatId;
    protected int dayHeaderStyle;
    protected int dayModeDateHeaderFormatId;
    protected boolean dayModeOn;
    protected n70.a defaultCalendarCategory;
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

    public static abstract class BaseBuilder<T extends BaseBuilder> {
        protected com.disney.wdpro.support.calendar.a adapter;
        protected b calendarMonthCellViewAdapter;
        protected h dateAccessibilitySuffixProvider;
        protected k disabledDateStyle;
        protected Calendar endDate;
        protected String endOfCalendarDescription;
        protected String endOfCalendarTitle;
        protected List<RecyclerView.p> itemDecorations;
        protected j monthCellRecyclerItemAnimatorProvider;
        protected List<n70.a> calendarCategoryList = n1.i();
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
        protected n70.a defaultCalendarCategory = null;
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

    @Override // com.disney.wdpro.support.calendar.configurations.g
    public int geMaxLegendsPerLine() {
        return 0;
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

    public int getDayHeaderStyle() {
        return this.dayHeaderStyle;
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
    public k getDisabledDateStyle() {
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
    public b getMonthCellViewAdapter() {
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
