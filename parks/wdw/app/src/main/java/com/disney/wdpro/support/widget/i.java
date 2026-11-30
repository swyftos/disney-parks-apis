package com.disney.wdpro.support.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes12.dex */
public class i extends RecyclerView.p {
    protected static final int AVOID_LAST_DIVIDER_ITEM = 1;
    private static final float ROUND_UP_VALUE = 0.5f;
    public int avoidLastDividerItem;
    private a lineDividerOrientation;
    private final Drawable mDivider;
    private int mExtraPaddingLeftOrTop;
    private int mExtraPaddingRightOrBottom;

    public enum a {
        VERTICAL,
        HORIZONTAL
    }

    public i(Context context) {
        this.mExtraPaddingLeftOrTop = 0;
        this.mExtraPaddingRightOrBottom = 0;
        this.lineDividerOrientation = a.HORIZONTAL;
        this.avoidLastDividerItem = 1;
        this.mDivider = androidx.core.content.a.getDrawable(context, h80.e.line_divider);
    }

    private int dpToPx(int i) {
        return (int) ((i * Resources.getSystem().getDisplayMetrics().density) + ROUND_UP_VALUE);
    }

    public void drawHorizontalDivider(Canvas canvas, RecyclerView recyclerView) {
        int paddingLeft = recyclerView.getPaddingLeft() + this.mExtraPaddingLeftOrTop;
        int width = (recyclerView.getWidth() - recyclerView.getPaddingRight()) - this.mExtraPaddingRightOrBottom;
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount - this.avoidLastDividerItem; i++) {
            View childAt = recyclerView.getChildAt(i);
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).bottomMargin + Math.round(childAt.getTranslationY());
            this.mDivider.setBounds(paddingLeft, bottom, width, this.mDivider.getIntrinsicHeight() + bottom);
            this.mDivider.draw(canvas);
        }
    }

    protected void drawVerticalDivider(Canvas canvas, RecyclerView recyclerView) {
        int paddingTop = recyclerView.getPaddingTop() + this.mExtraPaddingLeftOrTop;
        int height = (recyclerView.getHeight() - recyclerView.getPaddingBottom()) - this.mExtraPaddingRightOrBottom;
        int childCount = recyclerView.getChildCount();
        int i = 0;
        while (i < childCount - 1) {
            View childAt = recyclerView.getChildAt(i);
            i++;
            int right = ((childAt.getRight() + recyclerView.getChildAt(i).getLeft()) / 2) + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).rightMargin;
            this.mDivider.setBounds(right, paddingTop, this.mDivider.getIntrinsicHeight() + right, height);
            this.mDivider.draw(canvas);
        }
    }

    public Drawable getDivider() {
        return this.mDivider;
    }

    public int getExtraPaddingLeftOrTop() {
        return this.mExtraPaddingLeftOrTop;
    }

    public int getExtraPaddingRightOrBottom() {
        return this.mExtraPaddingRightOrBottom;
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        a aVar = this.lineDividerOrientation;
        if (aVar == a.HORIZONTAL) {
            drawHorizontalDivider(canvas, recyclerView);
        } else if (aVar == a.VERTICAL) {
            drawVerticalDivider(canvas, recyclerView);
        }
    }

    public i(Context context, a aVar) {
        this(context);
        this.lineDividerOrientation = aVar;
    }

    public i(Context context, int i, int i2) {
        this.mExtraPaddingLeftOrTop = 0;
        this.mExtraPaddingRightOrBottom = 0;
        this.lineDividerOrientation = a.HORIZONTAL;
        this.avoidLastDividerItem = 1;
        this.mDivider = androidx.core.content.a.getDrawable(context, h80.e.line_divider);
        this.mExtraPaddingLeftOrTop = dpToPx(i);
        this.mExtraPaddingRightOrBottom = dpToPx(i2);
    }

    public i(Context context, int i, int i2, boolean z) {
        this(context, i, i2);
        this.avoidLastDividerItem = !z ? 1 : 0;
    }

    public i(Context context, int i, int i2, a aVar) {
        this(context, i, i2);
        this.lineDividerOrientation = aVar;
    }
}
