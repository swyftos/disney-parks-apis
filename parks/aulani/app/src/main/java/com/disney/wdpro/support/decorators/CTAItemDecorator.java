package com.disney.wdpro.support.decorators;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.widget.LineDividerItemDecoration;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CTAItemDecorator extends LineDividerItemDecoration {
    public CTAItemDecorator(Context context) {
        super(context, LineDividerItemDecoration.LineDividerOrientation.VERTICAL);
    }

    @Override // com.disney.wdpro.support.widget.LineDividerItemDecoration
    protected void drawVerticalDivider(Canvas c, RecyclerView parent) {
        int paddingTop = parent.getPaddingTop() + getExtraPaddingLeftOrTop();
        int height = (parent.getHeight() - parent.getPaddingBottom()) - getExtraPaddingRightOrBottom();
        int childCount = parent.getChildCount();
        int i = 0;
        while (i < childCount - 1) {
            View childAt = parent.getChildAt(i);
            i++;
            int right = (childAt.getRight() + parent.getChildAt(i).getLeft()) / 2;
            getDivider().setBounds(right, paddingTop, getDivider().getIntrinsicWidth() + right, height);
            getDivider().draw(c);
        }
    }
}
