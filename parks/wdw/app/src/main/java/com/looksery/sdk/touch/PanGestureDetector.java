package com.looksery.sdk.touch;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes3.dex */
public final class PanGestureDetector {
    private static final int DEFAULT_SCALED_TOUCH_SLOP = 21;
    private float mDownFocusX;
    private float mDownFocusY;
    private boolean mInTapRegion;
    private float mLastFocusX;
    private float mLastFocusY;
    private final OnPanGestureListener mListener;
    private final int mTouchSlopSquare;

    public interface OnPanGestureListener {
        boolean onPan(MotionEvent motionEvent, float f, float f2, float f3, float f4);

        boolean onPanBegin(MotionEvent motionEvent, float f, float f2, float f3, float f4);

        boolean onPanEnd(MotionEvent motionEvent, float f, float f2, float f3, float f4);
    }

    public PanGestureDetector(Context context, OnPanGestureListener onPanGestureListener) {
        this.mListener = onPanGestureListener;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int scaledTouchSlop = viewConfiguration != null ? viewConfiguration.getScaledTouchSlop() : DEFAULT_SCALED_TOUCH_SLOP;
        this.mTouchSlopSquare = scaledTouchSlop * scaledTouchSlop;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = actionMasked == 6;
        int actionIndex = z ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float f = 0.0f;
        float y = 0.0f;
        for (int i = 0; i < pointerCount; i++) {
            if (actionIndex != i) {
                float x = motionEvent.getX(i) + f;
                y = motionEvent.getY(i) + y;
                f = x;
            }
        }
        if (z) {
            pointerCount--;
        }
        float f2 = pointerCount;
        float f3 = f / f2;
        float f4 = y / f2;
        if (actionMasked == 0) {
            this.mLastFocusX = f3;
            this.mDownFocusX = f3;
            this.mLastFocusY = f4;
            this.mDownFocusY = f4;
            this.mInTapRegion = true;
            return false;
        }
        if (actionMasked == 1) {
            return this.mListener.onPanEnd(motionEvent, 0.0f, 0.0f, f3, f4);
        }
        if (actionMasked == 2) {
            float f5 = this.mDownFocusX;
            float f6 = f5 - f3;
            float f7 = this.mDownFocusY;
            float f8 = f7 - f4;
            float f9 = this.mLastFocusX - f3;
            float f10 = this.mLastFocusY - f4;
            if (this.mInTapRegion) {
                int i2 = (int) (f3 - f5);
                int i3 = (int) (f4 - f7);
                if ((i3 * i3) + (i2 * i2) > this.mTouchSlopSquare) {
                    boolean zOnPanBegin = this.mListener.onPanBegin(motionEvent, f6, f8, f3, f4);
                    this.mLastFocusX = f3;
                    this.mLastFocusY = f4;
                    this.mInTapRegion = false;
                    return zOnPanBegin;
                }
            } else if (Math.abs(f9) >= 1.0f || Math.abs(f10) >= 1.0f) {
                boolean zOnPan = this.mListener.onPan(motionEvent, f6, f8, f3, f4);
                this.mLastFocusX = f3;
                this.mLastFocusY = f4;
                return zOnPan;
            }
        } else {
            if (actionMasked == 3) {
                boolean zOnPanEnd = this.mListener.onPanEnd(motionEvent, 0.0f, 0.0f, f3, f4);
                this.mInTapRegion = false;
                return zOnPanEnd;
            }
            if (actionMasked == 5 || actionMasked == 6) {
                this.mLastFocusX = f3;
                this.mDownFocusX = f3;
                this.mLastFocusY = f4;
                this.mDownFocusY = f4;
                return false;
            }
        }
        return false;
    }
}
