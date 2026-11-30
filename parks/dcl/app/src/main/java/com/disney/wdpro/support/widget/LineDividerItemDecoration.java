package com.disney.wdpro.support.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R$drawable;

/* JADX INFO: loaded from: classes3.dex */
public class LineDividerItemDecoration extends RecyclerView.ItemDecoration {
    private final Drawable mDivider;
    private int mExtraPaddingLeftOrTop;
    private int mExtraPaddingRightOrBottom;
    private LineDividerOrientation lineDividerOrientation = LineDividerOrientation.HORIZONTAL;
    public int avoidLastDividerItem = 1;

    public enum LineDividerOrientation {
        VERTICAL,
        HORIZONTAL
    }

    public LineDividerItemDecoration(Context context, int paddingLeftOrTop, int paddingRightOrBottom) {
        this.mExtraPaddingLeftOrTop = 0;
        this.mExtraPaddingRightOrBottom = 0;
        this.mDivider = ContextCompat.getDrawable(context, R$drawable.line_divider);
        this.mExtraPaddingLeftOrTop = dpToPx(paddingLeftOrTop);
        this.mExtraPaddingRightOrBottom = dpToPx(paddingRightOrBottom);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        LineDividerOrientation lineDividerOrientation = this.lineDividerOrientation;
        if (lineDividerOrientation == LineDividerOrientation.HORIZONTAL) {
            drawHorizontalDivider(c, parent);
        } else if (lineDividerOrientation == LineDividerOrientation.VERTICAL) {
            drawVerticalDivider(c, parent);
        }
    }

    public void drawHorizontalDivider(Canvas c, RecyclerView parent) {
        int paddingLeft = parent.getPaddingLeft() + this.mExtraPaddingLeftOrTop;
        int width = (parent.getWidth() - parent.getPaddingRight()) - this.mExtraPaddingRightOrBottom;
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount - this.avoidLastDividerItem; i++) {
            View childAt = parent.getChildAt(i);
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin + Math.round(childAt.getTranslationY());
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
            int right = ((childAt.getRight() + parent.getChildAt(i).getLeft()) / 2) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
            this.mDivider.setBounds(right, paddingTop, this.mDivider.getIntrinsicHeight() + right, height);
            this.mDivider.draw(c);
        }
    }

    private int dpToPx(int dp) {
        return (int) ((dp * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }
}
