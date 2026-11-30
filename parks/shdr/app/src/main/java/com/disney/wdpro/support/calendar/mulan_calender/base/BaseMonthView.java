package com.disney.wdpro.support.calendar.mulan_calender.base;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import com.disney.wdpro.support.calendar.mulan_calender.bean.ClickableType;
import com.disney.wdpro.support.calendar.mulan_calender.bean.DateInfo;
import com.disney.wdpro.support.calendar.mulan_calender.bean.DateItem;
import com.disney.wdpro.support.calendar.mulan_calender.bean.ViewAttrs;
import com.disney.wdpro.support.calendar.mulan_calender.listener.OnDateSelectedListener;
import com.disney.wdpro.support.calendar.mulan_calender.util.DateUtil;
import com.disney.wdpro.support.util.DensityUtils;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020WH\u0014J\b\u0010X\u001a\u00020UH\u0002J\b\u0010Y\u001a\u00020UH\u0014J\b\u0010Z\u001a\u00020-H\u0002J\u0012\u0010[\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010WH\u0002J\u001a\u0010\\\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010W2\u0006\u0010]\u001a\u00020!H\u0014J\u0010\u0010^\u001a\u00020U2\u0006\u0010]\u001a\u00020!H\u0002J\u0010\u0010_\u001a\u00020U2\u0006\u0010]\u001a\u00020!H\u0002J\u0010\u0010`\u001a\u00020U2\u0006\u0010]\u001a\u00020!H\u0002J\u0010\u0010a\u001a\u00020U2\u0006\u0010]\u001a\u00020!H\u0002J\u0010\u0010b\u001a\u00020U2\u0006\u0010c\u001a\u00020\u001dH\u0014J\u0010\u0010d\u001a\u00020U2\u0006\u0010c\u001a\u00020\u001dH\u0014J\"\u0010e\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010W2\u0006\u0010]\u001a\u00020!2\u0006\u0010f\u001a\u00020-H\u0004J\u001a\u0010g\u001a\u00020\u00172\b\u0010V\u001a\u0004\u0018\u00010W2\u0006\u0010]\u001a\u00020!H\u0014J\u0012\u0010h\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010WH\u0014J\u0010\u0010i\u001a\u00020U2\u0006\u0010V\u001a\u00020WH\u0014J\u0010\u0010j\u001a\u00020U2\u0006\u0010k\u001a\u00020!H\u0002J\u0018\u0010j\u001a\u00020U2\u0006\u0010k\u001a\u00020!2\u0006\u0010l\u001a\u00020\u0007H\u0014J\u0018\u0010m\u001a\u00020U2\u0006\u0010n\u001a\u00020\u00172\u0006\u0010o\u001a\u00020\u001dH\u0016J\u0012\u0010p\u001a\u00020\u00172\b\u0010q\u001a\u0004\u0018\u00010rH\u0016J\u0018\u0010s\u001a\u00020U2\u0006\u0010t\u001a\u00020\u001a2\u0006\u0010u\u001a\u00020\u001aH\u0002J\u001a\u0010v\u001a\u0004\u0018\u00010!2\u0006\u0010t\u001a\u00020\u001a2\u0006\u0010u\u001a\u00020\u001aH\u0002J\b\u0010w\u001a\u00020\u001aH\u0002J\u0018\u0010x\u001a\u00020U2\u0006\u0010y\u001a\u00020\u00072\u0006\u0010z\u001a\u00020\u0007H\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R,\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0'X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010.\u001a\u00020-X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u00020\u001aX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010#\"\u0004\b:\u0010%R\"\u0010;\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010#\"\u0004\b=\u0010%R\u001c\u0010>\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\r\"\u0004\b@\u0010AR\u001c\u0010B\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\r\"\u0004\bD\u0010AR\u001a\u0010E\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u000f\"\u0004\bG\u0010\u0011R\u001a\u0010H\u001a\u00020IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010N\u001a\u0004\u0018\u00010OX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006{"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/base/BaseMonthView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "monthDate", "Ljava/util/Calendar;", "positionInCalendar", "", "viewAttrs", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;", "<init>", "(Landroid/content/Context;Ljava/util/Calendar;ILcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;)V", "getMonthDate", "()Ljava/util/Calendar;", "getPositionInCalendar", "()I", "setPositionInCalendar", "(I)V", "getViewAttrs", "()Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;", "setViewAttrs", "(Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;)V", "dataInit", "", "cellHeight", "fontSize", "", "dateList", "", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;", "weekCount", "dateItemList", "", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateItem;", "getDateItemList", "()Ljava/util/List;", "setDateItemList", "(Ljava/util/List;)V", "weekMap", "", "getWeekMap", "()Ljava/util/Map;", "setWeekMap", "(Ljava/util/Map;)V", "mainPaint", "Landroid/graphics/Paint;", "selectedPaint", "getSelectedPaint", "()Landroid/graphics/Paint;", "setSelectedPaint", "(Landroid/graphics/Paint;)V", "selectedRadius", "getSelectedRadius", "()F", "setSelectedRadius", "(F)V", "clickableDateList", "getClickableDateList", "setClickableDateList", "unClickableDateList", "getUnClickableDateList", "setUnClickableDateList", "minDate", "getMinDate", "setMinDate", "(Ljava/util/Calendar;)V", "maxDate", "getMaxDate", "setMaxDate", UIProperty.padding, "getPadding", "setPadding", "clickableType", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ClickableType;", "getClickableType", "()Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ClickableType;", "setClickableType", "(Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ClickableType;)V", "onDateSelectedListener", "Lcom/disney/wdpro/support/calendar/mulan_calender/listener/OnDateSelectedListener;", "getOnDateSelectedListener$disney_support_lib_release", "()Lcom/disney/wdpro/support/calendar/mulan_calender/listener/OnDateSelectedListener;", "setOnDateSelectedListener$disney_support_lib_release", "(Lcom/disney/wdpro/support/calendar/mulan_calender/listener/OnDateSelectedListener;)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "initData", "afterDataInit", "createPaint", "drawDays", "drawDay", "dateItem", "setMainPaintColor", "setMonthPaintColor", "setNormalPaintColor", "setDimPaintColor", "setClickablePaintColor", RtspHeaders.DATE, "setUnClickablePaintColor", "drawDayText", "paint", "drawSelectedDay", "drawSelectedBg", "drawDefaultBg", "onDateSelected", "selectedDateItem", "monthPosition", "updateByDateSelected", "isCurrentMonth", "dateInfo", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "handleClick", "x", "y", "checkClickPoint", "calcSelectedRadius", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseMonthView extends View {
    private int cellHeight;
    private List<DateInfo> clickableDateList;
    private ClickableType clickableType;
    private boolean dataInit;
    protected List<DateItem> dateItemList;
    private final List<DateInfo> dateList;
    private final float fontSize;
    private Paint mainPaint;
    private Calendar maxDate;
    private Calendar minDate;
    private final Calendar monthDate;
    private OnDateSelectedListener onDateSelectedListener;
    private int padding;
    private int positionInCalendar;
    protected Paint selectedPaint;
    private float selectedRadius;
    private List<DateInfo> unClickableDateList;
    private ViewAttrs viewAttrs;
    private int weekCount;
    protected Map<Integer, List<DateItem>> weekMap;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ClickableType.values().length];
            try {
                iArr[ClickableType.CLICKABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ClickableType.UN_CLICKABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ClickableType.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMonthView(Context context, Calendar monthDate, int i, ViewAttrs viewAttrs) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(monthDate, "monthDate");
        Intrinsics.checkNotNullParameter(viewAttrs, "viewAttrs");
        this.monthDate = monthDate;
        this.positionInCalendar = i;
        this.viewAttrs = viewAttrs;
        this.fontSize = viewAttrs.getDayFontSize();
        DateUtil dateUtil = DateUtil.INSTANCE;
        List<DateInfo> listBuildDateList = dateUtil.buildDateList(monthDate.getTimeInMillis(), this.viewAttrs.getFirstDayOfWeek());
        this.dateList = listBuildDateList;
        this.weekCount = dateUtil.calcWeekCount(listBuildDateList);
        this.clickableType = ClickableType.NORMAL;
    }

    public /* synthetic */ BaseMonthView(Context context, Calendar calendar, int i, ViewAttrs viewAttrs, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, calendar, (i2 & 4) != 0 ? 0 : i, viewAttrs);
    }

    private final float calcSelectedRadius() {
        return this.cellHeight / 2.2f;
    }

    private final DateItem checkClickPoint(float x, float y) {
        for (DateItem dateItem : getDateItemList()) {
            if (dateItem.getClickBounds().contains(x, y)) {
                return dateItem;
            }
        }
        return null;
    }

    private final Paint createPaint() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(this.fontSize);
        return paint;
    }

    private final void drawDays(Canvas canvas) {
        Iterator<T> it = getDateItemList().iterator();
        while (it.hasNext()) {
            drawDay(canvas, (DateItem) it.next());
        }
    }

    private final void handleClick(float x, float y) {
        DateItem dateItemCheckClickPoint = checkClickPoint(x, y);
        if (dateItemCheckClickPoint == null || DateUtil.INSTANCE.isOutOfRange(this.minDate, this.maxDate, dateItemCheckClickPoint.getDate().toCalendar(), dateItemCheckClickPoint.getDate().getDay())) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[this.clickableType.ordinal()];
        if (i == 1) {
            List<DateInfo> list = this.clickableDateList;
            if (list == null || !list.contains(dateItemCheckClickPoint.getDate())) {
                return;
            }
            onDateSelected(dateItemCheckClickPoint);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            onDateSelected(dateItemCheckClickPoint);
            return;
        }
        List<DateInfo> list2 = this.unClickableDateList;
        if (list2 == null) {
            onDateSelected(dateItemCheckClickPoint);
        } else {
            if (list2.contains(dateItemCheckClickPoint.getDate())) {
                return;
            }
            onDateSelected(dateItemCheckClickPoint);
        }
    }

    private final void initData() {
        if (this.dataInit) {
            return;
        }
        this.dataInit = true;
        this.mainPaint = createPaint();
        setSelectedPaint(createPaint());
        DateUtil dateUtil = DateUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        List<DateInfo> list = this.dateList;
        int measuredWidth = getMeasuredWidth();
        int i = this.cellHeight;
        Paint paint = this.mainPaint;
        Paint paint2 = null;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainPaint");
            paint = null;
        }
        float f = paint.getFontMetrics().bottom;
        Paint paint3 = this.mainPaint;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainPaint");
        } else {
            paint2 = paint3;
        }
        setDateItemList(dateUtil.buildDateItemList(context, list, measuredWidth, i, (int) (f + paint2.getFontMetrics().top), this.padding));
        setWeekMap(dateUtil.buildWeekMap(getDateItemList()));
        this.selectedRadius = (getDateItemList().get(0).getClickBounds().bottom - getDateItemList().get(0).getClickBounds().top) / 2;
        afterDataInit();
    }

    private final void onDateSelected(DateItem selectedDateItem) {
        onDateSelected(selectedDateItem, this.positionInCalendar);
    }

    private final void setDimPaintColor(DateItem dateItem) {
        Paint paint = this.mainPaint;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainPaint");
            paint = null;
        }
        paint.setColor(this.viewAttrs.getDefaultDimColor());
    }

    private final void setMainPaintColor(DateItem dateItem) {
        int i = WhenMappings.$EnumSwitchMapping$0[this.clickableType.ordinal()];
        if (i == 1) {
            List<DateInfo> list = this.clickableDateList;
            if (list == null || !list.contains(dateItem.getDate())) {
                setDimPaintColor(dateItem);
            } else {
                setMonthPaintColor(dateItem);
            }
        } else if (i == 2) {
            List<DateInfo> list2 = this.unClickableDateList;
            if (list2 == null || !list2.contains(dateItem.getDate())) {
                setMonthPaintColor(dateItem);
            } else {
                setDimPaintColor(dateItem);
            }
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            setMonthPaintColor(dateItem);
        }
        if (DateUtil.INSTANCE.isOutOfRange(this.minDate, this.maxDate, this.monthDate, dateItem.getDate().getDay())) {
            setDimPaintColor(dateItem);
        }
    }

    private final void setMonthPaintColor(DateItem dateItem) {
        if (dateItem.getDate().getType() == DateInfo.DateType.CURRENT) {
            setNormalPaintColor(dateItem);
        } else {
            setDimPaintColor(dateItem);
        }
    }

    private final void setNormalPaintColor(DateItem dateItem) {
        Paint paint = null;
        if (DateUtil.INSTANCE.isWeekend(dateItem.getDate())) {
            Paint paint2 = this.mainPaint;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainPaint");
            } else {
                paint = paint2;
            }
            paint.setColor(this.viewAttrs.getWeekendColor());
            return;
        }
        Paint paint3 = this.mainPaint;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainPaint");
        } else {
            paint = paint3;
        }
        paint.setColor(this.viewAttrs.getDefaultColor());
    }

    protected void afterDataInit() {
    }

    protected void drawDay(Canvas canvas, DateItem dateItem) {
        Intrinsics.checkNotNullParameter(dateItem, "dateItem");
        if (drawSelectedDay(canvas, dateItem)) {
            return;
        }
        setMainPaintColor(dateItem);
        Paint paint = this.mainPaint;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainPaint");
            paint = null;
        }
        drawDayText(canvas, dateItem, paint);
    }

    protected final void drawDayText(Canvas canvas, DateItem dateItem, Paint paint) {
        Intrinsics.checkNotNullParameter(dateItem, "dateItem");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (dateItem.getDate().getType() == DateInfo.DateType.CURRENT) {
            if (canvas != null) {
                canvas.drawText(String.valueOf(dateItem.getDate().getDay()), dateItem.getDrawPoint().x, dateItem.getDrawPoint().y - 30, paint);
            }
            Paint paint2 = new Paint();
            paint2.setAntiAlias(true);
            paint2.setFilterBitmap(true);
            paint2.setTextAlign(Paint.Align.CENTER);
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            paint2.setTextSize(densityUtils.dipToPx(context, 8.0f));
            paint2.setColor(paint.getColor());
            if (canvas != null) {
                canvas.drawText(String.valueOf(dateItem.getDescription()), dateItem.getDrawPoint().x, dateItem.getDrawPoint().y + 20, paint2);
            }
        }
    }

    protected void drawDefaultBg(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    protected void drawSelectedBg(Canvas canvas) {
    }

    protected boolean drawSelectedDay(Canvas canvas, DateItem dateItem) {
        Intrinsics.checkNotNullParameter(dateItem, "dateItem");
        return false;
    }

    public final List<DateInfo> getClickableDateList() {
        return this.clickableDateList;
    }

    public final ClickableType getClickableType() {
        return this.clickableType;
    }

    protected final List<DateItem> getDateItemList() {
        List<DateItem> list = this.dateItemList;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dateItemList");
        return null;
    }

    public final Calendar getMaxDate() {
        return this.maxDate;
    }

    public final Calendar getMinDate() {
        return this.minDate;
    }

    public final Calendar getMonthDate() {
        return this.monthDate;
    }

    /* JADX INFO: renamed from: getOnDateSelectedListener$disney_support_lib_release, reason: from getter */
    public final OnDateSelectedListener getOnDateSelectedListener() {
        return this.onDateSelectedListener;
    }

    public final int getPadding() {
        return this.padding;
    }

    public final int getPositionInCalendar() {
        return this.positionInCalendar;
    }

    protected final Paint getSelectedPaint() {
        Paint paint = this.selectedPaint;
        if (paint != null) {
            return paint;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedPaint");
        return null;
    }

    protected final float getSelectedRadius() {
        return this.selectedRadius;
    }

    public final List<DateInfo> getUnClickableDateList() {
        return this.unClickableDateList;
    }

    public final ViewAttrs getViewAttrs() {
        return this.viewAttrs;
    }

    protected final Map<Integer, List<DateItem>> getWeekMap() {
        Map<Integer, List<DateItem>> map = this.weekMap;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("weekMap");
        return null;
    }

    protected void onDateSelected(DateItem selectedDateItem, int monthPosition) {
        Intrinsics.checkNotNullParameter(selectedDateItem, "selectedDateItem");
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        initData();
        drawSelectedBg(canvas);
        drawDays(canvas);
        drawDefaultBg(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        this.cellHeight = (int) ((size2 - (this.padding * 1.2f)) / this.weekCount);
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Integer numValueOf = event != null ? Integer.valueOf(event.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            handleClick(event.getX(), event.getY());
        }
        return true;
    }

    public final void setClickableDateList(List<DateInfo> list) {
        this.clickableDateList = list;
    }

    protected void setClickablePaintColor(DateInfo date) {
        Intrinsics.checkNotNullParameter(date, "date");
        List<DateInfo> list = this.clickableDateList;
        if (list == null || !list.contains(date)) {
            getSelectedPaint().setColor(this.viewAttrs.getSelectedDayDimColor());
        } else {
            getSelectedPaint().setColor(this.viewAttrs.getSelectedDayColor());
        }
    }

    public final void setClickableType(ClickableType clickableType) {
        Intrinsics.checkNotNullParameter(clickableType, "<set-?>");
        this.clickableType = clickableType;
    }

    protected final void setDateItemList(List<DateItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dateItemList = list;
    }

    public final void setMaxDate(Calendar calendar) {
        this.maxDate = calendar;
    }

    public final void setMinDate(Calendar calendar) {
        this.minDate = calendar;
    }

    public final void setOnDateSelectedListener$disney_support_lib_release(OnDateSelectedListener onDateSelectedListener) {
        this.onDateSelectedListener = onDateSelectedListener;
    }

    public final void setPadding(int i) {
        this.padding = i;
    }

    public final void setPositionInCalendar(int i) {
        this.positionInCalendar = i;
    }

    protected final void setSelectedPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.selectedPaint = paint;
    }

    protected final void setSelectedRadius(float f) {
        this.selectedRadius = f;
    }

    public final void setUnClickableDateList(List<DateInfo> list) {
        this.unClickableDateList = list;
    }

    protected void setUnClickablePaintColor(DateInfo date) {
        Intrinsics.checkNotNullParameter(date, "date");
        List<DateInfo> list = this.unClickableDateList;
        if (list == null || !list.contains(date)) {
            getSelectedPaint().setColor(this.viewAttrs.getSelectedDayColor());
        } else {
            getSelectedPaint().setColor(this.viewAttrs.getSelectedDayDimColor());
        }
    }

    public final void setViewAttrs(ViewAttrs viewAttrs) {
        Intrinsics.checkNotNullParameter(viewAttrs, "<set-?>");
        this.viewAttrs = viewAttrs;
    }

    protected final void setWeekMap(Map<Integer, List<DateItem>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.weekMap = map;
    }

    public void updateByDateSelected(boolean isCurrentMonth, DateInfo dateInfo) {
        Intrinsics.checkNotNullParameter(dateInfo, "dateInfo");
    }
}
