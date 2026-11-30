package com.disney.wdpro.support.calendar.configurations;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.CalendarCategoryAdapter;
import com.disney.wdpro.support.calendar.CalendarMonthCellViewAdapter;
import com.disney.wdpro.support.calendar.internal.MonthCellViewStyle;
import com.disney.wdpro.support.calendar.model.CalendarCategory;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class DefaultCalendarConfiguration implements CalendarConfiguration {
    protected boolean accessibilityCategoryNameEnabled;
    protected int accessibleDateFormatId;
    protected int accessibleMonthFormatId;
    protected CalendarCategoryAdapter adapter;
    protected List<CalendarCategory> calendarCategoryList;
    protected CalendarMonthCellViewAdapter calendarMonthCellViewAdapter;
    protected boolean clearCalendarSelectionEnabled;
    protected DateAccessibilitySuffixProvider dateAccessibilitySuffixProvider;
    protected int dateFormatId;
    protected int dayHeaderStyle;
    protected int dayModeDateHeaderFormatId;
    protected boolean dayModeOn;
    protected CalendarCategory defaultCalendarCategory;
    protected MonthCellViewStyle disabledDateStyle;
    protected Calendar endDate;
    protected String endOfCalendarDescription;
    protected String endOfCalendarTitle;
    protected int firstDayOfWeek;
    protected boolean hasMainHeader;
    protected boolean hasMonthHeader;
    protected boolean hasPreviousForwardButton;
    protected List<RecyclerView.ItemDecoration> itemDecorations;
    protected String legendNote;
    protected int legendStyle;
    protected Locale locale;
    protected String mainHeaderLabel;
    protected int mainHeaderStyle;
    protected int maxLegendsPerLine;
    protected MonthCellRecyclerItemAnimatorProvider monthCellRecyclerItemAnimatorProvider;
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

    private DefaultCalendarConfiguration() {
    }

    DefaultCalendarConfiguration(BaseBuilder builder) {
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
        this.calendarCategoryList = builder.calendarCategoryList;
        this.defaultCalendarCategory = null;
        this.locale = builder.locale;
        this.timeZone = builder.timeZone;
        this.hasMonthHeader = builder.hasMonthHeader;
        this.monthHeaderStyle = builder.monthHeaderStyle;
        this.dateFormatId = builder.dateFormatId;
        this.monthHeaderFormatId = builder.monthHeaderFormatId;
        this.yearHeaderFormatId = builder.yearHeaderFormatId;
        this.accessibleMonthFormatId = builder.accessibleMonthFormatId;
        this.accessibleDateFormatId = builder.accessibleDateFormatId;
        this.yearHeaderStyle = builder.yearHeaderStyle;
        this.hasMainHeader = builder.hasMainHeader;
        this.mainHeaderStyle = builder.mainHeaderStyle;
        this.mainHeaderLabel = builder.mainHeaderLabel;
        this.monthModeDateHeaderFormatId = builder.monthModeDateHeaderFormatId;
        this.dayModeDateHeaderFormatId = builder.dayModeDateHeaderFormatId;
        this.dayHeaderStyle = builder.dayHeaderStyle;
        this.legendStyle = builder.legendStyleId;
        this.firstDayOfWeek = builder.firstDayOfWeek;
        this.showLegend = builder.showLegend;
        this.legendNote = builder.legendNote;
        this.dayModeOn = builder.dayModeOn;
        this.toggleModeOn = builder.toggleModeOn;
        this.endOfCalendarTitle = builder.endOfCalendarTitle;
        this.endOfCalendarDescription = builder.endOfCalendarDescription;
        this.defaultCalendarCategory = builder.defaultCalendarCategory;
        this.adapter = builder.adapter;
        this.calendarMonthCellViewAdapter = builder.calendarMonthCellViewAdapter;
        this.itemDecorations = builder.itemDecorations;
        this.monthCellRecyclerItemAnimatorProvider = builder.monthCellRecyclerItemAnimatorProvider;
        this.dateAccessibilitySuffixProvider = builder.dateAccessibilitySuffixProvider;
        this.accessibilityCategoryNameEnabled = builder.accessibilityCategoryNameEnabled;
        this.clearCalendarSelectionEnabled = builder.clearCalendarSelectionEnabled;
        this.disabledDateStyle = builder.disabledDateStyle;
        this.maxLegendsPerLine = builder.maxLegendsPerLine;
        this.hasPreviousForwardButton = builder.hasPreviousForwardButton;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public Locale getLocale() {
        return this.locale;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public boolean hasMonthHeader() {
        return this.hasMonthHeader;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getMonthHeaderStyle() {
        return this.monthHeaderStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getDateFormatId() {
        return this.dateFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getMonthHeaderFormatId() {
        return this.monthHeaderFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getYearHeaderFormatId() {
        return this.yearHeaderFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getAccessibleMonthFormatId() {
        return this.accessibleMonthFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getAccessibleDateFormatId() {
        return this.accessibleDateFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getYearHeaderStyle() {
        return this.yearHeaderStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public boolean hasMainHeader() {
        return this.hasMainHeader;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getMainHeaderStyle() {
        return this.mainHeaderStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public String getMainHeaderLabel() {
        return this.mainHeaderLabel;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getMonthModeDateHeaderFormatId() {
        return this.monthModeDateHeaderFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getDayModeDateHeaderFormatId() {
        return this.dayModeDateHeaderFormatId;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getDayHeaderStyle() {
        return this.dayHeaderStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public Calendar getEndDate() {
        return this.endDate;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public void setEndDate(Calendar endDate) {
        if (this.dayModeOn || this.toggleModeOn) {
            throw new UnsupportedOperationException("Dynamic end date changes are not supported for Day Mode.");
        }
        if (endDate == null || !endDate.after(this.startDate)) {
            throw new UnsupportedOperationException("Invalid end date.");
        }
        this.endDate = endDate;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public Calendar getStartDate() {
        return this.startDate;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int getLegendStyle() {
        return this.legendStyle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public boolean getShowLegend() {
        return this.showLegend;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public String getLegendNote() {
        return this.legendNote;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public List<CalendarCategory> getCalendarCategoryList() {
        return this.calendarCategoryList;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public CalendarCategory getDefaultCalendarCategory() {
        return this.defaultCalendarCategory;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public boolean isDayModeOn() {
        return this.dayModeOn;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public boolean isToggleModeOn() {
        return this.toggleModeOn;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public boolean isPreviousForwardButtonOn() {
        return this.hasPreviousForwardButton;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public boolean isEndOfCalendarOn() {
        return (Strings.isNullOrEmpty(this.endOfCalendarTitle) || Strings.isNullOrEmpty(this.endOfCalendarDescription)) ? false : true;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public String getEndOfCalendarTitle() {
        return this.endOfCalendarTitle;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public String getEndOfCalendarDescription() {
        return this.endOfCalendarDescription;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public CalendarCategoryAdapter getAdapter() {
        return this.adapter;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public CalendarMonthCellViewAdapter getMonthCellViewAdapter() {
        return this.calendarMonthCellViewAdapter;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public List<RecyclerView.ItemDecoration> getItemDecorations() {
        return this.itemDecorations;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public MonthCellRecyclerItemAnimatorProvider getMonthCellRecyclerItemAnimatorProvider() {
        return this.monthCellRecyclerItemAnimatorProvider;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public DateAccessibilitySuffixProvider getDateAccessibilitySuffixProvider() {
        return this.dateAccessibilitySuffixProvider;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public boolean isAccessibilityCategoryNameEnabled() {
        return this.accessibilityCategoryNameEnabled;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public boolean isClearCalendarSelectionEnabled() {
        return this.clearCalendarSelectionEnabled;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public int geMaxLegendsPerLine() {
        return this.maxLegendsPerLine;
    }

    @Override // com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public MonthCellViewStyle getDisabledDateStyle() {
        return this.disabledDateStyle;
    }

    public static abstract class BaseBuilder<T extends BaseBuilder> {
        protected CalendarCategoryAdapter adapter;
        protected CalendarMonthCellViewAdapter calendarMonthCellViewAdapter;
        protected DateAccessibilitySuffixProvider dateAccessibilitySuffixProvider;
        protected MonthCellViewStyle disabledDateStyle;
        protected Calendar endDate;
        protected String endOfCalendarDescription;
        protected String endOfCalendarTitle;
        protected List<RecyclerView.ItemDecoration> itemDecorations;
        protected MonthCellRecyclerItemAnimatorProvider monthCellRecyclerItemAnimatorProvider;
        protected List<CalendarCategory> calendarCategoryList = Lists.newArrayList();
        protected Locale locale = Locale.getDefault();
        protected TimeZone timeZone = TimeZone.getDefault();
        protected boolean hasMonthHeader = true;
        protected int monthHeaderStyle = R.style.CalendarMonthHeader;
        protected int dateFormatId = R.string.calendar_date_format;
        protected int monthHeaderFormatId = R.string.calendar_month_header_format;
        protected int yearHeaderFormatId = R.string.calendar_year_header_format;
        protected int accessibleMonthFormatId = R.string.calendar_accessible_month_format;
        protected int accessibleDateFormatId = R.string.calendar_accessible_date_format;
        protected int monthModeDateHeaderFormatId = R.string.calendar_month_mode_date_header_format;
        protected int dayModeDateHeaderFormatId = R.string.calendar_day_mode_date_header_format;
        protected int yearHeaderStyle = R.style.CalendarYearHeader;
        protected boolean hasMainHeader = false;
        protected int mainHeaderStyle = R.style.CalendarMainHeader;
        protected String mainHeaderLabel = null;
        protected int dayHeaderStyle = R.style.CalendarDayHeader;
        protected int legendStyleId = 1;
        protected int firstDayOfWeek = 1;
        protected boolean showLegend = false;
        protected String legendNote = null;
        protected boolean dayModeOn = false;
        protected boolean toggleModeOn = false;
        protected CalendarCategory defaultCalendarCategory = null;
        protected boolean accessibilityCategoryNameEnabled = true;
        protected boolean clearCalendarSelectionEnabled = true;
        protected boolean nonSelectableAccessible = false;
        protected int maxLegendsPerLine = 2;
        protected boolean hasPreviousForwardButton = false;
        protected Calendar startDate = new GregorianCalendar(this.timeZone);

        public abstract DefaultCalendarConfiguration build();

        protected BaseBuilder() {
        }

        public T previousForwardButtonOn() {
            this.hasPreviousForwardButton = true;
            return this;
        }

        public T startDate(Calendar startDate) {
            this.startDate = startDate;
            return this;
        }

        public T endDate(Calendar endDate) {
            this.endDate = endDate;
            return this;
        }

        public T showLegend(boolean showLegend) {
            this.showLegend = showLegend;
            return this;
        }

        public T adapter(CalendarCategoryAdapter adapter) {
            this.adapter = adapter;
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
}
