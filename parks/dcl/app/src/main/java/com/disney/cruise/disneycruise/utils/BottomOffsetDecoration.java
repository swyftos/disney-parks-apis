package com.disney.cruise.disneycruise.utils;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class BottomOffsetDecoration extends RecyclerView.ItemDecoration {
    private int mBottomOffset;

    public BottomOffsetDecoration(int bottomOffset) {
        this.mBottomOffset = bottomOffset;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        super.getItemOffsets(outRect, view, parent, state);
        int childPosition = parent.getChildPosition(view);
        if (state != null && state.getItemCount() > 0 && childPosition == state.getItemCount() - 1) {
            outRect.set(0, 0, 0, this.mBottomOffset);
        } else {
            outRect.set(0, 0, 0, 0);
        }
    }
}
