package com.disney.wdpro.ticketsandpasses.ui.listeners;

import android.view.View;
import android.widget.AbsListView;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class ExpandableListViewOnScrollDownListener implements AbsListView.OnScrollListener {
    private static final int INITIAL_Y_POSITION = 0;
    private static final int ITEM_EMPTY_COUNT = 0;
    private static final int SCROLL_DETECTION_THRESHOLD = 10;
    private OnScrollDownListener listener;
    private int scrollState;
    private int yPosition;

    public ExpandableListViewOnScrollDownListener(OnScrollDownListener onScrollDownListener) {
        this.listener = onScrollDownListener;
    }

    private boolean isAtTop(int i) {
        return i == 0;
    }

    private boolean isScrollingDown(int i) {
        return i + 10 < 0 && i < this.yPosition + (-10);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        View childAt = absListView.getChildAt(0);
        if (this.listener == null || childAt == null || i3 <= 0) {
            return;
        }
        int top = childAt.getTop();
        boolean zIsScrollingDown = isScrollingDown(top);
        boolean zIsAtTop = isAtTop(top);
        this.yPosition = top;
        int i4 = this.scrollState;
        if (i4 == 1 || i4 == 2) {
            if (zIsScrollingDown) {
                this.listener.onExpandableListViewScrollDown();
            } else if (zIsAtTop) {
                this.listener.onExpandableListViewOnTop();
            }
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        this.scrollState = i;
    }
}
