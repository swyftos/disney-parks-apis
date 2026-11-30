package com.disney.wdpro.ma.support.colorpicker.view.verticalseekbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.content.a;
import com.disney.wdpro.ma.support.colorpicker.R;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import com.disney.wdpro.support.util.f0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00011B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J&\u0010\u0016\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007J(\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0014J\u0018\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0014J\u0010\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020#H\u0014J\u0016\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0007J\u0010\u0010(\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u0007H\u0016J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0017J\u0006\u0010/\u001a\u00020\u0014J \u00100\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAVerticalSeekbar;", "Landroidx/appcompat/widget/AppCompatSeekBar;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", OppStringUtils.EMPTY_STRING, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "thumbProgressStart", OppStringUtils.EMPTY_STRING, "thumbProgressEnd", "cellPositions", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAVerticalSeekbar$CellPositionInfo;", "currentCellPosition", "thumbDrawable", "Lcom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAColorThumbSelectorDrawable;", "updateCellPosition", OppStringUtils.EMPTY_STRING, "cellPosition", "initialisePositions", "cellCount", "initialThumbCellPosition", "onSizeChanged", "w", "h", "oldw", "oldh", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onDraw", "c", "Landroid/graphics/Canvas;", "updateThumbWithPosition", "colorString", OppStringUtils.EMPTY_STRING, "position", "updateThumb", "setProgress", "progress", "onTouchEvent", OppStringUtils.EMPTY_STRING, "event", "Landroid/view/MotionEvent;", "refreshSnap", "updateCellPositions", "CellPositionInfo", "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAVerticalSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAVerticalSeekbar.kt\ncom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAVerticalSeekbar\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n1563#2:162\n1634#2,3:163\n*S KotlinDebug\n*F\n+ 1 MAVerticalSeekbar.kt\ncom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAVerticalSeekbar\n*L\n144#1:162\n144#1:163,3\n*E\n"})
public final class MAVerticalSeekbar extends AppCompatSeekBar {
    private List<CellPositionInfo> cellPositions;
    private int currentCellPosition;

    @Nullable
    private MAColorThumbSelectorDrawable thumbDrawable;
    private float thumbProgressEnd;
    private float thumbProgressStart;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAVerticalSeekbar$CellPositionInfo;", OppStringUtils.EMPTY_STRING, "start", OppStringUtils.EMPTY_STRING, "end", "snap", OppStringUtils.EMPTY_STRING, "<init>", "(FFI)V", "getStart", "()F", "getEnd", "getSnap", "()I", "component1", "component2", "component3", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", "hashCode", "toString", OppStringUtils.EMPTY_STRING, "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class CellPositionInfo {
        private final float end;
        private final int snap;
        private final float start;

        public CellPositionInfo(float f, float f2, int i) {
            this.start = f;
            this.end = f2;
            this.snap = i;
        }

        public static /* synthetic */ CellPositionInfo copy$default(CellPositionInfo cellPositionInfo, float f, float f2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                f = cellPositionInfo.start;
            }
            if ((i2 & 2) != 0) {
                f2 = cellPositionInfo.end;
            }
            if ((i2 & 4) != 0) {
                i = cellPositionInfo.snap;
            }
            return cellPositionInfo.copy(f, f2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSnap() {
            return this.snap;
        }

        @NotNull
        public final CellPositionInfo copy(float start, float end, int snap) {
            return new CellPositionInfo(start, end, snap);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CellPositionInfo)) {
                return false;
            }
            CellPositionInfo cellPositionInfo = (CellPositionInfo) other;
            return Float.compare(this.start, cellPositionInfo.start) == 0 && Float.compare(this.end, cellPositionInfo.end) == 0 && this.snap == cellPositionInfo.snap;
        }

        public final float getEnd() {
            return this.end;
        }

        public final int getSnap() {
            return this.snap;
        }

        public final float getStart() {
            return this.start;
        }

        public int hashCode() {
            return (((Float.hashCode(this.start) * 31) + Float.hashCode(this.end)) * 31) + Integer.hashCode(this.snap);
        }

        @NotNull
        public String toString() {
            return "CellPositionInfo(start=" + this.start + ", end=" + this.end + ", snap=" + this.snap + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAVerticalSeekbar(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void updateCellPosition(int cellPosition) {
        this.currentCellPosition = cellPosition;
    }

    private final void updateCellPositions(float thumbProgressStart, float thumbProgressEnd, int cellCount) {
        float f;
        float f2 = (thumbProgressEnd - thumbProgressStart) / (cellCount - 1.0f);
        IntRange intRange = new IntRange(1, cellCount);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        float f3 = thumbProgressStart;
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            float f4 = ((iNextInt == 1 || iNextInt == cellCount) ? f2 / 2.0f : f2) + f3;
            if (iNextInt == 1) {
                f = thumbProgressStart;
            } else {
                f = iNextInt == cellCount ? thumbProgressEnd : ((f4 - f3) / 2) + f3;
            }
            arrayList.add(new CellPositionInfo(f3, f4, MathKt.roundToInt(f)));
            f3 = f4;
        }
        this.cellPositions = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateThumb(String colorString) {
        Drawable thumb = getThumb();
        MAColorThumbSelectorDrawable mAColorThumbSelectorDrawable = thumb instanceof MAColorThumbSelectorDrawable ? (MAColorThumbSelectorDrawable) thumb : null;
        if (mAColorThumbSelectorDrawable != null) {
            mAColorThumbSelectorDrawable.setColor(Color.parseColor(colorString));
        }
    }

    public final void initialisePositions(float thumbProgressStart, float thumbProgressEnd, int cellCount, int initialThumbCellPosition) {
        this.thumbProgressStart = thumbProgressStart;
        this.thumbProgressEnd = thumbProgressEnd;
        updateCellPositions(thumbProgressStart, thumbProgressEnd, cellCount);
        if (initialThumbCellPosition == -1 || initialThumbCellPosition >= cellCount) {
            return;
        }
        this.currentCellPosition = initialThumbCellPosition;
        List<CellPositionInfo> list = this.cellPositions;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cellPositions");
            list = null;
        }
        setProgress(list.get(this.currentCellPosition).getSnap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDraw(@NotNull Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        c.rotate(-90.0f);
        c.translate(-getHeight(), AnimUtils.SCALE_DOWN);
        super.onDraw(c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected synchronized void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super/*android.view.View*/.onMeasure(heightMeasureSpec, widthMeasureSpec);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super/*android.view.View*/.onSizeChanged(h, w, oldh, oldw);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnabled()) {
            return false;
        }
        int action = event.getAction();
        if (action == 1) {
            List<CellPositionInfo> list = this.cellPositions;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cellPositions");
                list = null;
            }
            setProgress(list.get(this.currentCellPosition).getSnap());
            onSizeChanged(getWidth(), getHeight(), 0, 0);
        } else if (action == 2) {
            setProgress(getMax() - ((int) ((getMax() * event.getY()) / getHeight())));
            onSizeChanged(getWidth(), getHeight(), 0, 0);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void refreshSnap() {
        List<CellPositionInfo> list = this.cellPositions;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cellPositions");
            list = null;
        }
        setProgress(list.get(this.currentCellPosition).getSnap());
        onSizeChanged(getWidth(), getHeight(), 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007 A[PHI: r1
  0x0007: PHI (r1v2 float) = (r1v0 float), (r1v1 float) binds: [B:3:0x0005, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public void setProgress(int progress) {
        float f = progress;
        float f2 = this.thumbProgressStart;
        if (f < f2) {
            progress = (int) f2;
        } else {
            f2 = this.thumbProgressEnd;
            if (f > f2) {
                progress = (int) f2;
            }
        }
        super/*android.widget.ProgressBar*/.setProgress(progress);
    }

    public final void updateThumbWithPosition(@NotNull String colorString, int position) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        updateCellPosition(position);
        updateThumb(colorString);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAVerticalSeekbar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAVerticalSeekbar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.thumbProgressEnd = 100.0f;
        this.currentCellPosition = -1;
        setProgressDrawable(a.getDrawable(context, R.drawable.ma_color_picker_bar));
        MAColorThumbSelectorDrawable mAColorThumbSelectorDrawable = new MAColorThumbSelectorDrawable(f0.f(33.0f, context), f0.f(4.0f, context), f0.f(1.0f, context));
        this.thumbDrawable = mAColorThumbSelectorDrawable;
        setThumb(mAColorThumbSelectorDrawable);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MAVerticalSeekbar, i, i);
        try {
            getProgressDrawable().setTint(typedArrayObtainStyledAttributes.getColor(R.styleable.MAVerticalSeekbar_barColor, context.getColor(R.color.ma_color_picker_bar_color)));
            updateThumb("#" + Integer.toHexString(typedArrayObtainStyledAttributes.getColor(R.styleable.MAVerticalSeekbar_thumbColor, context.getColor(R.color.gray))));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ MAVerticalSeekbar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? i.a.seekBarStyle : i);
    }
}
