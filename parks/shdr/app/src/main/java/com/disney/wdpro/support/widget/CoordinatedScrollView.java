package com.disney.wdpro.support.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ScrollView;
import com.google.common.collect.Lists;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class CoordinatedScrollView extends ScrollView {
    private static final String ENABLE_DISPATCH_STATE = "enableDispatchState";
    private static final String PARENT_STATE = "parentState";
    private CoordinatedScrollViewScrollListener coordinatedScrollViewScrollListener;
    private boolean dispatch;
    private boolean isScrollEnabled;
    private int lastXpoint;
    private int touchSlop;

    public interface CoordinatedScrollViewScrollListener {
        void onScroll();
    }

    public CoordinatedScrollView(Context context) {
        super(context);
        this.isScrollEnabled = true;
    }

    public CoordinatedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isScrollEnabled = true;
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    public CoordinatedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isScrollEnabled = true;
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.dispatch && super.dispatchTouchEvent(motionEvent);
    }

    public void enableTouchEvents(boolean z) {
        this.dispatch = z;
    }

    @Override // android.view.View
    public ArrayList<View> getFocusables(int i) {
        return Lists.newArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:16:0x0035 A[RETURN] */
    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (motionEvent.getAction() != 0) {
            if (motionEvent.getAction() == 2) {
                int x = (int) motionEvent.getX();
                z = Math.abs(x - this.lastXpoint) > this.touchSlop;
                this.lastXpoint = x;
            }
            if (z) {
                return false;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.lastXpoint = (int) motionEvent.getX();
        z = false;
        if (z) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        return true;
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.dispatch = bundle.getBoolean(ENABLE_DISPATCH_STATE);
            parcelable = bundle.getParcelable(PARENT_STATE);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.ScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(PARENT_STATE, super.onSaveInstanceState());
        bundle.putBoolean(ENABLE_DISPATCH_STATE, this.dispatch);
        return bundle;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        CoordinatedScrollViewScrollListener coordinatedScrollViewScrollListener = this.coordinatedScrollViewScrollListener;
        if (coordinatedScrollViewScrollListener != null) {
            coordinatedScrollViewScrollListener.onScroll();
        }
        if (this.isScrollEnabled) {
            super.onScrollChanged(i, i2, i3, i4);
        } else {
            scrollTo(0, 0);
        }
    }

    public void setCoordinatedScrollViewScrollListener(CoordinatedScrollViewScrollListener coordinatedScrollViewScrollListener) {
        this.coordinatedScrollViewScrollListener = coordinatedScrollViewScrollListener;
    }

    public void setScrollEnabled(boolean z) {
        this.isScrollEnabled = z;
    }
}
