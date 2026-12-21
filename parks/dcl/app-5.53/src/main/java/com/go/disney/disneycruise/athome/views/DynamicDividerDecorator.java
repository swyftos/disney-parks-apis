package com.go.disney.disneycruise.athome.views;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DynamicDividerDecorator extends RecyclerView.ItemDecoration {
    static final int BOTTOM = 3;
    static final int DIVIDER = 4;
    static final int END = 2;
    static final int START = 0;
    static final int TOP = 1;
    private Map<Integer, Integer> items;

    private DynamicDividerDecorator(Map<Integer, Integer> items) {
        this.items = items;
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        super.getItemOffsets(outRect, view, parent, state);
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition == -1) {
            return;
        }
        int itemViewType = parent.getAdapter().getItemViewType(childAdapterPosition);
        int iIntValue = this.items.get(0).intValue();
        int iIntValue2 = this.items.get(2).intValue();
        int iIntValue3 = this.items.get(4).intValue();
        boolean z = childAdapterPosition == 0;
        boolean z2 = childAdapterPosition == parent.getAdapter().getItemCount() - 1;
        if (!z && !z2) {
            if (this.items.containsKey(Integer.valueOf(itemViewType))) {
                setViewTypeOffset(outRect, itemViewType, iIntValue, iIntValue2);
                return;
            }
            outRect.top = iIntValue3;
            outRect.left = iIntValue;
            outRect.right = iIntValue2;
            return;
        }
        if (!this.items.containsKey(Integer.valueOf(itemViewType))) {
            if (childAdapterPosition == 0) {
                outRect.top = this.items.get(1).intValue();
            } else {
                outRect.top = iIntValue3;
                outRect.bottom = this.items.get(3).intValue();
            }
            outRect.left = iIntValue;
            outRect.right = iIntValue2;
            return;
        }
        if (z) {
            if (this.items.containsKey(1)) {
                outRect.top = this.items.get(1).intValue();
            } else {
                setViewTypeOffset(outRect, itemViewType, iIntValue, iIntValue2);
            }
        }
        if (z2) {
            outRect.bottom = this.items.get(3).intValue();
        }
    }

    private void setViewTypeOffset(Rect outRect, int viewType, int start, int end) {
        outRect.top = this.items.get(Integer.valueOf(viewType)).intValue();
        Integer num = this.items.get(getKey(viewType, 0));
        if (num != null) {
            outRect.left = num.intValue();
        } else {
            outRect.left = start;
        }
        Integer num2 = this.items.get(getKey(viewType, 2));
        if (num2 != null) {
            outRect.right = num2.intValue();
        } else {
            outRect.right = end;
        }
    }

    public static class Builder {
        private AtHomeAnalytics atHomeAnalytics;
        private Context context;
        private Map<Integer, Integer> items = new HashMap();

        public Builder(Context context, AtHomeAnalytics atHomeAnalytics) {
            this.context = context;
            this.atHomeAnalytics = atHomeAnalytics;
            loadDefault();
        }

        private void loadDefault() {
            start(R.dimen.margin_normal);
            end(R.dimen.margin_normal);
            bottom(R.dimen.margin_normal);
            divider(R.dimen.margin_normal);
        }

        public Builder viewType(int viewType, int t, int l, int r) {
            this.items.put(Integer.valueOf(viewType), Integer.valueOf(toPx(t)));
            this.items.put(DynamicDividerDecorator.getKey(viewType, 0), Integer.valueOf(toPx(l)));
            this.items.put(DynamicDividerDecorator.getKey(viewType, 2), Integer.valueOf(toPx(r)));
            return this;
        }

        public Builder viewType(int viewType, int t) {
            this.items.put(Integer.valueOf(viewType), Integer.valueOf(toPx(t)));
            return this;
        }

        public Builder start(int margin) {
            this.items.put(0, Integer.valueOf(toPx(margin)));
            return this;
        }

        public Builder end(int margin) {
            this.items.put(2, Integer.valueOf(toPx(margin)));
            return this;
        }

        public Builder top(int margin) {
            this.items.put(1, Integer.valueOf(toPx(margin)));
            return this;
        }

        public Builder bottom(int margin) {
            this.items.put(3, Integer.valueOf(toPx(margin)));
            return this;
        }

        public Builder divider(int margin) {
            this.items.put(4, Integer.valueOf(toPx(margin)));
            return this;
        }

        public DynamicDividerDecorator build() {
            this.context = null;
            return new DynamicDividerDecorator(this.items);
        }

        private int toPx(int id) {
            try {
                return this.context.getResources().getDimensionPixelOffset(id);
            } catch (Resources.NotFoundException e) {
                this.atHomeAnalytics.recordHandledException(e);
                return 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Integer getKey(int viewType, int pos) {
        return Integer.valueOf(Integer.parseInt("" + viewType + pos));
    }
}
