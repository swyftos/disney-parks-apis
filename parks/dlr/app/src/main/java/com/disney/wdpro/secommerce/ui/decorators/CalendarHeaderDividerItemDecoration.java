package com.disney.wdpro.secommerce.ui.decorators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import h70.d;
import h70.e;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class CalendarHeaderDividerItemDecoration extends RecyclerView.p {
    private static final int GRID_SIZE = 7;
    private static final int HEADER_POSITION = 0;
    private final Drawable divider;
    private final int span;
    private final int spanHeader;

    public CalendarHeaderDividerItemDecoration(Context context) {
        this(context, d.margin_normal);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view) % 7;
        int i = this.span;
        int i2 = childAdapterPosition < 6 ? i : 0;
        if (recyclerView.getChildAdapterPosition(view) < 7) {
            i = this.spanHeader;
        }
        rect.left = 0;
        rect.top = 0;
        rect.right = i2;
        rect.bottom = i;
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        View childAt = recyclerView.getChildAt(0);
        if (childAt != null) {
            int bottom = childAt.getBottom();
            this.divider.setBounds(paddingLeft, bottom, width, this.divider.getIntrinsicHeight() + bottom);
            this.divider.draw(canvas);
        }
    }

    public CalendarHeaderDividerItemDecoration(Context context, int i) {
        this.spanHeader = context.getResources().getDimensionPixelOffset(i);
        this.span = context.getResources().getDimensionPixelOffset(d.calendar_month_cell_internal_span);
        this.divider = a.getDrawable(context, e.calendar_divider);
    }
}
