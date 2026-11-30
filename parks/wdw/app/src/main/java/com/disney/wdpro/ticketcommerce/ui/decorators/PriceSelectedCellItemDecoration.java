package com.disney.wdpro.ticketcommerce.ui.decorators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.animators.PriceSelectedScaleItemAnimator;

/* JADX INFO: loaded from: classes28.dex */
public class PriceSelectedCellItemDecoration extends RecyclerView.p {
    private final int minBorderSize;

    public PriceSelectedCellItemDecoration(Context context) {
        this.minBorderSize = context.getResources().getDimensionPixelSize(R.dimen.calendar_month_selected_min_border);
    }

    private void drawSelectedBackground(Canvas canvas, View view) {
        int right = view.getRight();
        int bottom = view.getBottom();
        int width = ((int) ((view.getWidth() * view.getScaleX()) - view.getWidth())) / 2;
        int height = ((int) ((view.getHeight() * view.getScaleY()) - view.getHeight())) / 2;
        int left = view.getLeft() - width;
        int top = view.getTop() - height;
        int right2 = view.getRight() + width;
        int bottom2 = view.getBottom() + height;
        Drawable borderDrawable = getBorderDrawable(view);
        int iMin = Math.min(this.minBorderSize, bottom2 - bottom);
        int i = left - 1;
        int i2 = left + iMin;
        borderDrawable.setBounds(i, top, i2, bottom2);
        borderDrawable.draw(canvas);
        int i3 = top + iMin;
        borderDrawable.setBounds(left, top, right2, i3);
        borderDrawable.draw(canvas);
        int i4 = right2 - iMin;
        int i5 = right2 + 1;
        int i6 = bottom2 + 1;
        borderDrawable.setBounds(i4, top + 1, i5, i6);
        borderDrawable.draw(canvas);
        int i7 = bottom2 - iMin;
        borderDrawable.setBounds(i, i7, i5, i6);
        borderDrawable.draw(canvas);
        Drawable backgroundDrawable = getBackgroundDrawable(view);
        backgroundDrawable.setBounds(right, i3, i4, i7);
        backgroundDrawable.draw(canvas);
        backgroundDrawable.setBounds(i2 - 1, bottom, i4, i7);
        backgroundDrawable.draw(canvas);
    }

    private Drawable getBackgroundDrawable(View view) {
        return view.getBackground() instanceof ColorDrawable ? view.getBackground().getConstantState().newDrawable() : new ColorDrawable(a.getColor(view.getContext(), R.color.dark_blue));
    }

    private Drawable getBorderDrawable(View view) {
        Object tag = view.getTag(R.id.tag_calendar_selected_cell_border_color);
        return tag == null ? getBackgroundDrawable(view) : new ColorDrawable(((Integer) tag).intValue());
    }

    private View getSelectedView(RecyclerView recyclerView) {
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt.isSelected() && childAt.getVisibility() == 0) {
                return childAt;
            }
        }
        return null;
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.onDrawOver(canvas, recyclerView, c0Var);
        if (recyclerView.getItemAnimator() instanceof PriceSelectedScaleItemAnimator) {
            recyclerView.getItemAnimator().setRecyclerView(recyclerView);
        }
        View selectedView = getSelectedView(recyclerView);
        if (selectedView != null) {
            drawSelectedBackground(canvas, selectedView);
        }
    }
}
