package com.disney.wdpro.support.calendar.mulan_calender.view;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.calendar.mulan_calender.base.BaseCalendarView;
import com.disney.wdpro.support.calendar.mulan_calender.base.BaseMonthView;
import com.disney.wdpro.support.calendar.mulan_calender.bean.DateInfo;
import com.disney.wdpro.support.calendar.mulan_calender.bean.ViewAttrs;
import com.disney.wdpro.support.calendar.mulan_calender.listener.OnDateSelectedListener;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0019\u001a\u00020\n2\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u0016j\u0002`\u0017¢\u0006\u0004\b\u0019\u0010\u001aR0\u0010\u0018\u001a\u001c\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n\u0018\u00010\u0016j\u0004\u0018\u0001`\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/view/CalendarView;", "Lcom/disney/wdpro/support/calendar/mulan_calender/base/BaseCalendarView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;", ParkHoursFragment.KEY_SELECTED_DATE, "", "setSelectedDate", "(Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;)V", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "Ljava/util/Calendar;", "currentMonth", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;", "viewAttrs", "Lcom/disney/wdpro/support/calendar/mulan_calender/base/BaseMonthView;", "createMonthView", "(ILjava/util/Calendar;Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;)Lcom/disney/wdpro/support/calendar/mulan_calender/base/BaseMonthView;", "Lkotlin/Function2;", "Lcom/disney/wdpro/support/calendar/mulan_calender/view/OnSingleDateSelectedListener;", "listener", "setOnSingleDateSelectedListener", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarView extends BaseCalendarView {
    private Function2 listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    @Override // com.disney.wdpro.support.calendar.mulan_calender.base.BaseCalendarView
    protected BaseMonthView createMonthView(int position, Calendar currentMonth, ViewAttrs viewAttrs) {
        Intrinsics.checkNotNullParameter(currentMonth, "currentMonth");
        Intrinsics.checkNotNullParameter(viewAttrs, "viewAttrs");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MonthView monthView = new MonthView(context, currentMonth, position, viewAttrs);
        DateInfo dateInfo = new DateInfo(0, 0, 0, 7, null);
        Calendar selectedDate = getSelectedDate();
        Intrinsics.checkNotNullExpressionValue(selectedDate, "<get-selectedDate>(...)");
        monthView.setSelectedDate(dateInfo.toDate(selectedDate));
        monthView.setOnDateSelectedListener$disney_support_lib_release(new OnDateSelectedListener() { // from class: com.disney.wdpro.support.calendar.mulan_calender.view.CalendarView.createMonthView.1
            @Override // com.disney.wdpro.support.calendar.mulan_calender.listener.OnDateSelectedListener
            public void onDateSelected(DateInfo dateInfo2, int monthPosition) {
                Intrinsics.checkNotNullParameter(dateInfo2, "dateInfo");
                CalendarView.this.updateDateSelected(dateInfo2, monthPosition);
                Function2 function2 = CalendarView.this.listener;
                if (function2 != null) {
                    function2.invoke(CalendarView.this, dateInfo2);
                }
            }
        });
        return monthView;
    }

    public final void setOnSingleDateSelectedListener(Function2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setSelectedDate(DateInfo selectedDate) {
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        BaseCalendarView.setDateRange$default(this, 0L, 0L, selectedDate.timeInMillis(), 3, null);
    }
}
