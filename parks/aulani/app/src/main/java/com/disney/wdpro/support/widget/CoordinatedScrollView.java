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

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CoordinatedScrollView extends ScrollView {
    private static final String ENABLE_DISPATCH_STATE = "enableDispatchState";
    private static final String PARENT_STATE = "parentState";
    private CoordinatedScrollViewListener coordinatedScrollViewListener;
    private boolean dispatch;
    private boolean isFling;
    private boolean isScrollEnabled;
    private int lastXpoint;
    private int lastYPoint;
    private Runnable scrollerTask;
    private int touchSlop;

    public interface CoordinatedScrollViewListener {
        void onScrollStop();
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int direction, Rect previouslyFocusedRect) {
        return true;
    }

    public CoordinatedScrollView(Context context) {
        super(context);
        this.isScrollEnabled = true;
        init();
    }

    public CoordinatedScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.isScrollEnabled = true;
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        init();
    }

    public CoordinatedScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.isScrollEnabled = true;
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        init();
    }

    private void init() {
        this.scrollerTask = new Runnable() { // from class: com.disney.wdpro.support.widget.CoordinatedScrollView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m164x3ed4ebe2();
            }
        };
    }

    /* JADX INFO: renamed from: lambda$init$0$com-disney-wdpro-support-widget-CoordinatedScrollView, reason: not valid java name */
    /* synthetic */ void m164x3ed4ebe2() {
        CoordinatedScrollViewListener coordinatedScrollViewListener;
        if (this.isFling || getScrollY() - this.lastYPoint != 0 || (coordinatedScrollViewListener = this.coordinatedScrollViewListener) == null) {
            return;
        }
        coordinatedScrollViewListener.onScrollStop();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        return this.dispatch && super.dispatchTouchEvent(ev);
    }

    public void enableTouchEvents(boolean dispatch) {
        this.dispatch = dispatch;
    }

    public void setScrollEnabled(boolean isScrollEnabled) {
        this.isScrollEnabled = isScrollEnabled;
    }

    @Override // android.view.View
    public ArrayList<View> getFocusables(int direction) {
        return Lists.newArrayList();
    }

    @Override // android.widget.ScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(PARENT_STATE, super.onSaveInstanceState());
        bundle.putBoolean(ENABLE_DISPATCH_STATE, this.dispatch);
        return bundle;
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (state instanceof Bundle) {
            Bundle bundle = (Bundle) state;
            Parcelable parcelable = bundle.getParcelable(PARENT_STATE);
            this.dispatch = bundle.getBoolean(ENABLE_DISPATCH_STATE);
            state = parcelable;
        }
        super.onRestoreInstanceState(state);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean z;
        int action = ev.getAction();
        if (action != 0) {
            if (action == 2) {
                int x = (int) ev.getX();
                z = Math.abs(x - this.lastXpoint) > this.touchSlop;
                this.lastXpoint = x;
            }
            return z && super.onInterceptTouchEvent(ev);
        }
        this.lastXpoint = (int) ev.getX();
        z = false;
        if (z) {
        }
    }

    @Override // android.widget.ScrollView
    public void fling(int velocityY) {
        super.fling(velocityY);
        this.isFling = true;
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        if (ev.getAction() == 1) {
            this.isFling = false;
            this.lastYPoint = getScrollY();
            postDelayed(this.scrollerTask, 100L);
        }
        return super.onTouchEvent(ev);
    }

    @Override // android.view.View
    protected void onScrollChanged(int x, int y, int oldX, int oldY) {
        if (this.isScrollEnabled) {
            super.onScrollChanged(x, y, oldX, oldY);
            if ((!this.isFling || Math.abs(y - oldY) >= 2.0f) && y < getMeasuredHeight() && y != 0) {
                return;
            }
            CoordinatedScrollViewListener coordinatedScrollViewListener = this.coordinatedScrollViewListener;
            if (coordinatedScrollViewListener != null) {
                coordinatedScrollViewListener.onScrollStop();
            }
            this.isFling = false;
            return;
        }
        scrollTo(0, 0);
    }

    public void setCoordinatedScrollViewListener(CoordinatedScrollViewListener coordinatedScrollViewListener) {
        this.coordinatedScrollViewListener = coordinatedScrollViewListener;
    }
}
