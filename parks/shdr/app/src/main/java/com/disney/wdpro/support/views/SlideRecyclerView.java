package com.disney.wdpro.support.views;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class SlideRecyclerView extends RecyclerView {
    private static final int INVALID_CHILD_WIDTH = -1;
    private static final int INVALID_POSITION = -1;
    private static final int SNAP_VELOCITY = 600;
    private boolean enableSlide;
    private float firstX;
    private float firstY;
    private ViewGroup flingView;
    private boolean isSlide;
    private float lastX;
    private int menuViewWidth;
    private int position;
    private Scroller scroller;
    private Rect touchFrame;
    private int touchSlop;
    private VelocityTracker velocityTracker;

    public SlideRecyclerView(Context context) {
        this(context, null);
    }

    public SlideRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlideRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.enableSlide = true;
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.scroller = new Scroller(context);
    }

    private void obtainVelocity(MotionEvent motionEvent) {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
    }

    private void releaseVelocity() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    public void closeMenu() {
        ViewGroup viewGroup = this.flingView;
        if (viewGroup == null || viewGroup.getScrollX() == 0) {
            return;
        }
        this.flingView.scrollTo(0, 0);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.scroller.computeScrollOffset()) {
            this.flingView.scrollTo(this.scroller.getCurrX(), this.scroller.getCurrY());
            invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0081, code lost:
    
        if (java.lang.Math.abs(r0 - r7.firstX) > java.lang.Math.abs(r1 - r7.firstY)) goto L23;
     */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.support.views.SlideRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.isSlide || this.position == -1) {
            closeMenu();
            releaseVelocity();
            return super.onTouchEvent(motionEvent);
        }
        float x = motionEvent.getX();
        obtainVelocity(motionEvent);
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2 && this.enableSlide && this.menuViewWidth != -1) {
                float f = this.lastX - x;
                if (this.flingView.getScrollX() + f <= this.menuViewWidth && this.flingView.getScrollX() + f > 0.0f) {
                    this.flingView.scrollBy((int) f, 0);
                }
                this.lastX = x;
            }
        } else if (this.enableSlide) {
            if (this.menuViewWidth != -1) {
                int scrollX = this.flingView.getScrollX();
                this.velocityTracker.computeCurrentVelocity(1000);
                if (this.velocityTracker.getXVelocity() < -600.0f) {
                    Scroller scroller = this.scroller;
                    int i = this.menuViewWidth;
                    scroller.startScroll(scrollX, 0, i - scrollX, 0, Math.abs(i - scrollX));
                } else if (this.velocityTracker.getXVelocity() >= 600.0f) {
                    this.scroller.startScroll(scrollX, 0, -scrollX, 0, Math.abs(scrollX));
                } else {
                    int i2 = this.menuViewWidth;
                    if (scrollX >= i2 / 2) {
                        this.scroller.startScroll(scrollX, 0, i2 - scrollX, 0, Math.abs(i2 - scrollX));
                    } else {
                        this.scroller.startScroll(scrollX, 0, -scrollX, 0, Math.abs(scrollX));
                    }
                }
                invalidate();
            }
            this.menuViewWidth = -1;
            this.isSlide = false;
            this.position = -1;
            releaseVelocity();
        }
        return true;
    }

    public int pointToPosition(int i, int i2) {
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) getLayoutManager()).findFirstVisibleItemPosition();
        Rect rect = this.touchFrame;
        if (rect == null) {
            rect = new Rect();
            this.touchFrame = rect;
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() == 0) {
                childAt.getHitRect(rect);
                if (rect.contains(i, i2)) {
                    return iFindFirstVisibleItemPosition + childCount;
                }
            }
        }
        return -1;
    }

    public void setEnableSlide(boolean z) {
        this.enableSlide = z;
    }
}
