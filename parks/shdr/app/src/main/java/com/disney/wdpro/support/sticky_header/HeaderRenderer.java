package com.disney.wdpro.support.sticky_header;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class HeaderRenderer {
    private Rect getClipRectForHeader(RecyclerView recyclerView, View view) {
        return new Rect(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), (recyclerView.getWidth() - recyclerView.getPaddingRight()) - DimensionCalculator.getMargins(view).right, recyclerView.getHeight() - recyclerView.getPaddingBottom());
    }

    public void drawHeader(RecyclerView recyclerView, Canvas canvas, View view, Rect rect) {
        canvas.save();
        if (recyclerView.getLayoutManager().getClipToPadding()) {
            canvas.clipRect(getClipRectForHeader(recyclerView, view));
        }
        canvas.translate(rect.left, rect.top);
        view.draw(canvas);
        canvas.restore();
    }

    public void drawStack(Canvas canvas, View view, Rect rect, float f) {
        canvas.save();
        canvas.translate(rect.left, rect.top);
        canvas.rotate(f, view.getWidth() / 2, view.getHeight() / 2);
        view.draw(canvas);
        canvas.restore();
    }
}
