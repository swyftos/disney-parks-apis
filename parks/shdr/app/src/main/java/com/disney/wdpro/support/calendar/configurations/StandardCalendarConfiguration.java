package com.disney.wdpro.support.calendar.configurations;

import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.CalendarCategoryAdapter;
import com.disney.wdpro.support.calendar.model.CalendarCategory;
import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.calendar.model.DateRange;
import com.google.common.collect.Lists;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class StandardCalendarConfiguration extends DefaultCalendarConfiguration {

    public static final class Builder extends DefaultCalendarConfiguration.BaseBuilder<Builder> {
        @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration.BaseBuilder
        public StandardCalendarConfiguration build() {
            this.defaultCalendarCategory = new CalendarCategory.Builder().boxBackground(R.color.white).fontStyle(R.style.CalendarDate).selectionFilled(true).calendarCategoryInformation(new CalendarCategoryInformation.Builder().build()).build();
            if (this.adapter == null) {
                this.adapter = new CalendarCategoryAdapter() { // from class: com.disney.wdpro.support.calendar.configurations.StandardCalendarConfiguration.Builder.1
                    @Override // com.disney.wdpro.support.calendar.CalendarCategoryAdapter
                    public List<DateRange> getDateRangeListForCategory(CalendarCategoryInformation calendarCategoryInformation) {
                        if (!calendarCategoryInformation.equals(Builder.this.defaultCalendarCategory.getCalendarCategoryInformation())) {
                            return Lists.newArrayList();
                        }
                        Builder builder = Builder.this;
                        return Lists.newArrayList(new DateRange(builder.startDate, builder.endDate));
                    }
                };
            }
            this.calendarCategoryList.add(this.defaultCalendarCategory);
            return new StandardCalendarConfiguration(this);
        }

        public Builder dayModeOn() {
            this.dayModeOn = true;
            return this;
        }

        public Builder mainHeaderLabel(String str) {
            this.mainHeaderLabel = str;
            return this;
        }

        public Builder nonSelectableCategoryDetail(CalendarCategoryInformation calendarCategoryInformation) {
            this.calendarCategoryList.add(new CalendarCategory.Builder().boxBackground(-1).fontStyle(R.style.CalendarDisabledDate).selectable(false).calendarCategoryInformation(calendarCategoryInformation).build());
            return this;
        }

        public Builder toggleModeOn() {
            this.toggleModeOn = true;
            return this;
        }
    }

    private StandardCalendarConfiguration(Builder builder) {
        super(builder);
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getAccessibleDateFormatId() {
        return super.getAccessibleDateFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getAccessibleMonthFormatId() {
        return super.getAccessibleMonthFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ CalendarCategoryAdapter getAdapter() {
        return super.getAdapter();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ List getCalendarCategoryList() {
        return super.getCalendarCategoryList();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getDateFormatId() {
        return super.getDateFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getDayHeaderStyle() {
        return super.getDayHeaderStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getDayModeDateHeaderFormatId() {
        return super.getDayModeDateHeaderFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ CalendarCategory getDefaultCalendarCategory() {
        return super.getDefaultCalendarCategory();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ Calendar getEndDate() {
        return super.getEndDate();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getEndOfCalendarDescription() {
        return super.getEndOfCalendarDescription();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getEndOfCalendarTitle() {
        return super.getEndOfCalendarTitle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getFirstDayOfWeek() {
        return super.getFirstDayOfWeek();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ String getLegendNote() {
        return super.getLegendNote();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getLegendStyle() {
        return super.getLegendStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ Locale getLocale() {
        return super.getLocale();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ String getMainHeaderLabel() {
        return super.getMainHeaderLabel();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getMainHeaderStyle() {
        return super.getMainHeaderStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getMonthHeaderFormatId() {
        return super.getMonthHeaderFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getMonthHeaderStyle() {
        return super.getMonthHeaderStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getMonthModeDateHeaderFormatId() {
        return super.getMonthModeDateHeaderFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ boolean getShowLegend() {
        return super.getShowLegend();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ Calendar getStartDate() {
        return super.getStartDate();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ TimeZone getTimeZone() {
        return super.getTimeZone();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getYearHeaderFormatId() {
        return super.getYearHeaderFormatId();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getYearHeaderStyle() {
        return super.getYearHeaderStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ boolean hasMainHeader() {
        return super.hasMainHeader();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ boolean hasMonthHeader() {
        return super.hasMonthHeader();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ boolean isDayModeOn() {
        return super.isDayModeOn();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ boolean isEndOfCalendarOn() {
        return super.isEndOfCalendarOn();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ boolean isToggleModeOn() {
        return super.isToggleModeOn();
    }
}
