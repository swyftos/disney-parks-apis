package com.disney.wdpro.mstemplate.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.baidu.location.LocationConst;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000eJ\u0006\u0010\u0015\u001a\u00020\u000eJ\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0014J\u0018\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002R\u000e\u0010\n\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/mstemplate/view/DynamicSizingTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "minWidthDp", "fixedWidthDp", "minPaddingDp", "currentMinWidthMode", "Lcom/disney/wdpro/mstemplate/view/DynamicSizingTextView$MinWidthMode;", "actualMinWidthDp", "getActualMinWidthDp", "()I", "setMinWidthMode", "", "mode", "getMinWidthMode", "customMinWidth", "ELLIPSIS_STRING", "", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "resolveWidth", "desiredWidth", "MinWidthMode", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DynamicSizingTextView extends AppCompatTextView {
    private final String ELLIPSIS_STRING;
    private MinWidthMode currentMinWidthMode;
    private int customMinWidth;
    private final int fixedWidthDp;
    private final int minPaddingDp;
    private final int minWidthDp;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/mstemplate/view/DynamicSizingTextView$MinWidthMode;", "", "<init>", "(Ljava/lang/String;I)V", "MODE_80DP", "MODE_112DP", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum MinWidthMode {
        MODE_80DP,
        MODE_112DP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MinWidthMode.values().length];
            try {
                iArr[MinWidthMode.MODE_80DP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MinWidthMode.MODE_112DP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DynamicSizingTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DynamicSizingTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicSizingTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.minWidthDp = 80;
        this.fixedWidthDp = LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
        this.minPaddingDp = 16;
        MinWidthMode minWidthMode = MinWidthMode.MODE_80DP;
        this.currentMinWidthMode = minWidthMode;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DynamicSizingTextView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.DynamicSizingTextView_minWidthMode, 0);
            if (i2 != 0 && i2 == 1) {
                minWidthMode = MinWidthMode.MODE_112DP;
            }
            this.currentMinWidthMode = minWidthMode;
            typedArrayObtainStyledAttributes.recycle();
        }
        setMinimumWidth(ExtendedKt.dpToPx(getActualMinWidthDp()));
        this.ELLIPSIS_STRING = "...";
    }

    public /* synthetic */ DynamicSizingTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final int getActualMinWidthDp() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.currentMinWidthMode.ordinal()];
        if (i == 1) {
            return this.minWidthDp;
        }
        if (i == 2) {
            return this.fixedWidthDp;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int resolveWidth(int widthMeasureSpec, int desiredWidth) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? desiredWidth : size;
        }
        return Math.min(size, desiredWidth);
    }

    /* JADX INFO: renamed from: getMinWidthMode, reason: from getter */
    public final MinWidthMode getCurrentMinWidthMode() {
        return this.currentMinWidthMode;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        TextPaint paint = getPaint();
        int iResolveWidth = resolveWidth(widthMeasureSpec, Math.max(((int) paint.measureText(getText().toString())) + getPaddingLeft() + getPaddingRight() + ((getEllipsize() == null || getMaxLines() < 1) ? 0 : (int) paint.measureText(this.ELLIPSIS_STRING)), Math.max(getSuggestedMinimumWidth(), this.customMinWidth)));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iResolveWidth, 1073741824);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        if (paddingLeft < ExtendedKt.dpToPx(this.minPaddingDp)) {
            paddingLeft = ExtendedKt.dpToPx(this.minPaddingDp);
        }
        if (paddingRight < ExtendedKt.dpToPx(this.minPaddingDp)) {
            paddingRight = ExtendedKt.dpToPx(this.minPaddingDp);
        }
        setPadding(paddingLeft, getPaddingTop(), paddingRight, getPaddingBottom());
        super.onMeasure(iMakeMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(iResolveWidth, getMeasuredHeight());
    }

    public final void setMinWidthMode(MinWidthMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.currentMinWidthMode = mode;
        setMinimumWidth(ExtendedKt.dpToPx(getActualMinWidthDp()));
        requestLayout();
    }
}
