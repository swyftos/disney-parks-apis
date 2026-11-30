package com.disney.wdpro.myplanrevamp.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.myplanrevamp.model.AddInterestedFinderItemModel;
import com.disney.wdpro.support.R;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MyPlanListItemDecoration extends RecyclerView.ItemDecoration {
    private final List<AddInterestedFinderItemModel> groupEntities;
    private final Paint layoutPaint;
    private final int stickyHeight;
    private final int stickyLeftPadding;
    private final int stickyMarginRight;
    private final Paint textPaint;
    private final Rect textRect;

    public static class Builder {
        private Context context;
        private int stickyBackgroundColor;
        private int stickyFontColor;
        private int stickyFontSize;
        private int stickyHeight;
        private int stickyLeftPadding = -1;
        private int stickyMarginRight = -1;

        public Builder(Context context) {
            this.context = context;
        }

        private int dip2px(int i) {
            return (int) TypedValue.applyDimension(1, i, this.context.getResources().getDisplayMetrics());
        }

        private int sp2px(int i) {
            return (int) (i * this.context.getResources().getDisplayMetrics().scaledDensity);
        }

        public MyPlanListItemDecoration create(List<AddInterestedFinderItemModel> list) {
            if (this.stickyLeftPadding == -1) {
                this.stickyLeftPadding = dip2px(12);
            }
            if (this.stickyMarginRight == -1) {
                this.stickyMarginRight = dip2px(14);
            }
            if (this.stickyHeight == 0) {
                this.stickyHeight = dip2px(44);
            }
            if (this.stickyFontSize == 0) {
                this.stickyFontSize = sp2px(12);
            }
            if (this.stickyFontColor == 0) {
                this.stickyFontColor = this.context.getColor(R.color.shdr_mulan_gray_eighty);
            }
            if (this.stickyBackgroundColor == 0) {
                this.stickyBackgroundColor = -1;
            }
            return new MyPlanListItemDecoration(this.stickyLeftPadding, this.stickyMarginRight, this.stickyHeight, this.stickyFontSize, this.stickyFontColor, this.stickyBackgroundColor, list);
        }

        public Builder setStickyBackgroundColor(int i) {
            this.stickyBackgroundColor = i;
            return this;
        }

        public Builder setStickyFontColor(int i) {
            this.stickyFontColor = i;
            return this;
        }

        public Builder setStickyFontSize(int i) {
            this.stickyFontSize = i;
            return this;
        }

        public Builder setStickyHeight(int i) {
            this.stickyHeight = i;
            return this;
        }

        public Builder setStickyLeftPadding(int i) {
            this.stickyLeftPadding = i;
            return this;
        }

        public Builder setStickyMarginRight(int i) {
            this.stickyMarginRight = i;
            return this;
        }
    }

    protected MyPlanListItemDecoration(int i, int i2, int i3, int i4, int i5, int i6, List<AddInterestedFinderItemModel> list) {
        Paint paint = new Paint(5);
        this.layoutPaint = paint;
        Paint paint2 = new Paint(5);
        this.textPaint = paint2;
        this.textRect = new Rect();
        paint.setColor(i6);
        paint.setStyle(Paint.Style.FILL);
        this.stickyHeight = i3;
        this.stickyLeftPadding = i;
        this.stickyMarginRight = i2;
        this.groupEntities = list;
        paint2.setColor(i5);
        paint2.setTextSize(i4);
        paint2.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        List<AddInterestedFinderItemModel> list = this.groupEntities;
        if (list == null || list.size() == 0) {
            return;
        }
        if (childAdapterPosition == 0) {
            rect.set(0, this.stickyHeight, 0, 0);
        } else {
            if (this.groupEntities.get(childAdapterPosition).getGroupKey().equals(this.groupEntities.get(childAdapterPosition - 1).getGroupKey())) {
                return;
            }
            rect.set(0, this.stickyHeight, 0, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        List<AddInterestedFinderItemModel> list = this.groupEntities;
        if (list == null || list.size() == 0) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            int viewLayoutPosition = ((RecyclerView.LayoutParams) childAt.getLayoutParams()).getViewLayoutPosition();
            this.textPaint.getTextBounds(this.groupEntities.get(viewLayoutPosition).getGroupKey(), 0, this.groupEntities.get(viewLayoutPosition).getGroupKey().length(), this.textRect);
            if (viewLayoutPosition == 0) {
                canvas.drawRect(new Rect(0, 0, childAt.getRight() - this.stickyMarginRight, this.stickyHeight), this.layoutPaint);
                canvas.drawText(this.groupEntities.get(viewLayoutPosition).getGroupKey(), this.stickyLeftPadding, (this.stickyHeight + this.textRect.height()) / 2, this.textPaint);
            } else if (!this.groupEntities.get(viewLayoutPosition).getGroupKey().equals(this.groupEntities.get(viewLayoutPosition - 1).getGroupKey())) {
                canvas.drawRect(new Rect(0, childAt.getTop() - this.stickyHeight, childAt.getRight() - this.stickyMarginRight, childAt.getTop()), this.layoutPaint);
                canvas.drawText(this.groupEntities.get(viewLayoutPosition).getGroupKey(), this.stickyLeftPadding, (childAt.getTop() - (this.stickyHeight / 2)) + (this.textRect.height() / 2), this.textPaint);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDrawOver(canvas, recyclerView, state);
        List<AddInterestedFinderItemModel> list = this.groupEntities;
        if (list == null || list.size() == 0 || recyclerView.getLayoutManager() == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
        if (recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition) == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
        Objects.requireNonNull(viewHolderFindViewHolderForAdapterPosition);
        View view = viewHolderFindViewHolderForAdapterPosition.itemView;
        if (iFindFirstVisibleItemPosition < this.groupEntities.size() - 1 && !this.groupEntities.get(iFindFirstVisibleItemPosition).getGroupKey().equals(this.groupEntities.get(iFindFirstVisibleItemPosition + 1).getGroupKey()) && view.getTop() + view.getHeight() < this.stickyHeight) {
            canvas.translate(0.0f, (view.getTop() + view.getHeight()) - this.stickyHeight);
        }
        this.textPaint.getTextBounds(this.groupEntities.get(iFindFirstVisibleItemPosition).getGroupKey(), 0, this.groupEntities.get(iFindFirstVisibleItemPosition).getGroupKey().length(), this.textRect);
        canvas.drawRect(new Rect(0, 0, view.getRight() - this.stickyMarginRight, this.stickyHeight), this.layoutPaint);
        canvas.drawText(this.groupEntities.get(iFindFirstVisibleItemPosition).getGroupKey(), this.stickyLeftPadding, (this.stickyHeight / 2) + (this.textRect.height() / 2), this.textPaint);
    }
}
