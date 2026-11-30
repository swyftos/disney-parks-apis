package com.disney.wdpro.reservations_linking_ui.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes26.dex */
public class b extends RecyclerView.p {
    private static final int ZERO = 0;
    private final int leftFirstItem;
    private final int left = 0;
    private final int top = 0;
    private final int right = 0;
    private final int bottom = 0;

    public b(int i) {
        this.leftFirstItem = i;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        rect.left = this.left;
        rect.top = this.top;
        rect.right = this.right;
        rect.bottom = this.bottom;
        if (recyclerView.getChildAdapterPosition(view) == 0) {
            rect.left = this.leftFirstItem;
        }
    }
}
