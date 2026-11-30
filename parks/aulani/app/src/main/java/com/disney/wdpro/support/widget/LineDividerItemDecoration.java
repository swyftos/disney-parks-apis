package com.disney.wdpro.support.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class LineDividerItemDecoration extends RecyclerView.ItemDecoration {
    protected static final int AVOID_LAST_DIVIDER_ITEM = 1;
    private static final float ROUND_UP_VALUE = 0.5f;
    public int avoidLastDividerItem;
    private LineDividerOrientation lineDividerOrientation;
    private final Drawable mDivider;
    private int mExtraPaddingLeftOrTop;
    private int mExtraPaddingRightOrBottom;

    public enum LineDividerOrientation {
        VERTICAL,
        HORIZONTAL
    }

    public LineDividerItemDecoration(Context context) {
        this.mExtraPaddingLeftOrTop = 0;
        this.mExtraPaddingRightOrBottom = 0;
        this.lineDividerOrientation = LineDividerOrientation.HORIZONTAL;
        this.avoidLastDividerItem = 1;
        this.mDivider = ContextCompat.getDrawable(context, R.drawable.line_divider);
    }

    public LineDividerItemDecoration(Context context, LineDividerOrientation lineDividerOrientation) {
        this(context);
        this.lineDividerOrientation = lineDividerOrientation;
    }

    public LineDividerItemDecoration(Context context, int paddingLeftOrTop, int paddingRightOrBottom) {
        this.mExtraPaddingLeftOrTop = 0;
        this.mExtraPaddingRightOrBottom = 0;
        this.lineDividerOrientation = LineDividerOrientation.HORIZONTAL;
        this.avoidLastDividerItem = 1;
        this.mDivider = ContextCompat.getDrawable(context, R.drawable.line_divider);
        this.mExtraPaddingLeftOrTop = dpToPx(paddingLeftOrTop);
        this.mExtraPaddingRightOrBottom = dpToPx(paddingRightOrBottom);
    }

    public LineDividerItemDecoration(Context context, int i, int i2, boolean z) {
        this(context, i, i2);
        this.avoidLastDividerItem = !z ? 1 : 0;
    }

    public LineDividerItemDecoration(Context context, int paddingLeftOrTop, int paddingRightOrBottom, LineDividerOrientation lineDividerOrientation) {
        this(context, paddingLeftOrTop, paddingRightOrBottom);
        this.lineDividerOrientation = lineDividerOrientation;
    }

    public void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        if (this.lineDividerOrientation == LineDividerOrientation.HORIZONTAL) {
            drawHorizontalDivider(c, parent);
        } else if (this.lineDividerOrientation == LineDividerOrientation.VERTICAL) {
            drawVerticalDivider(c, parent);
        }
    }

    public void drawHorizontalDivider(Canvas c, RecyclerView parent) {
        int paddingLeft = parent.getPaddingLeft() + this.mExtraPaddingLeftOrTop;
        int width = (parent.getWidth() - parent.getPaddingRight()) - this.mExtraPaddingRightOrBottom;
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount - this.avoidLastDividerItem; i++) {
            View childAt = parent.getChildAt(i);
            int bottom = childAt.getBottom() + childAt.getLayoutParams().bottomMargin + Math.round(childAt.getTranslationY());
            this.mDivider.setBounds(paddingLeft, bottom, width, this.mDivider.getIntrinsicHeight() + bottom);
            this.mDivider.draw(c);
        }
    }

    protected void drawVerticalDivider(Canvas c, RecyclerView parent) {
        int paddingTop = parent.getPaddingTop() + this.mExtraPaddingLeftOrTop;
        int height = (parent.getHeight() - parent.getPaddingBottom()) - this.mExtraPaddingRightOrBottom;
        int childCount = parent.getChildCount();
        int i = 0;
        while (i < childCount - 1) {
            View childAt = parent.getChildAt(i);
            i++;
            int right = ((childAt.getRight() + parent.getChildAt(i).getLeft()) / 2) + childAt.getLayoutParams().rightMargin;
            this.mDivider.setBounds(right, paddingTop, this.mDivider.getIntrinsicHeight() + right, height);
            this.mDivider.draw(c);
        }
    }

    private int dpToPx(int dp) {
        return (int) ((dp * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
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
}
