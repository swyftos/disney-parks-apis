package q70;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.widget.i;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class a extends i {
    public a(Context context) {
        super(context, i.a.VERTICAL);
    }

    @Override // com.disney.wdpro.support.widget.i
    protected void drawVerticalDivider(Canvas canvas, RecyclerView recyclerView) {
        int paddingTop = recyclerView.getPaddingTop() + c();
        int height = (recyclerView.getHeight() - recyclerView.getPaddingBottom()) - d();
        int childCount = recyclerView.getChildCount();
        int i = 0;
        while (i < childCount - 1) {
            View childAt = recyclerView.getChildAt(i);
            i++;
            int right = (childAt.getRight() + recyclerView.getChildAt(i).getLeft()) / 2;
            b().setBounds(right, paddingTop, b().getIntrinsicWidth() + right, height);
            b().draw(canvas);
        }
    }
}
