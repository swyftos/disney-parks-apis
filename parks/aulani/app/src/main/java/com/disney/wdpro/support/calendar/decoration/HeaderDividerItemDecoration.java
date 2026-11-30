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
public class HeaderDividerItemDecoration extends RecyclerView.ItemDecoration {
    private static final int GRID_SIZE = 7;
    private static final int HEADER_POSITION = 0;
    private final Drawable divider;
    private final int span;
    private final int spanHeader;

    public HeaderDividerItemDecoration(Context context) {
        this(context, R.dimen.margin_normal);
    }

    public HeaderDividerItemDecoration(Context context, int spanHeaderDimen) {
        this.spanHeader = context.getResources().getDimensionPixelOffset(spanHeaderDimen);
        this.span = context.getResources().getDimensionPixelOffset(R.dimen.calendar_month_cell_internal_span);
        this.divider = ContextCompat.getDrawable(context, R.drawable.calendar_divider);
    }

    public void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        int paddingLeft = parent.getPaddingLeft();
        int width = parent.getWidth() - parent.getPaddingRight();
        View childAt = parent.getChildAt(0);
        if (childAt != null) {
            int bottom = childAt.getBottom();
            this.divider.setBounds(paddingLeft, bottom, width, this.divider.getIntrinsicHeight() + bottom);
            this.divider.draw(c);
        }
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int childAdapterPosition = parent.getChildAdapterPosition(view) % 7;
        int i = this.span;
        int i2 = childAdapterPosition < 6 ? i : 0;
        if (parent.getChildAdapterPosition(view) < 7) {
            i = this.spanHeader;
        }
        outRect.left = 0;
        outRect.top = 0;
        outRect.right = i2;
        outRect.bottom = i;
    }
}
