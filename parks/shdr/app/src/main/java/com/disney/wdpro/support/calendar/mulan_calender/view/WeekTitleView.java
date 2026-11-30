package com.disney.wdpro.support.calendar.mulan_calender.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.disney.wdpro.support.calendar.mulan_calender.bean.ViewAttrs;
import com.disney.wdpro.support.calendar.mulan_calender.util.CalendarUtil;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 '2\u00020\u0001:\u0001'B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u001cH\u0002J\b\u0010 \u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u001cH\u0002J\b\u0010\"\u001a\u00020\u001cH\u0002J\u0012\u0010#\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u0018\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\rH\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/view/WeekTitleView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "viewAttr", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;)V", "getViewAttr", "()Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;", "setViewAttr", "(Lcom/disney/wdpro/support/calendar/mulan_calender/bean/ViewAttrs;)V", "cellWidth", "", "cellHeight", "dataInit", "", "paint", "Landroid/graphics/Paint;", "weekTitles", "", "", UIProperty.padding, "getPadding", "()I", "setPadding", "(I)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "initData", "initPaint", "initCellWidth", "initWeekTitle", "drawTitle", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WeekTitleView extends View {
    private static final List<String> WEEK_TITLE = CollectionsKt.listOf((Object[]) new String[]{"M", "T", "W", "T", "F", "S", "S"});
    private final int cellHeight;
    private int cellWidth;
    private boolean dataInit;
    private int padding;
    private Paint paint;
    private ViewAttrs viewAttr;
    private List<String> weekTitles;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeekTitleView(Context context, ViewAttrs viewAttr) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewAttr, "viewAttr");
        this.viewAttr = viewAttr;
        this.cellHeight = (int) CalendarUtil.INSTANCE.dp2px(context, 38.0f);
        this.weekTitles = new ArrayList();
    }

    private final void drawTitle(Canvas canvas) {
        Paint paint = this.paint;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paint");
            paint = null;
        }
        paint.setColor(this.viewAttr.getWeekTitleColor());
        int size = this.weekTitles.size();
        for (int i = 0; i < size; i++) {
            int i2 = this.cellWidth;
            float f = (i2 / 2.0f) + (i2 * i) + this.padding;
            float f2 = this.cellHeight / 2.0f;
            Paint paint2 = this.paint;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
                paint2 = null;
            }
            float f3 = paint2.getFontMetrics().bottom;
            Paint paint3 = this.paint;
            if (paint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
                paint3 = null;
            }
            float f4 = f2 - ((f3 + paint3.getFontMetrics().top) / 2);
            if (canvas != null) {
                String str = this.weekTitles.get(i);
                Paint paint4 = this.paint;
                if (paint4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paint");
                    paint4 = null;
                }
                canvas.drawText(str, f, f4, paint4);
            }
        }
    }

    private final void initCellWidth() {
        this.cellWidth = ((int) (getMeasuredWidth() - (this.padding * 2.0f))) / 7;
    }

    private final void initData() {
        if (this.dataInit) {
            return;
        }
        initPaint();
        initCellWidth();
        initWeekTitle();
        this.dataInit = true;
    }

    private final void initPaint() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(this.viewAttr.getWeekTitleFontSize());
        this.paint = paint;
    }

    private final void initWeekTitle() {
        String weekTitleLabel = this.viewAttr.getWeekTitleLabel();
        if (weekTitleLabel != null) {
            this.weekTitles.addAll(StringsKt.split$default((CharSequence) weekTitleLabel, new String[]{"、"}, false, 0, 6, (Object) null));
        }
        int size = this.weekTitles.size();
        List<String> list = WEEK_TITLE;
        if (size != list.size()) {
            this.weekTitles.addAll(list);
        }
    }

    public final int getPadding() {
        return this.padding;
    }

    public final ViewAttrs getViewAttr() {
        return this.viewAttr;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        initData();
        drawTitle(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(this.cellHeight, 1073741824));
    }

    public final void setPadding(int i) {
        this.padding = i;
    }

    public final void setViewAttr(ViewAttrs viewAttrs) {
        Intrinsics.checkNotNullParameter(viewAttrs, "<set-?>");
        this.viewAttr = viewAttrs;
    }
}
