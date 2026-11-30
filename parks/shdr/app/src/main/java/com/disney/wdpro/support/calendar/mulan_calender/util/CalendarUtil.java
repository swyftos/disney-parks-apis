package com.disney.wdpro.support.calendar.mulan_calender.util;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.mulan_calender.bean.ViewAttrs;
import com.disney.wdpro.support.calendar.mulan_calender.view.HeaderView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/util/CalendarUtil;", "", "<init>", "()V", "dp2px", "", "context", "Landroid/content/Context;", "px", "createViewAttrs", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;", "attrs", "Landroid/util/AttributeSet;", "setViewAttr", "", "viewAttrs", "typedArray", "Landroid/content/res/TypedArray;", "createHeaderView", "Lcom/disney/wdpro/support/calendar/mulan_calender/view/HeaderView;", "getMonthViewTag", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarUtil {
    public static final CalendarUtil INSTANCE = new CalendarUtil();

    private CalendarUtil() {
    }

    private final void setViewAttr(Context context, ViewAttrs viewAttrs, TypedArray typedArray) {
        viewAttrs.setWeekTitleColor(typedArray.getColor(R.styleable.CalendarView_week_title_color, Color.parseColor("#494B67")));
        viewAttrs.setDefaultColor(typedArray.getColor(R.styleable.CalendarView_default_color, Color.parseColor("#494B67")));
        viewAttrs.setDefaultDimColor(typedArray.getColor(R.styleable.CalendarView_default_dim_color, Color.parseColor("#D3D3D3")));
        viewAttrs.setWeekendColor(typedArray.getColor(R.styleable.CalendarView_weekend_color, Color.parseColor("#494B67")));
        viewAttrs.setSelectedBgColor(typedArray.getColor(R.styleable.CalendarView_selected_bg_color, Color.parseColor("#0037A6")));
        viewAttrs.setSelectedDayColor(typedArray.getColor(R.styleable.CalendarView_selected_day_color, Color.parseColor("#FFFFFF")));
        viewAttrs.setSelectedDayDimColor(typedArray.getColor(R.styleable.CalendarView_selected_day_dim_color, Color.parseColor("#FFFFFF")));
        viewAttrs.setDayFontSize(typedArray.getDimension(R.styleable.CalendarView_day_font_size, dp2px(context, 16.0f)));
        viewAttrs.setWeekTitleFontSize(typedArray.getDimension(R.styleable.CalendarView_week_title_font_size, dp2px(context, 16.0f)));
        viewAttrs.setWeekTitleLabel(typedArray.getString(R.styleable.CalendarView_week_title_label));
        viewAttrs.setFirstDayOfWeek(typedArray.getInt(R.styleable.CalendarView_first_day_of_week, 1));
    }

    public final HeaderView createHeaderView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new HeaderView(context);
    }

    public final ViewAttrs createViewAttrs(Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        ViewAttrs viewAttrs = new ViewAttrs();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.CalendarView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setViewAttr(context, viewAttrs, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return viewAttrs;
    }

    public final float dp2px(Context context, float px) {
        Intrinsics.checkNotNullParameter(context, "context");
        return TypedValue.applyDimension(1, px, context.getResources().getDisplayMetrics());
    }

    public final String getMonthViewTag(int position) {
        return "month_view_" + position;
    }
}
