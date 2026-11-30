package com.disney.wdpro.eservices_ui.resort.ui.pdfview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001f\u001a\u00020 H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012¨\u0006\""}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/pdfview/CustomGestureDetector;", "", "context", "Landroid/content/Context;", "mListener", "Lcom/disney/wdpro/eservices_ui/resort/ui/pdfview/OnGestureListener;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/resort/ui/pdfview/OnGestureListener;)V", "mActivePointerId", "", "mActivePointerIndex", "mDetector", "Landroid/view/ScaleGestureDetector;", "mVelocityTracker", "Landroid/view/VelocityTracker;", "value", "", "isDragging", "()Z", "mLastTouchX", "", "mLastTouchY", "mTouchSlop", "mMinimumVelocity", "isScaling", "getActiveX", "ev", "Landroid/view/MotionEvent;", "getActiveY", "onTouchEvent", "processTouchEvent", "recycleVelocityTracker", "", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CustomGestureDetector {
    private static final int CURRENT_VELOCITY = 1000;
    private static final int INVALID_POINTER_ID = -1;
    private static final int ZERO = 0;
    private boolean isDragging;
    private int mActivePointerId;
    private int mActivePointerIndex;

    @NotNull
    private final ScaleGestureDetector mDetector;
    private float mLastTouchX;
    private float mLastTouchY;

    @NotNull
    private final OnGestureListener mListener;
    private final float mMinimumVelocity;
    private final float mTouchSlop;

    @Nullable
    private VelocityTracker mVelocityTracker;

    public CustomGestureDetector(@NotNull Context context, @NotNull OnGestureListener onGestureListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onGestureListener, "mListener");
        this.mListener = onGestureListener;
        this.mActivePointerId = -1;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mDetector = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.pdfview.CustomGestureDetector$mScaleListener$1
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                float scaleFactor = detector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                if (scaleFactor < 0.0f) {
                    return true;
                }
                this.this$0.mListener.onScale(scaleFactor, detector.getFocusX(), detector.getFocusY());
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
            }
        });
    }

    private final float getActiveX(MotionEvent ev) {
        try {
            return ev.getX(this.mActivePointerIndex);
        } catch (RuntimeException unused) {
            return ev.getX();
        }
    }

    private final float getActiveY(MotionEvent ev) {
        try {
            return ev.getY(this.mActivePointerIndex);
        } catch (RuntimeException unused) {
            return ev.getY();
        }
    }

    private final boolean processTouchEvent(MotionEvent ev) {
        VelocityTracker velocityTracker;
        int action = ev.getAction();
        int i = action & 255;
        if (i == 0) {
            this.mActivePointerId = ev.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.mVelocityTracker = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(ev);
            }
            this.mLastTouchX = getActiveX(ev);
            this.mLastTouchY = getActiveY(ev);
            this.isDragging = false;
        } else if (i == 1) {
            this.mActivePointerId = -1;
            if (this.isDragging && (velocityTracker = this.mVelocityTracker) != null) {
                this.mLastTouchX = getActiveX(ev);
                this.mLastTouchY = getActiveY(ev);
                velocityTracker.addMovement(ev);
                velocityTracker.computeCurrentVelocity(CURRENT_VELOCITY);
                float xVelocity = velocityTracker.getXVelocity();
                float yVelocity = velocityTracker.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.mMinimumVelocity) {
                    this.mListener.onFling(this.mLastTouchX, this.mLastTouchY, -xVelocity, -yVelocity);
                }
            }
            recycleVelocityTracker();
        } else if (i == 2) {
            float activeX = getActiveX(ev);
            float activeY = getActiveY(ev);
            float f = activeX - this.mLastTouchX;
            float f2 = activeY - this.mLastTouchY;
            if (!this.isDragging) {
                this.isDragging = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.mTouchSlop);
            }
            if (this.isDragging) {
                this.mListener.onDrag(f, f2);
                this.mLastTouchX = activeX;
                this.mLastTouchY = activeY;
                VelocityTracker velocityTracker2 = this.mVelocityTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(ev);
                }
            }
        } else if (i == 3) {
            this.mActivePointerId = -1;
            recycleVelocityTracker();
        } else if (i == 6) {
            int i2 = (action & 65280) >> 8;
            if (ev.getPointerId(i2) == this.mActivePointerId) {
                int i3 = i2 == 0 ? 1 : 0;
                this.mActivePointerId = ev.getPointerId(i3);
                this.mLastTouchX = ev.getX(i3);
                this.mLastTouchY = ev.getY(i3);
            }
        }
        int i4 = this.mActivePointerId;
        this.mActivePointerIndex = ev.findPointerIndex(i4 != -1 ? i4 : 0);
        return true;
    }

    private final void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.mVelocityTracker = null;
    }

    /* JADX INFO: renamed from: isDragging, reason: from getter */
    public final boolean getIsDragging() {
        return this.isDragging;
    }

    public final boolean isScaling() {
        return this.mDetector.isInProgress();
    }

    public final boolean onTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            this.mDetector.onTouchEvent(ev);
            return processTouchEvent(ev);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
