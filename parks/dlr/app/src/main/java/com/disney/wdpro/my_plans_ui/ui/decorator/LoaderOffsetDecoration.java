package com.disney.wdpro.my_plans_ui.ui.decorator;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class LoaderOffsetDecoration extends BaseOffsetDecoration {
    public LoaderOffsetDecoration(Context context, int i, int i2, int i3, int i4) {
        super(context, i, i2, i3, i4);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
        if (childLayoutPosition < 0 || childLayoutPosition >= recyclerView.getAdapter().getItemCount() || 5021 != recyclerView.getAdapter().getItemViewType(childLayoutPosition)) {
            return;
        }
        rect.set(this.leftOffset, this.topOffset, this.rightOffset, this.bottomOffset);
    }
}
