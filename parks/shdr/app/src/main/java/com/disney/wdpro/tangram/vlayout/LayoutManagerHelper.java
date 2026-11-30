package com.disney.wdpro.tangram.vlayout;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface LayoutManagerHelper {
    void addBackgroundView(View view, boolean z);

    void addChildView(VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, View view);

    void addChildView(VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, View view, int i);

    void addOffFlowView(View view, boolean z);

    View findViewByPosition(int i);

    View generateLayoutView();

    View getChildAt(int i);

    int getChildCount();

    int getChildMeasureSpec(int i, int i2, boolean z);

    RecyclerView.ViewHolder getChildViewHolder(View view);

    int getContentHeight();

    int getContentWidth();

    int getDecoratedBottom(View view);

    int getDecoratedLeft(View view);

    int getDecoratedRight(View view);

    int getDecoratedTop(View view);

    OrientationHelperEx getMainOrientationHelper();

    int getOrientation();

    int getPaddingBottom();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingTop();

    int getPosition(View view);

    RecyclerView getRecyclerView();

    boolean getReverseLayout();

    void hideView(View view);

    boolean isDoLayoutRTL();

    boolean isEnableMarginOverLap();

    void layoutChildWithMargins(View view, int i, int i2, int i3, int i4);

    void measureChild(View view, int i, int i2);

    void measureChildWithMargins(View view, int i, int i2);

    void removeChildView(View view);

    void showView(View view);
}
