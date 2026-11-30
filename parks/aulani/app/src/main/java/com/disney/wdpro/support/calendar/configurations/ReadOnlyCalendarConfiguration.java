package com.disney.wdpro.support.calendar.configurations;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.CalendarCategoryAdapter;
import com.disney.wdpro.support.calendar.CalendarMonthCellViewAdapter;
import com.disney.wdpro.support.calendar.internal.DayViewHolder;
import com.disney.wdpro.support.calendar.internal.MonthCellViewStyle;
import com.disney.wdpro.support.calendar.model.CalendarCategory;
import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ReadOnlyCalendarConfiguration extends DefaultCalendarConfiguration {
    public static final String AVAILABLE_CATEGORY = "AVAILABLE_CATEGORY";
    public static final String NOT_AVAILABLE_CATEGORY = "NOT_AVAILABLE_CATEGORY";

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int geMaxLegendsPerLine() {
        return super.geMaxLegendsPerLine();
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
    public /* bridge */ /* synthetic */ DateAccessibilitySuffixProvider getDateAccessibilitySuffixProvider() {
        return super.getDateAccessibilitySuffixProvider();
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
    public /* bridge */ /* synthetic */ MonthCellViewStyle getDisabledDateStyle() {
        return super.getDisabledDateStyle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ Calendar getEndDate() {
        return super.getEndDate();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ String getEndOfCalendarDescription() {
        return super.getEndOfCalendarDescription();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ String getEndOfCalendarTitle() {
        return super.getEndOfCalendarTitle();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ int getFirstDayOfWeek() {
        return super.getFirstDayOfWeek();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ List getItemDecorations() {
        return super.getItemDecorations();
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
    public /* bridge */ /* synthetic */ MonthCellRecyclerItemAnimatorProvider getMonthCellRecyclerItemAnimatorProvider() {
        return super.getMonthCellRecyclerItemAnimatorProvider();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ CalendarMonthCellViewAdapter getMonthCellViewAdapter() {
        return super.getMonthCellViewAdapter();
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
    public /* bridge */ /* synthetic */ boolean isAccessibilityCategoryNameEnabled() {
        return super.isAccessibilityCategoryNameEnabled();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ boolean isClearCalendarSelectionEnabled() {
        return super.isClearCalendarSelectionEnabled();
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
    public /* bridge */ /* synthetic */ boolean isPreviousForwardButtonOn() {
        return super.isPreviousForwardButtonOn();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ boolean isToggleModeOn() {
        return super.isToggleModeOn();
    }

    @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration, com.disney.wdpro.support.calendar.configurations.CalendarConfiguration
    public /* bridge */ /* synthetic */ void setEndDate(Calendar endDate) {
        super.setEndDate(endDate);
    }

    private ReadOnlyCalendarConfiguration(Builder builder) {
        super(builder);
    }

    public static final class Builder extends DefaultCalendarConfiguration.BaseBuilder<Builder> {
        private int availableStyle;
        private int notAvailableStyle;

        public Builder withCalendarCategoryAdapter(CalendarCategoryAdapter calendarCategoryAdapter) {
            this.adapter = calendarCategoryAdapter;
            return this;
        }

        public Builder withCalendarMonthCellViewAdapter(CalendarMonthCellViewAdapter<? extends DayViewHolder> calendarMonthCellViewAdapter) {
            this.calendarMonthCellViewAdapter = calendarMonthCellViewAdapter;
            return this;
        }

        public Builder addItemDecoration(RecyclerView.ItemDecoration itemDecoration) {
            if (this.itemDecorations == null) {
                this.itemDecorations = Lists.newArrayList();
            }
            this.itemDecorations.add(itemDecoration);
            return this;
        }

        public Builder withMonthCellRecyclerItemAnimatorProvider(MonthCellRecyclerItemAnimatorProvider monthCellRecyclerItemAnimatorProvider) {
            this.monthCellRecyclerItemAnimatorProvider = monthCellRecyclerItemAnimatorProvider;
            return this;
        }

        public Builder withDateAccessibilitySuffixProvider(DateAccessibilitySuffixProvider dateAccessibilitySuffixProvider) {
            this.dateAccessibilitySuffixProvider = dateAccessibilitySuffixProvider;
            return this;
        }

        public Builder withAccessibleDateFormatResId(int accessibleDateFormatId) {
            this.accessibleDateFormatId = accessibleDateFormatId;
            return this;
        }

        public Builder withAccessibilityCategoryNameEnabled(boolean accessibilityCategoryNameEnabled) {
            this.accessibilityCategoryNameEnabled = accessibilityCategoryNameEnabled;
            return this;
        }

        public Builder withClearCalendarSelectionEnabled(boolean clearCalendarSelectionEnabled) {
            this.clearCalendarSelectionEnabled = clearCalendarSelectionEnabled;
            return this;
        }

        public Builder withAvailableStyle(int availableStyle) {
            this.availableStyle = availableStyle;
            return this;
        }

        public Builder withNotAvailableStyle(int notAvailableStyle) {
            this.notAvailableStyle = notAvailableStyle;
            return this;
        }

        @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration.BaseBuilder
        public ReadOnlyCalendarConfiguration build() {
            Preconditions.checkState(this.availableStyle > 0, "You need to set the availableStyle");
            Preconditions.checkState(this.notAvailableStyle > 0, "You need to set the notAvailableStyle");
            this.disabledDateStyle = new MonthCellViewStyle.Builder().fontStyle(this.notAvailableStyle).selectable(false).focusable(this.nonSelectableAccessible).build();
            this.defaultCalendarCategory = createReadOnlyAvailableCategory();
            this.calendarCategoryList.add(this.defaultCalendarCategory);
            this.calendarCategoryList.add(createReadOnlyUnavailableCategory());
            return new ReadOnlyCalendarConfiguration(this);
        }

        private CalendarCategory createReadOnlyAvailableCategory() {
            return new CalendarCategory.Builder().boxBackground(R.color.white).fontStyle(this.availableStyle).selectable(false).calendarCategoryInformation(new CalendarCategoryInformation.Builder().categoryName(ReadOnlyCalendarConfiguration.AVAILABLE_CATEGORY).build()).build();
        }

        private CalendarCategory createReadOnlyUnavailableCategory() {
            return new CalendarCategory.Builder().boxBackground(R.color.white).fontStyle(this.notAvailableStyle).selectable(false).calendarCategoryInformation(new CalendarCategoryInformation.Builder().categoryName(ReadOnlyCalendarConfiguration.NOT_AVAILABLE_CATEGORY).build()).build();
        }
    }
}
