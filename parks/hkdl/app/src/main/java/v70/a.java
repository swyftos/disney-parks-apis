package v70;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j70.d;
import j70.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class a extends RecyclerView.p {
    private final Drawable divider;
    private final int span;
    private final int spanHeader;

    public a(Context context) {
        this(context, d.margin_normal);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
        int iX0 = recyclerView.x0(view) % 7;
        int i = this.span;
        int i2 = iX0 < 6 ? i : 0;
        if (recyclerView.x0(view) < 7) {
            i = this.spanHeader;
        }
        rect.left = 0;
        rect.top = 0;
        rect.right = i2;
        rect.bottom = i;
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        View childAt = recyclerView.getChildAt(0);
        if (childAt != null) {
            int bottom = childAt.getBottom();
            this.divider.setBounds(paddingLeft, bottom, width, this.divider.getIntrinsicHeight() + bottom);
            this.divider.draw(canvas);
        }
    }

    public a(Context context, int i) {
        this.spanHeader = context.getResources().getDimensionPixelOffset(i);
        this.span = context.getResources().getDimensionPixelOffset(d.calendar_month_cell_internal_span);
        this.divider = androidx.core.content.a.getDrawable(context, e.calendar_divider);
    }
}
