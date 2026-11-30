package com.disney.wdpro.dine.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class SimpleDividerItemDecoration extends RecyclerView.p {
    private final int mVerticalSpaceHeight;

    public SimpleDividerItemDecoration(int i) {
        this.mVerticalSpaceHeight = i;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        if (recyclerView.getChildAdapterPosition(view) == 0) {
            rect.left = this.mVerticalSpaceHeight;
        }
        rect.right = this.mVerticalSpaceHeight;
    }
}
