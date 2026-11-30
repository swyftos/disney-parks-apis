package com.disney.wdpro.support.sticky_header;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class HeaderRenderer {
    public void drawHeader(RecyclerView recyclerView, Canvas canvas, View header, Rect offset) {
        canvas.save();
        if (recyclerView.getLayoutManager().getClipToPadding()) {
            canvas.clipRect(getClipRectForHeader(recyclerView, header));
        }
        canvas.translate(offset.left, offset.top);
        header.draw(canvas);
        canvas.restore();
    }

    private Rect getClipRectForHeader(RecyclerView recyclerView, View header) {
        return new Rect(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), (recyclerView.getWidth() - recyclerView.getPaddingRight()) - DimensionCalculator.getMargins(header).right, recyclerView.getHeight() - recyclerView.getPaddingBottom());
    }
}
