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
public class PriceCalendarConfiguration extends DefaultCalendarConfiguration {
    public static final String NON_SELECTABLE_CATEGORY = "NON_SELECTABLE_CATEGORY";
    public static final String SELECTABLE_CATEGORY = "SELECTABLE_CATEGORY";
    public static final String SELECTABLE_DEACTIVATED_CATEGORY = "SELECTABLE_DEACTIVATED_CATEGORY";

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

    private PriceCalendarConfiguration(Builder builder) {
        super(builder);
    }

    public static final class Builder extends DefaultCalendarConfiguration.BaseBuilder<Builder> {
        private int nonSelectableStyle;
        private int selectableStyle;
        private int selectedStyle;
        private boolean selectionDeactivatedCategoryEnabled;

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

        public Builder withSelectionDeactivatedStyleEnabled(boolean selectionDeactivatedStyleEnabled) {
            this.selectionDeactivatedCategoryEnabled = selectionDeactivatedStyleEnabled;
            return this;
        }

        public Builder withSelectableStyle(int selectableStyle) {
            this.selectableStyle = selectableStyle;
            return this;
        }

        public Builder withNonSelectableStyle(int nonSelectableStyle) {
            this.nonSelectableStyle = nonSelectableStyle;
            return this;
        }

        public Builder withSelectedStyle(int selectedStyle) {
            this.selectedStyle = selectedStyle;
            return this;
        }

        public Builder endOfCalendarOn(String title, String description) {
            this.endOfCalendarTitle = title;
            this.endOfCalendarDescription = description;
            return this;
        }

        @Override // com.disney.wdpro.support.calendar.configurations.DefaultCalendarConfiguration.BaseBuilder
        public PriceCalendarConfiguration build() {
            Preconditions.checkState(this.selectableStyle > 0, "You need to set the selectableStyle");
            Preconditions.checkState(this.nonSelectableStyle > 0, "You need to set the nonSelectableStyle");
            this.disabledDateStyle = new MonthCellViewStyle.Builder().fontStyle(this.nonSelectableStyle).selectable(false).focusable(this.nonSelectableAccessible).build();
            this.defaultCalendarCategory = createEnabledCategory();
            this.calendarCategoryList.add(this.defaultCalendarCategory);
            this.calendarCategoryList.add(createDisabledCategory());
            if (this.selectionDeactivatedCategoryEnabled) {
                this.calendarCategoryList.add(createDeactivatedCategory());
            }
            return new PriceCalendarConfiguration(this);
        }

        private CalendarCategory createEnabledCategory() {
            return new CalendarCategory.Builder().boxBackground(R.color.white).fontStyle(this.selectableStyle).selectedFontStyle(this.selectedStyle).selectionFilled(true).calendarCategoryInformation(new CalendarCategoryInformation.Builder().categoryName(PriceCalendarConfiguration.SELECTABLE_CATEGORY).build()).build();
        }

        private CalendarCategory createDisabledCategory() {
            return new CalendarCategory.Builder().boxBackground(R.color.white).fontStyle(this.nonSelectableStyle).selectable(false).calendarCategoryInformation(new CalendarCategoryInformation.Builder().categoryName(PriceCalendarConfiguration.NON_SELECTABLE_CATEGORY).build()).build();
        }

        private CalendarCategory createDeactivatedCategory() {
            return new CalendarCategory.Builder().boxBackground(R.color.white).fontStyle(this.nonSelectableStyle).selectable(true).selectionColor(R.color.text_gray).selectionFilled(true).calendarCategoryInformation(new CalendarCategoryInformation.Builder().categoryName(PriceCalendarConfiguration.SELECTABLE_DEACTIVATED_CATEGORY).build()).build();
        }
    }
}
