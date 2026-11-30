package com.disney.wdpro.support.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class LineDividerItemDecoration extends RecyclerView.ItemDecoration {
    protected static final int AVOID_LAST_DIVIDER_ITEM = 1;
    private static final float ROUND_UP_VALUE = 0.5f;
    private List<Integer> NoDividerViewIndexes;
    private int avoidLastDividerItem;
    private LineDividerOrientation lineDividerOrientation;
    private Drawable mDivider;
    private int mExtraPaddingLeftOrTop;
    private int mExtraPaddingRightOrBottom;

    /* JADX INFO: renamed from: com.disney.wdpro.support.widget.LineDividerItemDecoration$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$support$widget$LineDividerItemDecoration$LineDividerOrientation;

        static {
            int[] iArr = new int[LineDividerOrientation.values().length];
            $SwitchMap$com$disney$wdpro$support$widget$LineDividerItemDecoration$LineDividerOrientation = iArr;
            try {
                iArr[LineDividerOrientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$widget$LineDividerItemDecoration$LineDividerOrientation[LineDividerOrientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum LineDividerOrientation {
        VERTICAL,
        HORIZONTAL
    }

    public LineDividerItemDecoration(Context context) {
        this.mExtraPaddingLeftOrTop = 0;
        this.mExtraPaddingRightOrBottom = 0;
        this.avoidLastDividerItem = 1;
        this.lineDividerOrientation = LineDividerOrientation.HORIZONTAL;
        this.NoDividerViewIndexes = new ArrayList();
        this.mDivider = context.getResources().getDrawable(R.drawable.line_divider);
    }

    public LineDividerItemDecoration(Context context, int i, int i2) {
        this.mExtraPaddingLeftOrTop = 0;
        this.mExtraPaddingRightOrBottom = 0;
        this.avoidLastDividerItem = 1;
        this.lineDividerOrientation = LineDividerOrientation.HORIZONTAL;
        this.NoDividerViewIndexes = new ArrayList();
        this.mDivider = context.getResources().getDrawable(R.drawable.line_divider);
        this.mExtraPaddingLeftOrTop = dpToPx(i);
        this.mExtraPaddingRightOrBottom = dpToPx(i2);
    }

    public LineDividerItemDecoration(Context context, int i, int i2, LineDividerOrientation lineDividerOrientation) {
        this(context, i, i2);
        this.lineDividerOrientation = lineDividerOrientation;
    }

    public LineDividerItemDecoration(Context context, int i, int i2, boolean z) {
        this(context, i, i2);
        this.avoidLastDividerItem = !z ? 1 : 0;
    }

    public LineDividerItemDecoration(Context context, LineDividerOrientation lineDividerOrientation) {
        this(context);
        this.lineDividerOrientation = lineDividerOrientation;
    }

    private int dpToPx(int i) {
        return (int) ((i * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    private void drawHorizontalDivider(Canvas canvas, RecyclerView recyclerView) {
        int paddingLeft = recyclerView.getPaddingLeft() + this.mExtraPaddingLeftOrTop;
        int width = (recyclerView.getWidth() - recyclerView.getPaddingRight()) - this.mExtraPaddingRightOrBottom;
        int childCount = recyclerView.getChildCount();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int iFindFirstVisibleItemPosition = layoutManager instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() : 0;
        for (int i = 0; i < childCount - this.avoidLastDividerItem; i++) {
            if (!this.NoDividerViewIndexes.contains(Integer.valueOf(i + iFindFirstVisibleItemPosition))) {
                View childAt = recyclerView.getChildAt(i);
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin + Math.round(ViewCompat.getTranslationY(childAt));
                int intrinsicHeight = this.mDivider.getIntrinsicHeight() + bottom;
                this.mDivider.setVisible(true, false);
                this.mDivider.setBounds(paddingLeft, bottom, width, intrinsicHeight);
                this.mDivider.draw(canvas);
            }
        }
    }

    protected void drawVerticalDivider(Canvas canvas, RecyclerView recyclerView) {
        int paddingTop = recyclerView.getPaddingTop() + this.mExtraPaddingLeftOrTop;
        int height = (recyclerView.getHeight() - recyclerView.getPaddingBottom()) - this.mExtraPaddingRightOrBottom;
        int childCount = recyclerView.getChildCount();
        int i = 0;
        while (i < childCount - 1) {
            View childAt = recyclerView.getChildAt(i);
            i++;
            int right = ((childAt.getRight() + recyclerView.getChildAt(i).getLeft()) / 2) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
            this.mDivider.setBounds(right, paddingTop, this.mDivider.getIntrinsicHeight() + right, height);
            this.mDivider.draw(canvas);
        }
    }

    public Drawable getDivider() {
        return this.mDivider;
    }

    public int getExtraPaddingLeftOrTop() {
        return this.mExtraPaddingLeftOrTop;
    }

    public int getExtraPaddingRightOrBottom() {
        return this.mExtraPaddingRightOrBottom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$support$widget$LineDividerItemDecoration$LineDividerOrientation[this.lineDividerOrientation.ordinal()];
        if (i == 1) {
            drawHorizontalDivider(canvas, recyclerView);
        } else {
            if (i != 2) {
                return;
            }
            drawVerticalDivider(canvas, recyclerView);
        }
    }

    public void setNoDividerViewIndexes(List<Integer> list) {
        this.NoDividerViewIndexes = list;
    }
}
