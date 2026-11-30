package com.disney.wdpro.support.calendar.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class GridDividerItemDecoration extends RecyclerView.ItemDecoration {
    private static final int COLUMN_COUNT = 7;
    private static final int SECOND_ROW = 1;
    private final int cellSpan;
    private final Drawable dividerDrawable;

    public GridDividerItemDecoration(Context context) {
        this(context, R.drawable.line_divider, R.dimen.calendar_month_cell_internal_span);
    }

    public GridDividerItemDecoration(Context context, int dividerDrawableRes, int spanDimenRes) {
        this.dividerDrawable = ContextCompat.getDrawable(context, dividerDrawableRes).mutate();
        this.cellSpan = context.getResources().getDimensionPixelOffset(spanDimenRes);
    }

    public void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        drawHorizontalDivider(c, parent);
        drawVerticalDivider(c, parent);
    }

    private void drawHorizontalDivider(Canvas c, RecyclerView parent) {
        int paddingLeft = parent.getPaddingLeft();
        int width = parent.getWidth() - parent.getPaddingRight();
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i += 7) {
            int bottom = parent.getChildAt(i).getBottom();
            this.dividerDrawable.setBounds(paddingLeft, bottom, width, this.dividerDrawable.getIntrinsicHeight() + bottom);
            this.dividerDrawable.draw(c);
        }
    }

    private void drawVerticalDivider(Canvas c, RecyclerView parent) {
        GridDividerItemDecoration gridDividerItemDecoration;
        Canvas canvas;
        if (parent.getChildCount() <= 7) {
            return;
        }
        int top = parent.getChildAt(7).getTop() - this.cellSpan;
        int height = parent.getHeight() - parent.getPaddingBottom();
        int i = 0;
        while (i < parent.getChildCount()) {
            View childAt = parent.getChildAt(i);
            int i2 = i % 7;
            int i3 = i / 7;
            if (i2 == 0 || (i2 == 6 && i3 == 1)) {
                int left = i2 == 0 ? childAt.getLeft() - this.cellSpan : childAt.getRight();
                this.dividerDrawable.setBounds(left, top, this.cellSpan + left, height);
                this.dividerDrawable.draw(c);
            }
            if (i3 <= 0 || childAt.getVisibility() != 0) {
                gridDividerItemDecoration = this;
                canvas = c;
            } else {
                int top2 = childAt.getTop() - this.dividerDrawable.getIntrinsicHeight();
                int bottom = childAt.getBottom() + this.dividerDrawable.getIntrinsicHeight();
                gridDividerItemDecoration = this;
                Canvas canvas2 = c;
                gridDividerItemDecoration.setLeftBorder(i2, childAt, top2, bottom, canvas2);
                canvas = canvas2;
                gridDividerItemDecoration.setRightBorder(i2, top2, bottom, canvas, gridDividerItemDecoration.dividerDrawable, childAt);
            }
            i++;
            this = gridDividerItemDecoration;
            c = canvas;
        }
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int i = parent.getChildAdapterPosition(view) % 7 < 6 ? this.cellSpan : 0;
        outRect.left = 0;
        outRect.top = 0;
        outRect.right = i;
        outRect.bottom = this.cellSpan;
    }

    private void setLeftBorder(int col, View child, int top, int bottom, Canvas c) {
        if (col > 0) {
            int left = child.getLeft();
            int i = this.cellSpan;
            int i2 = left - i;
            this.dividerDrawable.setBounds(i2, top, i + i2, bottom);
            this.dividerDrawable.draw(c);
        }
    }

    private void setRightBorder(int col, int top, int bottom, Canvas c, Drawable dividerDrawable, View child) {
        if (col < 6) {
            int right = child.getRight();
            dividerDrawable.setBounds(right, top, this.cellSpan + right, bottom);
            dividerDrawable.draw(c);
        }
    }
}
