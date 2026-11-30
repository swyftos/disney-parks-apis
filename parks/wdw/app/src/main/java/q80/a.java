package q80;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.widget.i;

/* JADX INFO: loaded from: classes12.dex */
public class a extends i {
    public a(Context context) {
        super(context, i.a.VERTICAL);
    }

    @Override // com.disney.wdpro.support.widget.i
    protected void drawVerticalDivider(Canvas canvas, RecyclerView recyclerView) {
        int paddingTop = recyclerView.getPaddingTop() + getExtraPaddingLeftOrTop();
        int height = (recyclerView.getHeight() - recyclerView.getPaddingBottom()) - getExtraPaddingRightOrBottom();
        int childCount = recyclerView.getChildCount();
        int i = 0;
        while (i < childCount - 1) {
            View childAt = recyclerView.getChildAt(i);
            i++;
            int right = (childAt.getRight() + recyclerView.getChildAt(i).getLeft()) / 2;
            getDivider().setBounds(right, paddingTop, getDivider().getIntrinsicWidth() + right, height);
            getDivider().draw(canvas);
        }
    }
}
