package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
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
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 62\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003786B9\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001e\u001a\u00020\u001d2\n\u0010\u001b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010*\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001c\u00104\u001a\b\u0018\u00010\u0002R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(¨\u00069"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KCalendarDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KCalendarDelegateAdapter$KCalendarViewHolder;", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarItem;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KCalendarDelegateAdapter$KCalendarDelegateListener;", "calendarDelegateListener", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "", "accessibilityPricePerDayText", "", "isFromPricing", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KCalendarDelegateAdapter$KCalendarDelegateListener;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Ljava/lang/String;Z)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/support/calendar/configurations/i;", "setupConfiguration", "(Landroid/content/Context;)Lcom/disney/wdpro/support/calendar/configurations/i;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ticketcommerce/ui/adapters/KCalendarDelegateAdapter$KCalendarViewHolder;", "holder", "calendarItem", "", "onBindViewHolder", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KCalendarDelegateAdapter$KCalendarViewHolder;Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarItem;)V", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KCalendarDelegateAdapter$KCalendarDelegateListener;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Ljava/util/Calendar;", "startDate", "Ljava/util/Calendar;", "enable", "Z", CouchbaseResourceConstants.LOADING, "maxCalendarDate", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/SalesPriceMonthCellViewAdapter;", "priceMonthCellViewAdapter", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/SalesPriceMonthCellViewAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/PriceCalendarCategoryAdapter;", "priceCalendarCategoryAdapter", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/PriceCalendarCategoryAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/model/PriceCellMap;", "currentPriceCellMap", "Lcom/disney/wdpro/ticketcommerce/ui/model/PriceCellMap;", "calendarViewHolder", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KCalendarDelegateAdapter$KCalendarViewHolder;", "Companion", "KCalendarViewHolder", "KCalendarDelegateListener", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KCalendarDelegateAdapter implements com.disney.wdpro.commons.adapter.c<KCalendarViewHolder, CalendarItem> {
    private static final int NO_DELAY = 0;
    private static final int SELECTION_DELAY = 200;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final KCalendarDelegateListener calendarDelegateListener;

    @Nullable
    private KCalendarViewHolder calendarViewHolder;

    @Nullable
    private PriceCellMap currentPriceCellMap;
    private boolean enable;
    private final boolean isFromPricing;
    private boolean loading;

    @NotNull
    private Calendar maxCalendarDate;

    @NotNull
    private final PriceCalendarCategoryAdapter priceCalendarCategoryAdapter;

    @NotNull
    private final SalesPriceMonthCellViewAdapter priceMonthCellViewAdapter;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private Calendar startDate;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KCalendarDelegateAdapter$KCalendarDelegateListener;", "", "onCalendarDateSelected", "", "date", "Ljava/util/Calendar;", "onChangedMonth", "calendar", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface KCalendarDelegateListener {
        void onCalendarDateSelected(@NotNull Calendar date);

        void onChangedMonth(@NotNull Calendar calendar);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KCalendarDelegateAdapter$KCalendarViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KCalendarDelegateAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/support/calendar/DisneyCalendarView;", "calendar", "Lcom/disney/wdpro/support/calendar/DisneyCalendarView;", "getCalendar", "()Lcom/disney/wdpro/support/calendar/DisneyCalendarView;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class KCalendarViewHolder extends RecyclerView.g0 {

        @NotNull
        private final DisneyCalendarView calendar;
        final /* synthetic */ KCalendarDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KCalendarViewHolder(@NotNull KCalendarDelegateAdapter kCalendarDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.calendar_row_layout, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "itemView");
            this.this$0 = kCalendarDelegateAdapter;
            DisneyCalendarView disneyCalendarView = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNull(disneyCalendarView, "null cannot be cast to non-null type com.disney.wdpro.support.calendar.DisneyCalendarView");
            DisneyCalendarView disneyCalendarView2 = disneyCalendarView;
            this.calendar = disneyCalendarView2;
            ViewGroup.LayoutParams layoutParams = ((LinearLayout) disneyCalendarView2.findViewById(R.id.calendar_header)).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.calendar_header_bottom));
            r0.o0(disneyCalendarView2.findViewById(R.id.calendar_month_year_header), true);
        }

        @NotNull
        public final DisneyCalendarView getCalendar() {
            return this.calendar;
        }
    }

    public KCalendarDelegateAdapter(@NotNull KCalendarDelegateListener kCalendarDelegateListener, @NotNull x xVar, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @Nullable String str, boolean z) {
        Intrinsics.checkNotNullParameter(kCalendarDelegateListener, "calendarDelegateListener");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.calendarDelegateListener = kCalendarDelegateListener;
        this.time = xVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.enable = true;
        Calendar nowTrimedCalendar = CalendarUtils.getNowTrimedCalendar(xVar);
        Intrinsics.checkNotNullExpressionValue(nowTrimedCalendar, "getNowTrimedCalendar(...)");
        this.startDate = nowTrimedCalendar;
        Calendar defaultMaxCalendarDate = CalendarUtils.getDefaultMaxCalendarDate(CalendarUtils.getNowTrimedCalendar(xVar));
        Intrinsics.checkNotNullExpressionValue(defaultMaxCalendarDate, "getDefaultMaxCalendarDate(...)");
        this.maxCalendarDate = defaultMaxCalendarDate;
        this.priceMonthCellViewAdapter = new SalesPriceMonthCellViewAdapter(str, new SimpleDateFormat(CalendarUtils.MONTH_PATTERN));
        this.priceCalendarCategoryAdapter = new PriceCalendarCategoryAdapter(this.startDate, this.maxCalendarDate);
        this.isFromPricing = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateViewHolder$lambda$0(DisneyCalendarView disneyCalendarView, KCalendarDelegateAdapter kCalendarDelegateAdapter, Calendar calendar) {
        CalendarHeaderDateHelper.applyMonthYearHeader(disneyCalendarView, calendar, kCalendarDelegateAdapter.remoteConfiguration, kCalendarDelegateAdapter.appVersionUtils);
        KCalendarDelegateListener kCalendarDelegateListener = kCalendarDelegateAdapter.calendarDelegateListener;
        Intrinsics.checkNotNull(calendar);
        kCalendarDelegateListener.onChangedMonth(calendar);
    }

    private final com.disney.wdpro.support.calendar.configurations.i setupConfiguration(final Context context) {
        com.disney.wdpro.support.calendar.configurations.i.a aVarP = new com.disney.wdpro.support.calendar.configurations.i.a().d(this.startDate).b(this.maxCalendarDate).s(R.style.CalendarDateText).r(R.style.CalendarDateDisabledText).t(R.style.CalendarDateSelectedText).m(this.priceCalendarCategoryAdapter).l(R.string.ticket_configure_calendar_accessibility_date_format).k(false).o(false).f(new m80.a(context)).f(new PriceSelectedCellItemDecoration(context)).q(new com.disney.wdpro.support.calendar.configurations.h() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.n
            public final RecyclerView.n getMonthCellRecyclerItemAnimator() {
                return KCalendarDelegateAdapter.setupConfiguration$lambda$0(context);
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
        com.disney.wdpro.support.calendar.configurations.i iVarG = aVarP.g();
        Intrinsics.checkNotNullExpressionValue(iVarG, "build(...)");
        return iVarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecyclerView.n setupConfiguration$lambda$0(Context context) {
        return new PriceSelectedScaleItemAnimator(context);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public KCalendarViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        KCalendarViewHolder kCalendarViewHolder = new KCalendarViewHolder(this, parent);
        KCalendarViewHolder kCalendarViewHolder2 = this.calendarViewHolder;
        if (kCalendarViewHolder2 != null) {
            Intrinsics.checkNotNull(kCalendarViewHolder2);
            if (kCalendarViewHolder2.isRecyclable()) {
                KCalendarViewHolder kCalendarViewHolder3 = this.calendarViewHolder;
                Intrinsics.checkNotNull(kCalendarViewHolder3, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.ui.adapters.KCalendarDelegateAdapter.KCalendarViewHolder");
                if (((RecyclerView.g0) kCalendarViewHolder3).itemView.getParent() != null) {
                    ViewParent parent2 = ((RecyclerView.g0) kCalendarViewHolder3).itemView.getParent();
                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) parent2).removeView(((RecyclerView.g0) kCalendarViewHolder3).itemView);
                }
                return kCalendarViewHolder3;
            }
        }
        Context context = ((RecyclerView.g0) kCalendarViewHolder).itemView.getContext();
        final DisneyCalendarView calendar = kCalendarViewHolder.getCalendar();
        calendar.setVisibility(0);
        calendar.setOnMonthChangedListener(new DisneyCalendarView.g() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.o
            public final void onChangedMonth(Calendar calendar2) {
                KCalendarDelegateAdapter.onCreateViewHolder$lambda$0(calendar, this, calendar2);
            }
        });
        Intrinsics.checkNotNull(context);
        calendar.configure(setupConfiguration(context));
        CalendarHeaderDateHelper.applyMonthYearHeader(calendar, this.startDate, this.remoteConfiguration, this.appVersionUtils);
        calendar.setOnDateSelectedListener(new DisneyCalendarView.e() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.KCalendarDelegateAdapter.onCreateViewHolder.2
            public boolean onDateSelected(Calendar calendar2, n80.c calendarCategoryInformation) {
                Intrinsics.checkNotNullParameter(calendar2, "calendar");
                KCalendarDelegateAdapter.this.calendarDelegateListener.onCalendarDateSelected(calendar2);
                if (KCalendarDelegateAdapter.this.currentPriceCellMap == null) {
                    return true;
                }
                PriceCellMap priceCellMap = KCalendarDelegateAdapter.this.currentPriceCellMap;
                Intrinsics.checkNotNull(priceCellMap);
                priceCellMap.setSelectedDate(calendar2);
                return true;
            }

            public void onNonSelectableDateTapped() {
            }

            public void onSelectionCleared() {
            }
        });
        this.calendarViewHolder = kCalendarViewHolder;
        return kCalendarViewHolder;
    }

    public void onBindViewHolder(@NotNull KCalendarViewHolder holder, @NotNull CalendarItem calendarItem) {
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(calendarItem, "calendarItem");
        if (calendarItem.isShouldSetMaxDate() && !Intrinsics.areEqual(this.maxCalendarDate, calendarItem.getMaxCalendarDate()) && calendarItem.getMaxCalendarDate() != null) {
            Calendar maxCalendarDate = calendarItem.getMaxCalendarDate();
            Intrinsics.checkNotNullExpressionValue(maxCalendarDate, "getMaxCalendarDate(...)");
            this.maxCalendarDate = maxCalendarDate;
            this.priceCalendarCategoryAdapter.setEndDate(maxCalendarDate);
            holder.getCalendar().setEndDate(this.maxCalendarDate);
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
        if (calendarItem.getPriceCellMap() != null && !Intrinsics.areEqual(calendarItem.getPriceCellMap(), this.currentPriceCellMap)) {
            z = true;
        }
        this.currentPriceCellMap = calendarItem.getPriceCellMap();
        this.priceCalendarCategoryAdapter.setPrices(calendarItem.getPriceCellMap());
        this.priceMonthCellViewAdapter.setPrices(calendarItem.getPriceCellMap());
        this.priceMonthCellViewAdapter.setIsIotaTicket(this.isFromPricing);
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
            holder.getCalendar().setSelectedDate(calendarItem.getSelectedDate());
            calendarItem.setShouldSetDate(false);
        }
        if (calendarItem.clearSelection()) {
            calendarItem.setClearSelection(false);
            holder.getCalendar().clearSelection();
        }
        Calendar canUseStartDate = calendarItem.getCanUseStartDate();
        if (canUseStartDate != null && !Intrinsics.areEqual(this.startDate, canUseStartDate)) {
            this.startDate = canUseStartDate;
            DisneyCalendarView calendar = holder.getCalendar();
            Context context = ((RecyclerView.g0) holder).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            calendar.configure(setupConfiguration(context));
            CalendarHeaderDateHelper.applyMonthYearHeader(holder.getCalendar(), this.startDate, this.remoteConfiguration, this.appVersionUtils);
        }
        if (z2) {
            this.priceMonthCellViewAdapter.notifyDataSetChanged();
        }
    }
}
