package com.disney.wdpro.support.calendar.mulan_calender.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.mulan_calender.base.BaseMonthView;
import com.disney.wdpro.support.calendar.mulan_calender.bean.DateInfo;
import com.disney.wdpro.support.calendar.mulan_calender.bean.DateItem;
import com.disney.wdpro.support.calendar.mulan_calender.bean.ViewAttrs;
import com.disney.wdpro.support.calendar.mulan_calender.constant.CalenderConst;
import com.disney.wdpro.support.calendar.mulan_calender.listener.OnDateSelectedListener;
import com.disney.wdpro.support.calendar.mulan_calender.util.CalendarUtil;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0015\u001a\u00020\u0016H\u0014J\u001a\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\rH\u0014J$\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0012\u0010\u001c\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u001c\u0010\u001c\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0018\u0010\u001e\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0007H\u0014J\u0018\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0010H\u0016R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/view/MonthView;", "Lcom/disney/wdpro/support/calendar/mulan_calender/base/BaseMonthView;", "context", "Landroid/content/Context;", "monthDate", "Ljava/util/Calendar;", "positionInCalendar", "", "viewAttrs", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;", "<init>", "(Landroid/content/Context;Ljava/util/Calendar;ILcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;)V", "selectedDateItem", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateItem;", "defaultDateItem", ParkHoursFragment.KEY_SELECTED_DATE, "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;", "getSelectedDate", "()Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;", "setSelectedDate", "(Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;)V", "afterDataInit", "", "drawSelectedDay", "", "canvas", "Landroid/graphics/Canvas;", "dateItem", "drawSelectedBg", "drawDefaultBg", "onDateSelected", "monthPosition", "updateByDateSelected", "isCurrentMonth", "dateInfo", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MonthView extends BaseMonthView {
    private DateItem defaultDateItem;
    private DateInfo selectedDate;
    private DateItem selectedDateItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonthView(Context context, Calendar monthDate, int i, ViewAttrs viewAttrs) {
        super(context, monthDate, i, viewAttrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(monthDate, "monthDate");
        Intrinsics.checkNotNullParameter(viewAttrs, "viewAttrs");
    }

    public /* synthetic */ MonthView(Context context, Calendar calendar, int i, ViewAttrs viewAttrs, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, calendar, (i2 & 4) != 0 ? 0 : i, viewAttrs);
    }

    private final void drawSelectedBg(Canvas canvas, DateItem selectedDateItem) {
        super.drawSelectedBg(canvas);
        if (selectedDateItem == null || selectedDateItem.getDate().getType() != DateInfo.DateType.CURRENT) {
            return;
        }
        getSelectedPaint().setColor(getContext().getColor(R.color.shdr_mulan_activate_blue));
        if (canvas != null) {
            canvas.drawRoundRect(selectedDateItem.getCellBounds(), 20.0f, 20.0f, getSelectedPaint());
        }
    }

    private final boolean drawSelectedDay(Canvas canvas, DateItem dateItem, DateItem selectedDateItem) {
        if (selectedDateItem == null || selectedDateItem.getDate().getType() != DateInfo.DateType.CURRENT || selectedDateItem != dateItem) {
            return false;
        }
        getSelectedPaint().setColor(getViewAttrs().getSelectedDayColor());
        drawDayText(canvas, dateItem, getSelectedPaint());
        return true;
    }

    @Override // com.disney.wdpro.support.calendar.mulan_calender.base.BaseMonthView
    protected void afterDataInit() {
        super.afterDataInit();
        String string = SharedPreferenceUtility.getString(getContext(), CalenderConst.SERVICE_TODAY_DATE, "");
        for (DateItem dateItem : getDateItemList()) {
            if (Intrinsics.areEqual(dateItem.getDate(), this.selectedDate)) {
                this.selectedDateItem = dateItem;
            }
            if (!TextUtils.isEmpty(string) && Intrinsics.areEqual(dateItem.getDate().format(), string)) {
                this.defaultDateItem = dateItem;
            }
        }
    }

    @Override // com.disney.wdpro.support.calendar.mulan_calender.base.BaseMonthView
    protected void drawDefaultBg(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.drawDefaultBg(canvas);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        CalendarUtil calendarUtil = CalendarUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        paint.setStrokeWidth(calendarUtil.dp2px(context, 1.0f));
        paint.setColor(getContext().getColor(R.color.shdr_mulan_activate_blue));
        DateItem dateItem = this.defaultDateItem;
        if (dateItem == null || dateItem.getDate().getType() != DateInfo.DateType.CURRENT) {
            return;
        }
        DateItem dateItem2 = this.defaultDateItem;
        Intrinsics.checkNotNull(dateItem2);
        canvas.drawRoundRect(dateItem2.getCellBounds(), 20.0f, 20.0f, paint);
    }

    @Override // com.disney.wdpro.support.calendar.mulan_calender.base.BaseMonthView
    protected void drawSelectedBg(Canvas canvas) {
        super.drawSelectedBg(canvas);
        drawSelectedBg(canvas, this.selectedDateItem);
    }

    @Override // com.disney.wdpro.support.calendar.mulan_calender.base.BaseMonthView
    protected boolean drawSelectedDay(Canvas canvas, DateItem dateItem) {
        Intrinsics.checkNotNullParameter(dateItem, "dateItem");
        super.drawSelectedDay(canvas, dateItem);
        return drawSelectedDay(canvas, dateItem, this.selectedDateItem);
    }

    public final DateInfo getSelectedDate() {
        return this.selectedDate;
    }

    @Override // com.disney.wdpro.support.calendar.mulan_calender.base.BaseMonthView
    protected void onDateSelected(DateItem selectedDateItem, int monthPosition) {
        OnDateSelectedListener onDateSelectedListener;
        Intrinsics.checkNotNullParameter(selectedDateItem, "selectedDateItem");
        super.onDateSelected(selectedDateItem, monthPosition);
        if (selectedDateItem.getDate().getType() == DateInfo.DateType.CURRENT && (onDateSelectedListener = getOnDateSelectedListener()) != null) {
            onDateSelectedListener.onDateSelected(selectedDateItem.getDate(), monthPosition);
        }
    }

    public final void setSelectedDate(DateInfo dateInfo) {
        this.selectedDate = dateInfo;
    }

    @Override // com.disney.wdpro.support.calendar.mulan_calender.base.BaseMonthView
    public void updateByDateSelected(boolean isCurrentMonth, DateInfo dateInfo) {
        Intrinsics.checkNotNullParameter(dateInfo, "dateInfo");
        super.updateByDateSelected(isCurrentMonth, dateInfo);
        if (!isCurrentMonth) {
            this.selectedDate = null;
            this.selectedDateItem = null;
            return;
        }
        this.selectedDate = null;
        this.selectedDateItem = null;
        for (DateItem dateItem : getDateItemList()) {
            if (Intrinsics.areEqual(dateItem.getDate(), dateInfo)) {
                this.selectedDate = dateInfo;
                this.selectedDateItem = dateItem;
                return;
            }
        }
    }
}
