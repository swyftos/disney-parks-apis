package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.animators.PriceSelectedScaleItemAnimator;
import com.disney.wdpro.ticketcommerce.ui.decorators.PriceSelectedCellItemDecoration;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarItem;
import com.disney.wdpro.ticketcommerce.ui.model.PriceCellMap;
import com.disney.wdpro.ticketcommerce.util.CalendarHeaderDateHelper;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarDelegateAdapter implements com.disney.wdpro.commons.adapter.c<CalendarViewHolder, CalendarItem> {
    private static final int NO_DELAY = 0;
    private static final int SELECTION_DELAY = 200;
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private final CalendarDelegateListener calendarDelegateListener;
    private CalendarViewHolder calendarViewHolder;
    private PriceCellMap currentPriceCellMap;
    private boolean enable = true;
    private boolean isIotaTicket;
    private boolean loading;
    private Calendar maxCalendarDate;
    private final PriceCalendarCategoryAdapter priceCalendarCategoryAdapter;
    private final PriceMonthCellViewAdapter priceMonthCellViewAdapter;
    private final RemoteConfiguration remoteConfiguration;
    private final Calendar startDate;
    private final x time;

    public interface CalendarDelegateListener {
        void onCalendarDateSelected(Calendar calendar);

        void onChangedMonth(Calendar calendar);
    }

    public class CalendarViewHolder extends RecyclerView.g0 {
        private final DisneyCalendarView calendar;

        public CalendarViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.calendar_row_layout, viewGroup, false));
            DisneyCalendarView disneyCalendarView = ((RecyclerView.g0) this).itemView;
            this.calendar = disneyCalendarView;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((LinearLayout) disneyCalendarView.findViewById(R.id.calendar_header)).getLayoutParams();
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.calendar_header_bottom));
            r0.o0(disneyCalendarView.findViewById(R.id.calendar_month_year_header), true);
        }
    }

    public CalendarDelegateAdapter(CalendarDelegateListener calendarDelegateListener, x xVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, String str, boolean z) {
        this.calendarDelegateListener = calendarDelegateListener;
        this.time = xVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        Calendar nowTrimedCalendar = CalendarUtils.getNowTrimedCalendar(xVar);
        this.startDate = nowTrimedCalendar;
        this.maxCalendarDate = CalendarUtils.getDefaultMaxCalendarDate(CalendarUtils.getNowTrimedCalendar(xVar));
        this.priceMonthCellViewAdapter = new PriceMonthCellViewAdapter(str, new SimpleDateFormat(CalendarUtils.MONTH_PATTERN));
        this.priceCalendarCategoryAdapter = new PriceCalendarCategoryAdapter(nowTrimedCalendar, this.maxCalendarDate);
        this.isIotaTicket = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateViewHolder$0(DisneyCalendarView disneyCalendarView, Calendar calendar) {
        CalendarHeaderDateHelper.applyMonthYearHeader(disneyCalendarView, calendar, this.remoteConfiguration, this.appVersionUtils);
        this.calendarDelegateListener.onChangedMonth(calendar);
    }

    private com.disney.wdpro.support.calendar.configurations.i setupConfiguration(final Context context) {
        com.disney.wdpro.support.calendar.configurations.i.a aVarP = new com.disney.wdpro.support.calendar.configurations.i.a().d(this.startDate).b(this.maxCalendarDate).s(R.style.CalendarDateText).r(R.style.CalendarDateDisabledText).t(R.style.CalendarDateSelectedText).m(this.priceCalendarCategoryAdapter).l(R.string.ticket_configure_calendar_accessibility_date_format).k(false).o(false).f(new m80.a(context)).f(new PriceSelectedCellItemDecoration(context)).q(new com.disney.wdpro.support.calendar.configurations.h() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.CalendarDelegateAdapter.2
            public RecyclerView.n getMonthCellRecyclerItemAnimator() {
                return new PriceSelectedScaleItemAnimator(context);
            }
        }).n(this.priceMonthCellViewAdapter).p(this.priceMonthCellViewAdapter);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance(this.time.F());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat2.setTimeZone(this.time.F());
        try {
            if (CalendarUtils.trimTime(simpleDateFormat.parse(simpleDateFormat.format(calendar.getTime())), TimeZone.getDefault()).after(CalendarUtils.trimTime(simpleDateFormat2.parse(simpleDateFormat2.format(calendar2.getTime())), this.time.F()))) {
                aVarP.e(this.time.F());
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return aVarP.g();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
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
        Context context = ((RecyclerView.g0) calendarViewHolder).itemView.getContext();
        final DisneyCalendarView disneyCalendarView = calendarViewHolder.calendar;
        disneyCalendarView.setVisibility(0);
        disneyCalendarView.setOnMonthChangedListener(new DisneyCalendarView.g() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.b
            public final void onChangedMonth(Calendar calendar) {
                this.a.lambda$onCreateViewHolder$0(disneyCalendarView, calendar);
            }
        });
        disneyCalendarView.configure(setupConfiguration(context));
        CalendarHeaderDateHelper.applyMonthYearHeader(disneyCalendarView, this.startDate, this.remoteConfiguration, this.appVersionUtils);
        disneyCalendarView.setOnDateSelectedListener(new DisneyCalendarView.e() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.CalendarDelegateAdapter.1
            public boolean onDateSelected(Calendar calendar, n80.c cVar) {
                CalendarDelegateAdapter.this.calendarDelegateListener.onCalendarDateSelected(calendar);
                if (CalendarDelegateAdapter.this.currentPriceCellMap == null) {
                    return true;
                }
                CalendarDelegateAdapter.this.currentPriceCellMap.setSelectedDate(calendar);
                return true;
            }

            public void onNonSelectableDateTapped() {
            }

            public void onSelectionCleared() {
            }
        });
        this.calendarViewHolder = calendarViewHolder;
        return calendarViewHolder;
    }

    public void onBindViewHolder(CalendarViewHolder calendarViewHolder, CalendarItem calendarItem) {
        boolean z;
        if (calendarItem.isShouldSetMaxDate() && !this.maxCalendarDate.equals(calendarItem.getMaxCalendarDate()) && calendarItem.getMaxCalendarDate() != null) {
            Calendar maxCalendarDate = calendarItem.getMaxCalendarDate();
            this.maxCalendarDate = maxCalendarDate;
            this.priceCalendarCategoryAdapter.setEndDate(maxCalendarDate);
            calendarViewHolder.calendar.setEndDate(this.maxCalendarDate);
            calendarItem.setShouldSetMaxDate(false);
        }
        this.priceMonthCellViewAdapter.enable(calendarItem.isEnable());
        boolean z2 = true;
        if (this.enable != calendarItem.isEnable()) {
            this.enable = calendarItem.isEnable();
            z = true;
        } else {
            z = false;
        }
        this.priceMonthCellViewAdapter.setMonthStatus(calendarItem.getMonthInLoadingState(), calendarItem.getMonthFailedToLoad());
        if (calendarItem.isLoading()) {
            this.priceMonthCellViewAdapter.startLoading();
            z = true;
        }
        if (calendarItem.getPriceCellMap() != null && !calendarItem.getPriceCellMap().equals(this.currentPriceCellMap)) {
            z = true;
        }
        this.currentPriceCellMap = calendarItem.getPriceCellMap();
        this.priceCalendarCategoryAdapter.setPrices(calendarItem.getPriceCellMap());
        this.priceMonthCellViewAdapter.setPrices(calendarItem.getPriceCellMap());
        this.priceMonthCellViewAdapter.setIsIotaTicket(this.isIotaTicket);
        if (this.loading != calendarItem.isLoading()) {
            this.loading = calendarItem.isLoading();
            z = true;
        }
        if (calendarItem.isChangedMonth()) {
            calendarItem.setChangedMonth(false);
        } else {
            z2 = z;
        }
        if (calendarItem.isShouldSetDate() && calendarItem.isEnable() && calendarItem.getSelectedDate() != null) {
            calendarViewHolder.calendar.setSelectedDate(calendarItem.getSelectedDate());
            calendarItem.setShouldSetDate(false);
        }
        if (calendarItem.clearSelection()) {
            calendarItem.setClearSelection(false);
            calendarViewHolder.calendar.clearSelection();
        }
        if (z2) {
            this.priceMonthCellViewAdapter.notifyDataSetChanged();
        }
    }
}
