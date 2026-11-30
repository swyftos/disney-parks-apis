package com.disney.wdpro.support.calendar.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.CalendarCategoryAdapter;
import com.disney.wdpro.support.calendar.configurations.CalendarConfiguration;
import com.disney.wdpro.support.calendar.configurations.MonthCellRecyclerItemAnimatorProvider;
import com.disney.wdpro.support.calendar.model.CalendarCategory;
import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.calendar.model.DateRange;
import com.google.common.collect.Lists;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class MonthModeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final int MESSAGE_HOLDER_TYPE = -1;
    private static final int MONTH_HOLDER_TYPE = 0;
    private final CalendarCategoryAdapter calendarCategoryAdapter;
    private final Map<MonthCellViewStyle, CalendarCategory> calendarViewDataMap = new HashMap();
    private final CalendarConfiguration configuration;
    private final DateRange dateRange;
    private final Calendar focusedMonth;
    private final int itemCount;
    private MonthCellStyleFactory monthCellStyleFactory;
    private final int monthCount;
    private final PeekingLayoutParamsBuilder peekingLayoutParamsBuilder;
    private final MonthModeRecyclerView.SelectionManager selectionManager;

    MonthModeAdapter(DateRange dateRange, MonthModeRecyclerView.SelectionManager selectionManager, CalendarConfiguration configuration, PeekingLayoutParamsBuilder peekingLayoutParamsBuilder) {
        this.dateRange = dateRange;
        this.selectionManager = selectionManager;
        this.configuration = configuration;
        this.calendarCategoryAdapter = configuration.getAdapter();
        this.focusedMonth = (Calendar) dateRange.getStart().clone();
        int monthsSinceDate = MonthModel.getMonthsSinceDate(dateRange.getStart(), dateRange.getEnd());
        int i = monthsSinceDate + 1;
        this.monthCount = i;
        this.itemCount = configuration.isEndOfCalendarOn() ? monthsSinceDate + 2 : i;
        this.peekingLayoutParamsBuilder = peekingLayoutParamsBuilder;
        buildCalendarStyleFactory(configuration, dateRange);
    }

    boolean isItemMonthType(int position) {
        return getItemViewType(position) >= 0;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, com.disney.wdpro.support.calendar.internal.MonthCellRecyclerView] */
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == -1) {
            ViewGroup.MarginLayoutParams marginLayoutParams = this.peekingLayoutParamsBuilder.getMarginLayoutParams(parent.getWidth(), -1);
            CalendarMessageView calendarMessageView = new CalendarMessageView(parent.getContext());
            calendarMessageView.setLayoutParams(marginLayoutParams);
            return new MessageViewHolder(calendarMessageView);
        }
        ?? monthCellRecyclerView = new MonthCellRecyclerView(parent.getContext());
        MonthCellRecyclerItemAnimatorProvider monthCellRecyclerItemAnimatorProvider = this.configuration.getMonthCellRecyclerItemAnimatorProvider();
        if (monthCellRecyclerItemAnimatorProvider != null) {
            monthCellRecyclerView.setItemAnimator(monthCellRecyclerItemAnimatorProvider.getMonthCellRecyclerItemAnimator());
        }
        monthCellRecyclerView.setSelectionManager(this.selectionManager);
        int dimensionPixelSize = parent.getResources().getDimensionPixelSize(R.dimen.calendar_month_separation);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams2.setMargins(dimensionPixelSize, 0, dimensionPixelSize, 0);
        monthCellRecyclerView.setLayoutParams(marginLayoutParams2);
        MonthViewHolder monthViewHolder = new MonthViewHolder(monthCellRecyclerView);
        monthViewHolder.init(this.monthCellStyleFactory);
        return monthViewHolder;
    }

    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        if (holder.getItemViewType() == -1) {
            ((MessageViewHolder) holder).setContent(this.configuration.getEndOfCalendarTitle(), this.configuration.getEndOfCalendarDescription());
            return;
        }
        this.focusedMonth.setTime(this.dateRange.getStart().getTime());
        this.focusedMonth.add(2, position);
        ((MonthViewHolder) holder).stylize(position, this.monthCount, this.focusedMonth);
    }

    public int getItemViewType(int position) {
        if (position < this.monthCount) {
            return position;
        }
        return -1;
    }

    public int getItemCount() {
        return this.itemCount;
    }

    int findMonthPosition(Calendar month) {
        return MonthModel.getMonthsSinceDate(this.dateRange.getStart(), month);
    }

    private Map.Entry<MonthCellViewStyle, CalendarCategory> findViewDataForCategory(CalendarCategory calendarCategory) {
        Iterator<Map.Entry<MonthCellViewStyle, CalendarCategory>> it = this.calendarViewDataMap.entrySet().iterator();
        Map.Entry<MonthCellViewStyle, CalendarCategory> next = null;
        while (it.hasNext() && (next == null || !calendarCategory.equals(next.getValue()))) {
            next = it.next();
        }
        return next;
    }

    void updateStyles() {
        for (CalendarCategory calendarCategory : this.configuration.getCalendarCategoryList()) {
            List<DateRange> dateRangeListForCategory = this.calendarCategoryAdapter.getDateRangeListForCategory(calendarCategory.getCalendarCategoryInformation());
            Map.Entry<MonthCellViewStyle, CalendarCategory> entryFindViewDataForCategory = findViewDataForCategory(calendarCategory);
            if (entryFindViewDataForCategory != null && calendarCategory.equals(entryFindViewDataForCategory.getValue())) {
                this.monthCellStyleFactory.updateDate(entryFindViewDataForCategory.getKey(), dateRangeListForCategory);
            }
        }
    }

    private MonthCellViewStyle getCalendarViewData(CalendarCategory calendarCategory) {
        CalendarCategoryInformation calendarCategoryInformation = calendarCategory.getCalendarCategoryInformation();
        return new MonthCellViewStyle.Builder().selectable(calendarCategory.isSelectable()).categoryName(calendarCategoryInformation.getCategoryName()).value(calendarCategoryInformation.getPriceValue()).legendFormattedPrice(calendarCategoryInformation.getLegendFormattedPrice()).accessibilityFormattedPrice(calendarCategoryInformation.getAccessibilityFormattedPrice()).accessibilitySuffix(calendarCategoryInformation.getAccessibilitySuffix()).background(calendarCategory.getBoxBackground()).fontStyle(calendarCategory.getFontStyle()).selectedFontStyle(calendarCategory.getSelectedFontStyle()).selectionColor(calendarCategory.getSelectionColor()).isSelectionFilled(calendarCategory.isSelectionFilled()).build();
    }

    private void buildCalendarStyleFactory(CalendarConfiguration configuration, DateRange dateRange) {
        List<DateRange> listNewArrayList;
        MonthCellStyleFactory.Builder builderDateRange = new MonthCellStyleFactory.Builder().locale(configuration.getLocale()).dateRange(dateRange);
        MonthCellViewStyle disabledDateStyle = configuration.getDisabledDateStyle();
        if (disabledDateStyle != null) {
            builderDateRange.disabledDateStyle(disabledDateStyle);
        }
        for (CalendarCategory calendarCategory : configuration.getCalendarCategoryList()) {
            CalendarCategoryInformation calendarCategoryInformation = calendarCategory.getCalendarCategoryInformation();
            CalendarCategoryAdapter calendarCategoryAdapter = this.calendarCategoryAdapter;
            if (calendarCategoryAdapter != null) {
                listNewArrayList = calendarCategoryAdapter.getDateRangeListForCategory(calendarCategoryInformation);
            } else {
                listNewArrayList = Lists.newArrayList();
            }
            MonthCellViewStyle calendarViewData = getCalendarViewData(calendarCategory);
            builderDateRange.categoryStyle(listNewArrayList, calendarViewData);
            this.calendarViewDataMap.put(calendarViewData, calendarCategory);
        }
        if (configuration.getDefaultCalendarCategory() != null) {
            builderDateRange.defaultDateStyle(getCalendarViewData(configuration.getDefaultCalendarCategory()));
        }
        this.monthCellStyleFactory = builderDateRange.build();
    }

    CalendarCategory findCalendarCategory(Calendar date) {
        return this.calendarViewDataMap.get(this.monthCellStyleFactory.getStyleType(date));
    }

    public void clearSelection(boolean shouldNotifyDataSetChanged) {
        this.selectionManager.clearSelection(shouldNotifyDataSetChanged);
    }

    private class MonthViewHolder extends RecyclerView.ViewHolder {
        private final MonthCellRecyclerView monthView;

        /* JADX WARN: Multi-variable type inference failed */
        MonthViewHolder(View itemView) {
            super(itemView);
            this.monthView = (MonthCellRecyclerView) itemView;
        }

        public void init(MonthCellStyleFactory monthCellStyleFactory) {
            this.monthView.init(MonthModeAdapter.this.configuration, monthCellStyleFactory);
        }

        public void stylize(int position, int itemCount, Calendar month) {
            this.monthView.stylize(position, itemCount, MonthModeAdapter.this.configuration.isEndOfCalendarOn(), month, MonthModeAdapter.this.configuration);
        }
    }

    private class MessageViewHolder extends RecyclerView.ViewHolder {
        private final CalendarMessageView calendarMessageView;

        MessageViewHolder(View itemView) {
            super(itemView);
            this.calendarMessageView = (CalendarMessageView) itemView;
        }

        void setContent(String title, String description) {
            this.calendarMessageView.setTitle(title);
            this.calendarMessageView.setDescription(description);
        }
    }
}
