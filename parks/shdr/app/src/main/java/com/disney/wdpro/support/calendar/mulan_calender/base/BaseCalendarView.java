package com.disney.wdpro.support.calendar.mulan_calender.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.mulan_calender.adapter.CalendarAdapter;
import com.disney.wdpro.support.calendar.mulan_calender.bean.ClickableType;
import com.disney.wdpro.support.calendar.mulan_calender.bean.DateInfo;
import com.disney.wdpro.support.calendar.mulan_calender.bean.ViewAttrs;
import com.disney.wdpro.support.calendar.mulan_calender.util.CalendarUtil;
import com.disney.wdpro.support.calendar.mulan_calender.view.HeaderView;
import com.disney.wdpro.support.calendar.mulan_calender.view.WeekTitleView;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0002;>\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010@\u001a\u00020A2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010B\u001a\u00020AH\u0002J\b\u0010C\u001a\u00020AH\u0002J\b\u0010D\u001a\u00020AH\u0002J\b\u0010E\u001a\u00020AH\u0002J&\u0010F\u001a\u00020A2\b\b\u0002\u0010G\u001a\u00020H2\b\b\u0002\u0010I\u001a\u00020H2\b\b\u0002\u0010J\u001a\u00020HH\u0007J\u000e\u0010K\u001a\u00020A2\u0006\u0010L\u001a\u00020*J\b\u0010M\u001a\u00020AH\u0002J\u0010\u0010N\u001a\u00020A2\u0006\u0010O\u001a\u00020HH\u0002J\u0010\u0010P\u001a\u00020*2\u0006\u0010O\u001a\u00020HH\u0002J \u0010Q\u001a\u00020*2\u0006\u0010R\u001a\u00020*2\u0006\u0010S\u001a\u00020*2\u0006\u0010T\u001a\u00020*H\u0002J\u0010\u0010U\u001a\u00020\t2\u0006\u0010O\u001a\u00020HH\u0002J\u0018\u0010V\u001a\u00020*2\u0006\u0010W\u001a\u00020\t2\u0006\u0010X\u001a\u00020\tH\u0002J\u0018\u0010Y\u001a\u00020A2\u0006\u0010Z\u001a\u00020/2\u0006\u0010[\u001a\u00020*H\u0004J\u0018\u0010\\\u001a\u00020A2\u0006\u0010[\u001a\u00020*2\u0006\u0010]\u001a\u00020/H\u0014J\b\u0010^\u001a\u00020AH\u0002J \u0010_\u001a\u00020`2\u0006\u0010L\u001a\u00020*2\u0006\u0010a\u001a\u00020\t2\u0006\u0010#\u001a\u00020$H$J\u000e\u0010b\u001a\u00020A2\u0006\u0010c\u001a\u000209J\u0018\u0010d\u001a\u00020A2\u0006\u0010e\u001a\u00020*2\u0006\u0010f\u001a\u00020*H\u0014R$\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0084\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0018\u0010\u0011\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0018X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R4\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R4\u00105\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00102\"\u0004\b7\u00104R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0004\n\u0002\u0010<R\u0010\u0010=\u001a\u00020>X\u0082\u000e¢\u0006\u0004\n\u0002\u0010?¨\u0006g"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/base/BaseCalendarView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", ParkHoursFragment.KEY_SELECTED_DATE, "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "getSelectedDate", "()Ljava/util/Calendar;", "setSelectedDate", "(Ljava/util/Calendar;)V", "Ljava/util/Calendar;", "minDate", "maxDate", "tempCalendar", "calendarAdapter", "Lcom/disney/wdpro/support/calendar/mulan_calender/adapter/CalendarAdapter;", "weekTitleView", "Lcom/disney/wdpro/support/calendar/mulan_calender/view/WeekTitleView;", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "getViewPager", "()Landroidx/viewpager/widget/ViewPager;", "setViewPager", "(Landroidx/viewpager/widget/ViewPager;)V", "headerView", "Lcom/disney/wdpro/support/calendar/mulan_calender/view/HeaderView;", "getHeaderView", "()Lcom/disney/wdpro/support/calendar/mulan_calender/view/HeaderView;", "setHeaderView", "(Lcom/disney/wdpro/support/calendar/mulan_calender/view/HeaderView;)V", "viewAttrs", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;", "getViewAttrs", "()Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;", "setViewAttrs", "(Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;)V", UIProperty.padding, "", "clickableType", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ClickableType;", UIProperty.action_value, "", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;", "clickableDateList", "getClickableDateList", "()Ljava/util/List;", "setClickableDateList", "(Ljava/util/List;)V", "unClickableDateList", "getUnClickableDateList", "setUnClickableDateList", "onPageChangeListener", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "pageChangeListener", "com/disney/wdpro/support/calendar/mulan_calender/base/BaseCalendarView$pageChangeListener$1", "Lcom/disney/wdpro/support/calendar/mulan_calender/base/BaseCalendarView$pageChangeListener$1;", "headerViewListener", "com/disney/wdpro/support/calendar/mulan_calender/base/BaseCalendarView$headerViewListener$1", "Lcom/disney/wdpro/support/calendar/mulan_calender/base/BaseCalendarView$headerViewListener$1;", "initViewAttrs", "", "initViewPager", "initHeaderView", "initWeekView", "initDate", "setDateRange", "startTimeInMillis", "", "endTimeInMillis", "selectedTimeInMillis", "setPageSelected", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "onRangeChanged", "setDate", "timeInMillis", "getPositionFromDay", "constrain", "amount", "low", "high", "getTempCalendarForTime", "getDiffMonths", "start", "end", "updateDateSelected", "dateInfo", "monthPosition", "updateSelected", RtspHeaders.DATE, "checkClickableDateList", "createMonthView", "Lcom/disney/wdpro/support/calendar/mulan_calender/base/BaseMonthView;", "currentMonth", "setOnPageChangeListener", "listener", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseCalendarView extends LinearLayout {
    private CalendarAdapter calendarAdapter;
    private List<DateInfo> clickableDateList;
    private ClickableType clickableType;
    protected HeaderView headerView;
    private BaseCalendarView$headerViewListener$1 headerViewListener;
    private final Calendar maxDate;
    private final Calendar minDate;
    private ViewPager.OnPageChangeListener onPageChangeListener;
    private int padding;
    private BaseCalendarView$pageChangeListener$1 pageChangeListener;
    private Calendar selectedDate;
    private final Calendar tempCalendar;
    private List<DateInfo> unClickableDateList;
    protected ViewAttrs viewAttrs;
    protected ViewPager viewPager;
    private WeekTitleView weekTitleView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.disney.wdpro.support.calendar.mulan_calender.base.BaseCalendarView$headerViewListener$1] */
    public BaseCalendarView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.selectedDate = Calendar.getInstance();
        this.minDate = Calendar.getInstance();
        this.maxDate = Calendar.getInstance();
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        this.tempCalendar = calendar;
        this.clickableType = ClickableType.NORMAL;
        this.pageChangeListener = new BaseCalendarView$pageChangeListener$1(this);
        this.headerViewListener = new HeaderView.HeaderViewListener() { // from class: com.disney.wdpro.support.calendar.mulan_calender.base.BaseCalendarView$headerViewListener$1
            @Override // com.disney.wdpro.support.calendar.mulan_calender.view.HeaderView.HeaderViewListener
            public void nextMonth() {
                this.this$0.getViewPager().setCurrentItem(this.this$0.getViewPager().getCurrentItem() + 1, true);
            }

            @Override // com.disney.wdpro.support.calendar.mulan_calender.view.HeaderView.HeaderViewListener
            public void prevMonth() {
                this.this$0.getViewPager().setCurrentItem(this.this$0.getViewPager().getCurrentItem() - 1, true);
            }
        };
        setOrientation(1);
        initViewAttrs(attrs);
        initHeaderView();
        initViewPager();
        initWeekView();
        initDate();
        addView(getViewPager());
    }

    private final void checkClickableDateList() {
        if (this.clickableDateList != null && this.unClickableDateList != null) {
            throw new IllegalArgumentException("can not set【clickableDateList】&【unClickableDateList】at the same time！");
        }
    }

    private final int constrain(int amount, int low, int high) {
        if (amount < low) {
            return low;
        }
        return amount > high ? high : amount;
    }

    private final int getDiffMonths(Calendar start, Calendar end) {
        return (end.get(2) - start.get(2)) + ((end.get(1) - start.get(1)) * 12);
    }

    private final int getPositionFromDay(long timeInMillis) {
        Calendar minDate = this.minDate;
        Intrinsics.checkNotNullExpressionValue(minDate, "minDate");
        Calendar maxDate = this.maxDate;
        Intrinsics.checkNotNullExpressionValue(maxDate, "maxDate");
        int diffMonths = getDiffMonths(minDate, maxDate);
        Calendar minDate2 = this.minDate;
        Intrinsics.checkNotNullExpressionValue(minDate2, "minDate");
        return constrain(getDiffMonths(minDate2, getTempCalendarForTime(timeInMillis)), 0, diffMonths);
    }

    private final Calendar getTempCalendarForTime(long timeInMillis) {
        this.tempCalendar.setTimeInMillis(timeInMillis);
        return this.tempCalendar;
    }

    private final void initDate() {
        Calendar calendar = Calendar.getInstance();
        this.minDate.set(1, calendar.get(1));
        this.minDate.set(2, calendar.get(2));
        this.minDate.set(5, calendar.get(5));
        setDateRange(this.minDate.getTimeInMillis(), this.maxDate.getTimeInMillis(), this.selectedDate.getTimeInMillis());
    }

    private final void initHeaderView() {
        CalendarUtil calendarUtil = CalendarUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setHeaderView(calendarUtil.createHeaderView(context));
        getHeaderView().setListener(this.headerViewListener);
        addView(getHeaderView(), 0);
    }

    private final void initViewAttrs(AttributeSet attrs) {
        CalendarUtil calendarUtil = CalendarUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setViewAttrs(calendarUtil.createViewAttrs(context, attrs));
    }

    private final void initViewPager() {
        setViewPager(new ViewPager(getContext()));
        getViewPager().setBackgroundColor(0);
        getViewPager().setOffscreenPageLimit(2);
        Calendar minDate = this.minDate;
        Intrinsics.checkNotNullExpressionValue(minDate, "minDate");
        this.calendarAdapter = new CalendarAdapter(minDate, new Function2() { // from class: com.disney.wdpro.support.calendar.mulan_calender.base.BaseCalendarView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BaseCalendarView.initViewPager$lambda$2(this.f$0, ((Integer) obj).intValue(), (Calendar) obj2);
            }
        });
        ViewPager viewPager = getViewPager();
        CalendarAdapter calendarAdapter = this.calendarAdapter;
        if (calendarAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendarAdapter");
            calendarAdapter = null;
        }
        viewPager.setAdapter(calendarAdapter);
        getViewPager().setId(R.id.view_pager);
        getViewPager().addOnPageChangeListener(this.pageChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseMonthView initViewPager$lambda$2(BaseCalendarView baseCalendarView, int i, Calendar monthDate) {
        Intrinsics.checkNotNullParameter(monthDate, "monthDate");
        BaseMonthView baseMonthViewCreateMonthView = baseCalendarView.createMonthView(i, monthDate, baseCalendarView.getViewAttrs());
        baseMonthViewCreateMonthView.setTag(CalendarUtil.INSTANCE.getMonthViewTag(i));
        baseMonthViewCreateMonthView.setMinDate(baseCalendarView.minDate);
        baseMonthViewCreateMonthView.setMaxDate(baseCalendarView.maxDate);
        baseMonthViewCreateMonthView.setUnClickableDateList(baseCalendarView.unClickableDateList);
        baseMonthViewCreateMonthView.setClickableDateList(baseCalendarView.clickableDateList);
        baseMonthViewCreateMonthView.setClickableType(baseCalendarView.clickableType);
        baseMonthViewCreateMonthView.setPadding(baseCalendarView.padding);
        return baseMonthViewCreateMonthView;
    }

    private final void initWeekView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        WeekTitleView weekTitleView = new WeekTitleView(context, getViewAttrs());
        this.weekTitleView = weekTitleView;
        weekTitleView.setPadding(this.padding);
        WeekTitleView weekTitleView2 = this.weekTitleView;
        if (weekTitleView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekTitleView");
            weekTitleView2 = null;
        }
        addView(weekTitleView2);
    }

    private final void onRangeChanged() {
        CalendarAdapter calendarAdapter = this.calendarAdapter;
        if (calendarAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calendarAdapter");
            calendarAdapter = null;
        }
        Calendar minDate = this.minDate;
        Intrinsics.checkNotNullExpressionValue(minDate, "minDate");
        Calendar maxDate = this.maxDate;
        Intrinsics.checkNotNullExpressionValue(maxDate, "maxDate");
        calendarAdapter.setRange(minDate, maxDate);
        setDate(this.selectedDate.getTimeInMillis());
    }

    private final void setDate(long timeInMillis) {
        boolean z = true;
        if (timeInMillis < this.minDate.getTimeInMillis()) {
            timeInMillis = this.minDate.getTimeInMillis();
        } else if (timeInMillis > this.maxDate.getTimeInMillis()) {
            timeInMillis = this.maxDate.getTimeInMillis();
        } else {
            z = false;
        }
        getTempCalendarForTime(timeInMillis);
        if (z) {
            this.selectedDate.setTimeInMillis(timeInMillis);
        }
    }

    public static /* synthetic */ void setDateRange$default(BaseCalendarView baseCalendarView, long j, long j2, long j3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDateRange");
        }
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            j2 = 0;
        }
        if ((i & 4) != 0) {
            j3 = 0;
        }
        baseCalendarView.setDateRange(j, j2, j3);
    }

    protected abstract BaseMonthView createMonthView(int position, Calendar currentMonth, ViewAttrs viewAttrs);

    public final List<DateInfo> getClickableDateList() {
        return this.clickableDateList;
    }

    protected final HeaderView getHeaderView() {
        HeaderView headerView = this.headerView;
        if (headerView != null) {
            return headerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerView");
        return null;
    }

    protected final Calendar getSelectedDate() {
        return this.selectedDate;
    }

    public final List<DateInfo> getUnClickableDateList() {
        return this.unClickableDateList;
    }

    protected final ViewAttrs getViewAttrs() {
        ViewAttrs viewAttrs = this.viewAttrs;
        if (viewAttrs != null) {
            return viewAttrs;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewAttrs");
        return null;
    }

    protected final ViewPager getViewPager() {
        ViewPager viewPager = this.viewPager;
        if (viewPager != null) {
            return viewPager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        return null;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            CalendarUtil calendarUtil = CalendarUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            size = (int) calendarUtil.dp2px(context, 310.0f);
        } else if (mode != 1073741824) {
            size = 0;
        }
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            CalendarUtil calendarUtil2 = CalendarUtil.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            size2 = (int) calendarUtil2.dp2px(context2, 280.0f);
        } else if (mode2 != 1073741824) {
            size2 = 0;
        }
        int measuredHeight = size2 - getHeaderView().getMeasuredHeight();
        WeekTitleView weekTitleView = this.weekTitleView;
        if (weekTitleView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weekTitleView");
            weekTitleView = null;
        }
        getViewPager().measure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight - weekTitleView.getMeasuredHeight(), 1073741824));
        setMeasuredDimension(size, size2);
    }

    public final void setClickableDateList(List<DateInfo> list) {
        checkClickableDateList();
        this.clickableDateList = list;
        if (list != null) {
            this.clickableType = ClickableType.CLICKABLE;
        }
    }

    public final void setDateRange() {
        setDateRange$default(this, 0L, 0L, 0L, 7, null);
    }

    public final void setDateRange(long j) {
        setDateRange$default(this, j, 0L, 0L, 6, null);
    }

    public final void setDateRange(long j, long j2) {
        setDateRange$default(this, j, j2, 0L, 4, null);
    }

    public final void setDateRange(long startTimeInMillis, long endTimeInMillis, long selectedTimeInMillis) {
        if (startTimeInMillis > endTimeInMillis) {
            throw new IllegalArgumentException("startTimeInMillis【" + startTimeInMillis + "】不能大于endTimeInMillis【" + endTimeInMillis + "】");
        }
        if (startTimeInMillis != 0) {
            this.minDate.setTimeInMillis(startTimeInMillis);
        }
        if (endTimeInMillis != 0) {
            this.maxDate.setTimeInMillis(endTimeInMillis);
        }
        if (selectedTimeInMillis != 0) {
            this.selectedDate.setTimeInMillis(selectedTimeInMillis);
        }
        DateInfo dateInfo = new DateInfo(0, 0, 0, 7, null);
        Calendar selectedDate = this.selectedDate;
        Intrinsics.checkNotNullExpressionValue(selectedDate, "selectedDate");
        DateInfo date = dateInfo.toDate(selectedDate);
        getHeaderView().updateTitle(date.getYear(), date.getMonth());
        onRangeChanged();
    }

    protected final void setHeaderView(HeaderView headerView) {
        Intrinsics.checkNotNullParameter(headerView, "<set-?>");
        this.headerView = headerView;
    }

    public final void setOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPageChangeListener = listener;
    }

    public final void setPageSelected(int position) {
        if (getViewPager().getChildCount() == 0) {
            return;
        }
        getViewPager().setCurrentItem(position, true);
        this.pageChangeListener.onPageSelected(position);
    }

    protected final void setSelectedDate(Calendar calendar) {
        this.selectedDate = calendar;
    }

    public final void setUnClickableDateList(List<DateInfo> list) {
        checkClickableDateList();
        this.unClickableDateList = list;
        if (list != null) {
            this.clickableType = ClickableType.UN_CLICKABLE;
        }
    }

    protected final void setViewAttrs(ViewAttrs viewAttrs) {
        Intrinsics.checkNotNullParameter(viewAttrs, "<set-?>");
        this.viewAttrs = viewAttrs;
    }

    protected final void setViewPager(ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "<set-?>");
        this.viewPager = viewPager;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void updateDateSelected(DateInfo dateInfo, int monthPosition) {
        Intrinsics.checkNotNullParameter(dateInfo, "dateInfo");
        this.selectedDate = dateInfo.toCalendar();
        updateSelected(monthPosition, dateInfo);
    }

    protected void updateSelected(int monthPosition, DateInfo date) {
        Intrinsics.checkNotNullParameter(date, "date");
        int childCount = getViewPager().getChildCount();
        String monthViewTag = CalendarUtil.INSTANCE.getMonthViewTag(monthPosition);
        for (int i = 0; i < childCount; i++) {
            View childAt = getViewPager().getChildAt(i);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.disney.wdpro.support.calendar.mulan_calender.base.BaseMonthView");
            BaseMonthView baseMonthView = (BaseMonthView) childAt;
            baseMonthView.updateByDateSelected(Intrinsics.areEqual(baseMonthView.getTag(), monthViewTag), date);
            baseMonthView.invalidate();
        }
    }
}
