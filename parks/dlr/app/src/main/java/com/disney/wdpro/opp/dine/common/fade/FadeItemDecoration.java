package com.disney.wdpro.opp.dine.common.fade;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.n1;
import h70.e;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class FadeItemDecoration extends RecyclerView.p {
    private final RecyclerView.h adapter;
    private final Drawable opacityDrawable;
    private final List<Integer> positionsWithoutFadeEffect;

    public FadeItemDecoration(Context context, RecyclerView.h hVar, List<Integer> list) {
        this(context, hVar, list, e.default_opacity_shape_container);
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        if (recyclerView.getChildCount() <= 0 || this.adapter.getItemCount() <= 0) {
            return;
        }
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            if (childAdapterPosition != -1 && !this.positionsWithoutFadeEffect.contains(Integer.valueOf(childAdapterPosition))) {
                this.opacityDrawable.setBounds(paddingLeft, childAt.getTop() - ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin, width, childAt.getBottom());
                this.opacityDrawable.draw(canvas);
            }
        }
    }

    public FadeItemDecoration(Context context, RecyclerView.h hVar, List<Integer> list, int i) {
        this.adapter = hVar;
        this.opacityDrawable = a.getDrawable(context, i);
        this.positionsWithoutFadeEffect = list == null ? n1.i() : list;
    }
}
