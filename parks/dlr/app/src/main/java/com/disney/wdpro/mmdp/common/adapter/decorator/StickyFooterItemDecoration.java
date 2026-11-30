package com.disney.wdpro.mmdp.common.adapter.decorator;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public class StickyFooterItemDecoration extends RecyclerView.p {
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        int i;
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (recyclerView.getChildCount() <= 0 || adapter.getItemCount() <= 0 || recyclerView.getChildAdapterPosition(view) != adapter.getItemCount() - 1 || adapter.getItemViewType(recyclerView.getChildAdapterPosition(view)) != 204) {
            return;
        }
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), recyclerView.getPaddingLeft() + recyclerView.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 0), recyclerView.getPaddingTop() + recyclerView.getPaddingBottom(), view.getLayoutParams().height));
        View childAt = recyclerView.getChildAt(recyclerView.getChildCount() - 2);
        if (childAt == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        int bottom = childAt.getBottom() + (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : 0);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            i = marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
        } else {
            i = 0;
        }
        int height = recyclerView.getHeight() - (view.getMeasuredHeight() + i);
        if (bottom < height) {
            rect.top = Math.max((height - bottom) - recyclerView.computeVerticalScrollOffset(), 0);
        }
    }
}
