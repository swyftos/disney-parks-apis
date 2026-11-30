package com.disney.wdpro.support.recyclerview.fade;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.google.common.collect.Lists;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class FadeItemDecoration extends RecyclerView.ItemDecoration {
    private final RecyclerView.Adapter adapter;
    private final Drawable opacityDrawable;
    private final List<Integer> positionsWithoutFadeEffect;

    public FadeItemDecoration(Context context, RecyclerView.Adapter adapter, List<Integer> positionsWithoutFadeEffect) {
        this(context, adapter, positionsWithoutFadeEffect, R.drawable.default_opacity_shape_container);
    }

    public FadeItemDecoration(Context context, RecyclerView.Adapter adapter, List<Integer> positionsWithoutFadeEffect, int opacityDrawableRes) {
        this.adapter = adapter;
        this.opacityDrawable = ContextCompat.getDrawable(context, opacityDrawableRes);
        this.positionsWithoutFadeEffect = positionsWithoutFadeEffect == null ? Lists.newArrayList() : positionsWithoutFadeEffect;
    }

    public void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        if (parent.getChildCount() <= 0 || this.adapter.getItemCount() <= 0) {
            return;
        }
        int paddingLeft = parent.getPaddingLeft();
        int width = parent.getWidth() - parent.getPaddingRight();
        for (int i = 0; i < parent.getChildCount(); i++) {
            View childAt = parent.getChildAt(i);
            int childAdapterPosition = parent.getChildAdapterPosition(childAt);
            if (childAdapterPosition != -1 && !this.positionsWithoutFadeEffect.contains(Integer.valueOf(childAdapterPosition))) {
                RecyclerView.LayoutParams layoutParams = childAt.getLayoutParams();
                this.opacityDrawable.setBounds(paddingLeft, childAt.getTop() - layoutParams.topMargin, width, childAt.getBottom() + layoutParams.bottomMargin);
                this.opacityDrawable.draw(c);
            }
        }
    }
}
