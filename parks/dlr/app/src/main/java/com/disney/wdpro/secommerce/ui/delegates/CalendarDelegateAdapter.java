package com.disney.wdpro.secommerce.ui.delegates;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.ui.adapters.PriceCalendarCategoryAdapter;
import com.disney.wdpro.secommerce.ui.calendar.adapters.PriceCalendarMonthCellViewAdapter;
import com.disney.wdpro.secommerce.ui.calendar.configurations.PriceCalendarConfiguration;
import com.disney.wdpro.secommerce.ui.calendar.model.PriceCellMap;
import com.disney.wdpro.secommerce.ui.decorators.CalendarHeaderDividerItemDecoration;
import com.disney.wdpro.secommerce.ui.decorators.CalendarPriceDividerItemDecoration;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.model.CalendarItem;
import com.disney.wdpro.secommerce.util.DateTimeUtil;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class CalendarDelegateAdapter implements com.disney.wdpro.commons.adapter.c<CalendarViewHolder, CalendarItem> {
    private static final int ANIMATION_DELAY = 500;
    private final CalendarDelegateListener calendarDelegateListener;
    private Calendar calendarEventEndDate;
    private Calendar calendarEventStartDate;
    private CalendarViewHolder calendarViewHolder;
    private SpecialEventCommerceConfiguration commerceConfiguration;
    private PriceCellMap currentPriceCellMap;
    private PriceCalendarCategoryAdapter priceCalendarCategoryAdapter;
    private final PriceCalendarMonthCellViewAdapter priceCalendarMonthCellViewAdapter;
    private boolean updateCalendar = true;

    public interface CalendarDelegateListener {
        void onCalendarDateSelected(Calendar calendar);
    }

    public class CalendarViewHolder extends RecyclerView.g0 {
        private final DisneyCalendarView calendar;
        private final DisneyCalendarView.e onDateSelectedListener;

        public CalendarViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.se_item_calendar_row, viewGroup, false));
            this.calendar = (DisneyCalendarView) ((RecyclerView.g0) this).itemView;
            this.onDateSelectedListener = new DisneyCalendarView.e() { // from class: com.disney.wdpro.secommerce.ui.delegates.CalendarDelegateAdapter.CalendarViewHolder.1
                @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.e
                public boolean onDateSelected(Calendar calendar, n70.c cVar) {
                    CalendarDelegateAdapter.this.calendarDelegateListener.onCalendarDateSelected(calendar);
                    if (CalendarDelegateAdapter.this.currentPriceCellMap == null) {
                        return true;
                    }
                    CalendarDelegateAdapter.this.currentPriceCellMap.setSelectedDate(calendar);
                    return true;
                }

                @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.e
                public void onNonSelectableDateTapped() {
                }

                @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.e
                public void onSelectionCleared() {
                }
            };
        }
    }

    public CalendarDelegateAdapter(CalendarDelegateListener calendarDelegateListener, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        this.calendarDelegateListener = calendarDelegateListener;
        this.commerceConfiguration = specialEventCommerceConfiguration;
        this.priceCalendarMonthCellViewAdapter = new PriceCalendarMonthCellViewAdapter(cBCommerceSpecialEventsManager);
    }

    private PriceCalendarConfiguration setupConfiguration(Context context, Calendar calendar) {
        PriceCalendarConfiguration.Builder builderWithCalendarMonthCellViewAdapter = new PriceCalendarConfiguration.Builder().startDate(this.calendarEventStartDate).endDate(this.calendarEventEndDate).addItemDecoration(new CalendarHeaderDividerItemDecoration(context, R.dimen.calendar_month_cell_internal_span)).addItemDecoration(new CalendarPriceDividerItemDecoration(context)).adapter(this.priceCalendarCategoryAdapter).withCalendarMonthCellViewAdapter(this.priceCalendarMonthCellViewAdapter);
        TimeZone timeZone = this.commerceConfiguration.getThemePark().getTimeZone();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date());
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTime(DateTimeUtil.getCurrentTimeByTimeZone(calendar2, timeZone));
        if (calendar != null && !DateTimeUtil.isSameDate(calendar2, calendar3) && DateTimeUtil.isSameDate(calendar, calendar3)) {
            builderWithCalendarMonthCellViewAdapter.timeZone(timeZone);
        }
        PriceCalendarConfiguration priceCalendarConfigurationBuild = builderWithCalendarMonthCellViewAdapter.build();
        this.priceCalendarMonthCellViewAdapter.setConfiguration(priceCalendarConfigurationBuild);
        return priceCalendarConfigurationBuild;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void setEventDates(Calendar calendar, Calendar calendar2) {
        this.calendarEventStartDate = calendar;
        this.calendarEventEndDate = calendar2;
        PriceCalendarCategoryAdapter priceCalendarCategoryAdapter = this.priceCalendarCategoryAdapter;
        if (priceCalendarCategoryAdapter == null) {
            this.priceCalendarCategoryAdapter = new PriceCalendarCategoryAdapter(calendar, calendar2);
        } else {
            priceCalendarCategoryAdapter.setStartDate(calendar);
            this.priceCalendarCategoryAdapter.setEndDate(this.calendarEventEndDate);
        }
    }

    public void setPrices(PriceCellMap priceCellMap, boolean z) {
        this.priceCalendarMonthCellViewAdapter.setPrices(priceCellMap);
        this.priceCalendarCategoryAdapter.setPrices(priceCellMap);
        this.updateCalendar = z;
    }

    public CalendarViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        CalendarViewHolder calendarViewHolder = new CalendarViewHolder(viewGroup);
        CalendarViewHolder calendarViewHolder2 = this.calendarViewHolder;
        if (calendarViewHolder2 != null && calendarViewHolder2.isRecyclable()) {
            CalendarViewHolder calendarViewHolder3 = this.calendarViewHolder;
            if (((RecyclerView.g0) calendarViewHolder3).itemView.getParent() != null) {
                ((ViewGroup) ((RecyclerView.g0) calendarViewHolder3).itemView.getParent()).removeView(((RecyclerView.g0) calendarViewHolder3).itemView);
            }
            return calendarViewHolder3;
        }
        calendarViewHolder.calendar.setVisibility(0);
        calendarViewHolder.calendar.configure(setupConfiguration(((RecyclerView.g0) calendarViewHolder).itemView.getContext(), null));
        calendarViewHolder.calendar.setOnDateSelectedListener(calendarViewHolder.onDateSelectedListener);
        this.calendarViewHolder = calendarViewHolder;
        return calendarViewHolder;
    }

    public void onBindViewHolder(final CalendarViewHolder calendarViewHolder, final CalendarItem calendarItem) {
        this.currentPriceCellMap = calendarItem.getPriceCellMap();
        if (this.updateCalendar) {
            this.updateCalendar = false;
            if (calendarItem.getSelectedDate() != null) {
                calendarViewHolder.calendar.configure(setupConfiguration(((RecyclerView.g0) calendarViewHolder).itemView.getContext(), calendarItem.getSelectedDate()));
                r0.g0(calendarViewHolder.calendar, new Runnable() { // from class: com.disney.wdpro.secommerce.ui.delegates.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        calendarViewHolder.calendar.setSelectedDate(calendarItem.getSelectedDate());
                    }
                }, 500L);
            }
        }
        if (calendarItem.getSelectedDate() != null) {
            calendarViewHolder.calendar.setSelectedDate(calendarItem.getSelectedDate());
        }
    }
}
