package com.disney.wdpro.support.calendar.mulan_calender.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.calendar.mulan_calender.base.BaseMonthView;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0010H\u0016J\u0016\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u0010H\u0016J\b\u0010 \u001a\u00020\u0006H\u0016J\u0010\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/adapter/CalendarAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "minDate", "Ljava/util/Calendar;", "createBlock", "Lkotlin/Function2;", "", "Lcom/disney/wdpro/support/calendar/mulan_calender/base/BaseMonthView;", "<init>", "(Ljava/util/Calendar;Lkotlin/jvm/functions/Function2;)V", "monthCount", "getMonthCount", "()I", "setMonthCount", "(I)V", "instantiateItem", "", "container", "Landroid/view/ViewGroup;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "destroyItem", "", "anyObj", "setRange", "min", "max", "getMonthFromPosition", "getYearFromPosition", "isViewFromObject", "", "view", "Landroid/view/View;", "getCount", "getItemPosition", MapBundleKey.MapObjKey.OBJ_SL_OBJ, "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarAdapter extends PagerAdapter {
    private final Function2 createBlock;
    private final Calendar minDate;
    private int monthCount;

    public CalendarAdapter(Calendar minDate, Function2 createBlock) {
        Intrinsics.checkNotNullParameter(minDate, "minDate");
        Intrinsics.checkNotNullParameter(createBlock, "createBlock");
        this.minDate = minDate;
        this.createBlock = createBlock;
    }

    private final int getMonthFromPosition(int position) {
        return (position + this.minDate.get(2)) % 12;
    }

    private final int getYearFromPosition(int position) {
        return ((position + this.minDate.get(2)) / 12) + this.minDate.get(1);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object anyObj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(anyObj, "anyObj");
        container.removeView((View) anyObj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* JADX INFO: renamed from: getCount, reason: from getter */
    public int getMonthCount() {
        return this.monthCount;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return -2;
    }

    public final int getMonthCount() {
        return this.monthCount;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        Intrinsics.checkNotNullParameter(container, "container");
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, getYearFromPosition(position));
        calendar.set(2, getMonthFromPosition(position));
        calendar.set(5, 1);
        Function2 function2 = this.createBlock;
        Integer numValueOf = Integer.valueOf(position);
        Intrinsics.checkNotNull(calendar);
        BaseMonthView baseMonthView = (BaseMonthView) function2.invoke(numValueOf, calendar);
        container.addView(baseMonthView);
        return baseMonthView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object anyObj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(anyObj, "anyObj");
        return view == anyObj;
    }

    public final void setMonthCount(int i) {
        this.monthCount = i;
    }

    public final void setRange(Calendar min, Calendar max) {
        Intrinsics.checkNotNullParameter(min, "min");
        Intrinsics.checkNotNullParameter(max, "max");
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTimeInMillis(min.getTimeInMillis());
        calendar2.setTimeInMillis(max.getTimeInMillis());
        this.monthCount = (calendar2.get(2) - calendar.get(2)) + ((calendar2.get(1) - calendar.get(1)) * 12) + 1;
        notifyDataSetChanged();
    }
}
