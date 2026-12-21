package jp.tokyodisneyresort.portalapp.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: FloatLeftLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/FloatLeftLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "widthMeasureSpec", "heightMeasureSpec", "Lza/G;", "onMeasure", "(II)V", "", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FloatLeftLayout extends FrameLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatLeftLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int paddingEnd = (right - left) - getPaddingEnd();
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        int iMax = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                C4448t.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (layoutParams2.getMarginStart() + paddingStart + measuredWidth + layoutParams2.getMarginEnd() > paddingEnd) {
                    paddingStart = getPaddingStart();
                    paddingTop += iMax;
                    iMax = 0;
                }
                int marginStart = paddingStart + layoutParams2.getMarginStart();
                int i11 = measuredWidth + marginStart;
                int i12 = layoutParams2.topMargin + paddingTop;
                childAt.layout(marginStart, i12, i11, i12 + measuredHeight);
                int marginEnd = i11 + layoutParams2.getMarginEnd();
                iMax = Math.max(iMax, measuredHeight + layoutParams2.topMargin + layoutParams2.bottomMargin);
                paddingStart = marginEnd;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ArrayList<View> arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList();
        boolean z10 = (View.MeasureSpec.getMode(widthMeasureSpec) == 1073741824 && View.MeasureSpec.getMode(heightMeasureSpec) == 1073741824) ? false : true;
        int childCount = getChildCount();
        int iCombineMeasuredStates = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, widthMeasureSpec, 0, heightMeasureSpec, 0);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                C4448t.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                if (z10 && (layoutParams2.width == -1 || layoutParams2.height == -1)) {
                    arrayList2.add(childAt);
                }
                arrayList.add(childAt);
            }
        }
        int paddingStart = getPaddingStart() + getPaddingEnd();
        int measuredWidth = 0;
        for (View view : arrayList) {
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            C4448t.d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            measuredWidth += view.getMeasuredWidth() + layoutParams4.getMarginStart() + layoutParams4.getMarginEnd();
        }
        int iResolveSizeAndState = View.resolveSizeAndState(paddingStart + measuredWidth, widthMeasureSpec, iCombineMeasuredStates);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int iMax = 0;
        int i11 = 0;
        for (View view2 : arrayList) {
            ViewGroup.LayoutParams layoutParams5 = view2.getLayoutParams();
            C4448t.d(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
            int measuredWidth2 = view2.getMeasuredWidth() + layoutParams6.getMarginStart() + layoutParams6.getMarginEnd();
            if (i11 + measuredWidth2 > iResolveSizeAndState) {
                paddingTop += iMax;
                iMax = 0;
                i11 = 0;
            }
            i11 += measuredWidth2;
            iMax = Math.max(iMax, view2.getMeasuredHeight() + layoutParams6.topMargin + layoutParams6.bottomMargin);
        }
        int iResolveSizeAndState2 = View.resolveSizeAndState(paddingTop + iMax, heightMeasureSpec, iCombineMeasuredStates << 16);
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
        for (View view3 : arrayList2) {
            ViewGroup.LayoutParams layoutParams7 = view3.getLayoutParams();
            C4448t.d(layoutParams7, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams7;
            view3.measure(marginLayoutParams.width == -1 ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (((iResolveSizeAndState - getPaddingStart()) - getPaddingEnd()) - marginLayoutParams.getMarginStart()) - marginLayoutParams.getMarginEnd()), 1073741824) : ViewGroup.getChildMeasureSpec(widthMeasureSpec, getPaddingStart() + getPaddingEnd() + marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd(), marginLayoutParams.width), marginLayoutParams.height == -1 ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (((iResolveSizeAndState2 - getPaddingTop()) - getPaddingBottom()) - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin), 1073741824) : ViewGroup.getChildMeasureSpec(heightMeasureSpec, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        }
    }
}
