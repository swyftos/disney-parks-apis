package j00;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import rx.c;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class a extends RecyclerView.p {
    private final int firstModifierTopPadding;

    public a(Resources resources) {
        this.firstModifierTopPadding = resources.getDimensionPixelOffset(c.margin_normal);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
        int iX0;
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter == null || (iX0 = recyclerView.x0(view)) == 0 || iX0 == -1 || adapter.getItemViewType(iX0) != 2012 || adapter.getItemViewType(iX0 - 1) != 2010) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), this.firstModifierTopPadding, view.getPaddingRight(), view.getPaddingBottom());
    }
}
