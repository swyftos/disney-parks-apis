package m80;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import h80.d;
import h80.e;

/* JADX INFO: loaded from: classes12.dex */
public class a extends RecyclerView.p {
    private static final int COLUMN_COUNT = 7;
    private static final int SECOND_ROW = 1;
    private final int cellSpan;
    private final Drawable dividerDrawable;

    public a(Context context) {
        this(context, e.line_divider, d.calendar_month_cell_internal_span);
    }

    private void a(int i, View view, int i2, int i3, Canvas canvas) {
        if (i > 0) {
            int left = view.getLeft();
            int i4 = this.cellSpan;
            int i5 = left - i4;
            this.dividerDrawable.setBounds(i5, i2, i4 + i5, i3);
            this.dividerDrawable.draw(canvas);
        }
    }

    private void b(int i, int i2, int i3, Canvas canvas, Drawable drawable, View view) {
        if (i < 6) {
            int right = view.getRight();
            drawable.setBounds(right, i2, this.cellSpan + right, i3);
            drawable.draw(canvas);
        }
    }

    private void drawHorizontalDivider(Canvas canvas, RecyclerView recyclerView) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i += COLUMN_COUNT) {
            int bottom = recyclerView.getChildAt(i).getBottom();
            this.dividerDrawable.setBounds(paddingLeft, bottom, width, this.dividerDrawable.getIntrinsicHeight() + bottom);
            this.dividerDrawable.draw(canvas);
        }
    }

    private void drawVerticalDivider(Canvas canvas, RecyclerView recyclerView) {
        a aVar;
        Canvas canvas2;
        if (recyclerView.getChildCount() <= COLUMN_COUNT) {
            return;
        }
        int top = recyclerView.getChildAt(COLUMN_COUNT).getTop() - this.cellSpan;
        int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
        int i = 0;
        while (i < recyclerView.getChildCount()) {
            View childAt = recyclerView.getChildAt(i);
            int i2 = i % COLUMN_COUNT;
            int i3 = i / COLUMN_COUNT;
            if (i2 == 0 || (i2 == 6 && i3 == 1)) {
                int left = i2 == 0 ? childAt.getLeft() - this.cellSpan : childAt.getRight();
                this.dividerDrawable.setBounds(left, top, this.cellSpan + left, height);
                this.dividerDrawable.draw(canvas);
            }
            if (i3 <= 0 || childAt.getVisibility() != 0) {
                aVar = this;
                canvas2 = canvas;
            } else {
                int top2 = childAt.getTop() - this.dividerDrawable.getIntrinsicHeight();
                int bottom = childAt.getBottom() + this.dividerDrawable.getIntrinsicHeight();
                aVar = this;
                Canvas canvas3 = canvas;
                aVar.a(i2, childAt, top2, bottom, canvas3);
                canvas2 = canvas3;
                aVar.b(i2, top2, bottom, canvas2, aVar.dividerDrawable, childAt);
            }
            i++;
            this = aVar;
            canvas = canvas2;
        }
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        int i = recyclerView.getChildAdapterPosition(view) % COLUMN_COUNT < 6 ? this.cellSpan : 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = i;
        rect.bottom = this.cellSpan;
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        drawHorizontalDivider(canvas, recyclerView);
        drawVerticalDivider(canvas, recyclerView);
    }

    public a(Context context, int i, int i2) {
        this.dividerDrawable = androidx.core.content.a.getDrawable(context, i).mutate();
        this.cellSpan = context.getResources().getDimensionPixelOffset(i2);
    }
}
