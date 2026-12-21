package com.disney.wdpro.ma.support.colorpicker.view.verticalseekbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.R;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.ma.support.colorpicker.R$color;
import com.disney.wdpro.ma.support.colorpicker.R$drawable;
import com.disney.wdpro.ma.support.colorpicker.R$styleable;
import com.disney.wdpro.support.util.ViewUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MAVerticalSeekbar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00017B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\rJ\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0017¢\u0006\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010,R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAVerticalSeekbar;", "Landroidx/appcompat/widget/AppCompatSeekBar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cellPosition", "", "updateCellPosition", "(I)V", "", "colorString", "updateThumb", "(Ljava/lang/String;)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "c", "onDraw", "(Landroid/graphics/Canvas;)V", "position", "updateThumbWithPosition", "(Ljava/lang/String;I)V", "progress", "setProgress", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "thumbProgressStart", "F", "thumbProgressEnd", "", "Lcom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAVerticalSeekbar$CellPositionInfo;", "cellPositions", "Ljava/util/List;", "currentCellPosition", "I", "Lcom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAColorThumbSelectorDrawable;", "thumbDrawable", "Lcom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAColorThumbSelectorDrawable;", "CellPositionInfo", "ma-color-picker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAVerticalSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAVerticalSeekbar.kt\ncom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAVerticalSeekbar\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n1549#2:162\n1620#2,3:163\n*S KotlinDebug\n*F\n+ 1 MAVerticalSeekbar.kt\ncom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAVerticalSeekbar\n*L\n144#1:162\n144#1:163,3\n*E\n"})
public final class MAVerticalSeekbar extends AppCompatSeekBar {
    private List<CellPositionInfo> cellPositions;
    private int currentCellPosition;
    private MAColorThumbSelectorDrawable thumbDrawable;
    private float thumbProgressEnd;
    private float thumbProgressStart;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAVerticalSeekbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MAVerticalSeekbar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.seekBarStyle : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAVerticalSeekbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.thumbProgressEnd = 100.0f;
        this.currentCellPosition = -1;
        setProgressDrawable(ContextCompat.getDrawable(context, R$drawable.ma_color_picker_bar));
        MAColorThumbSelectorDrawable mAColorThumbSelectorDrawable = new MAColorThumbSelectorDrawable(ViewUtil.convertDpToPixel(33.0f, context), ViewUtil.convertDpToPixel(4.0f, context), ViewUtil.convertDpToPixel(1.0f, context));
        this.thumbDrawable = mAColorThumbSelectorDrawable;
        setThumb(mAColorThumbSelectorDrawable);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.MAVerticalSeekbar, i, i);
        try {
            getProgressDrawable().setTint(typedArrayObtainStyledAttributes.getColor(R$styleable.MAVerticalSeekbar_barColor, context.getColor(R$color.ma_color_picker_bar_color)));
            updateThumb("#" + Integer.toHexString(typedArrayObtainStyledAttributes.getColor(R$styleable.MAVerticalSeekbar_thumbColor, context.getColor(R$color.gray))));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: MAVerticalSeekbar.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/verticalseekbar/MAVerticalSeekbar$CellPositionInfo;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "start", "F", "getStart", "()F", "end", "getEnd", "snap", "I", "getSnap", "ma-color-picker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final /* data */ class CellPositionInfo {
        private final float end;
        private final int snap;
        private final float start;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CellPositionInfo)) {
                return false;
            }
            CellPositionInfo cellPositionInfo = (CellPositionInfo) other;
            return Float.compare(this.start, cellPositionInfo.start) == 0 && Float.compare(this.end, cellPositionInfo.end) == 0 && this.snap == cellPositionInfo.snap;
        }

        public int hashCode() {
            return (((Float.hashCode(this.start) * 31) + Float.hashCode(this.end)) * 31) + Integer.hashCode(this.snap);
        }

        public String toString() {
            return "CellPositionInfo(start=" + this.start + ", end=" + this.end + ", snap=" + this.snap + ")";
        }

        public final int getSnap() {
            return this.snap;
        }
    }

    private final void updateCellPosition(int cellPosition) {
        this.currentCellPosition = cellPosition;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super/*android.view.View*/.onSizeChanged(h, w, oldh, oldw);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected synchronized void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super/*android.view.View*/.onMeasure(heightMeasureSpec, widthMeasureSpec);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        c.rotate(-90.0f);
        c.translate(-getHeight(), 0.0f);
        super.onDraw(c);
    }

    public final void updateThumbWithPosition(String colorString, int position) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        updateCellPosition(position);
        updateThumb(colorString);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateThumb(String colorString) {
        Drawable thumb = getThumb();
        MAColorThumbSelectorDrawable mAColorThumbSelectorDrawable = thumb instanceof MAColorThumbSelectorDrawable ? (MAColorThumbSelectorDrawable) thumb : null;
        if (mAColorThumbSelectorDrawable != null) {
            mAColorThumbSelectorDrawable.setColor(Color.parseColor(colorString));
        }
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) throws UninitializedPropertyAccessException {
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
}
