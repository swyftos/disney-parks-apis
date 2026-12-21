package com.disney.cruise.disneycruise.utils;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class BottomOffsetDecoration extends RecyclerView.ItemDecoration {
    private int mBottomOffset;

    public BottomOffsetDecoration(int bottomOffset) {
        this.mBottomOffset = bottomOffset;
    }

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
