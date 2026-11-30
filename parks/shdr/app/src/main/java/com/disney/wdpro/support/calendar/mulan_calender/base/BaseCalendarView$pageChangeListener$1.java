package com.disney.wdpro.support.calendar.mulan_calender.base;

import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.calendar.mulan_calender.adapter.CalendarAdapter;
import com.disney.wdpro.support.calendar.mulan_calender.bean.DateInfo;
import com.disney.wdpro.support.calendar.mulan_calender.util.CalendarUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/disney/wdpro/support/calendar/mulan_calender/base/BaseCalendarView$pageChangeListener$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrolled", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "positionOffset", "", "positionOffsetPixels", "onPageScrollStateChanged", "state", "onPageSelected", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BaseCalendarView$pageChangeListener$1 implements ViewPager.OnPageChangeListener {
    final /* synthetic */ BaseCalendarView this$0;

    BaseCalendarView$pageChangeListener$1(BaseCalendarView baseCalendarView) {
        this.this$0 = baseCalendarView;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.this$0.onPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(state);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.this$0.onPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(position, positionOffset, positionOffsetPixels);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.this$0.onPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(position);
        }
        BaseMonthView baseMonthView = (BaseMonthView) this.this$0.getViewPager().findViewWithTag(CalendarUtil.INSTANCE.getMonthViewTag(position));
        if (baseMonthView != null) {
            BaseCalendarView baseCalendarView = this.this$0;
            DateInfo date = new DateInfo(0, 0, 0, 7, null).toDate(baseMonthView.getMonthDate());
            baseCalendarView.getHeaderView().updateTitle(date.getYear(), date.getMonth());
        }
        CalendarAdapter calendarAdapter = null;
        if (position == 0) {
            CalendarAdapter calendarAdapter2 = this.this$0.calendarAdapter;
            if (calendarAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("calendarAdapter");
                calendarAdapter2 = null;
            }
            if (calendarAdapter2.getMonthCount() == 1) {
                return;
            }
        }
        if (position == 0) {
            this.this$0.getHeaderView().handlePrevNext(false, true);
        }
        CalendarAdapter calendarAdapter3 = this.this$0.calendarAdapter;
        if (calendarAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendarAdapter");
            calendarAdapter3 = null;
        }
        if (position == calendarAdapter3.getMonthCount() - 1) {
            this.this$0.getHeaderView().handlePrevNext(true, false);
        }
        if (position != 0) {
            CalendarAdapter calendarAdapter4 = this.this$0.calendarAdapter;
            if (calendarAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("calendarAdapter");
            } else {
                calendarAdapter = calendarAdapter4;
            }
            if (position != calendarAdapter.getMonthCount() - 1) {
                this.this$0.getHeaderView().handlePrevNext(true, true);
            }
        }
    }
}
