package com.go.disney.disneycruise.onboard.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ScrollerCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ViewDragHelper {
    private static final int BASE_SETTLE_DURATION = 256;
    public static final int DIRECTION_ALL = 3;
    public static final int DIRECTION_HORIZONTAL = 1;
    public static final int DIRECTION_VERTICAL = 2;
    public static final int EDGE_ALL = 15;
    public static final int EDGE_BOTTOM = 8;
    public static final int EDGE_LEFT = 1;
    public static final int EDGE_RIGHT = 2;
    private static final int EDGE_SIZE = 20;
    public static final int EDGE_TOP = 4;
    private static final Interpolator INTERPOLATOR = new Interpolator() { // from class: com.go.disney.disneycruise.onboard.widget.ViewDragHelper.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float t) {
            float f = t - 1.0f;
            return (f * f * f * f * f) + 1.0f;
        }
    };
    public static final int INVALID_POINTER = -1;
    private static final int MAX_SETTLE_DURATION = 600;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "ViewDragHelper";
    private final Callback mCallback;
    private View mCapturedView;
    private int mDragState;
    private int[] mEdgeDragsInProgress;
    private int[] mEdgeDragsLocked;
    private int mEdgeSize;
    private int[] mInitialEdgesTouched;
    private float[] mInitialMotionX;
    private float[] mInitialMotionY;
    private float[] mLastMotionX;
    private float[] mLastMotionY;
    private float mMaxVelocity;
    private float mMinVelocity;
    private final ViewGroup mParentView;
    private int mPointersDown;
    private boolean mReleaseInProgress;
    private ScrollerCompat mScroller;
    private int mTouchSlop;
    private int mTrackingEdges;
    private VelocityTracker mVelocityTracker;
    private int mActivePointerId = -1;
    private final Runnable mSetIdleRunnable = new Runnable() { // from class: com.go.disney.disneycruise.onboard.widget.ViewDragHelper.2
        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper.this.setDragState(0);
        }
    };

    public static abstract class Callback {
        public int clampViewPositionHorizontal(View child, int left, int dx) {
            return 0;
        }

        public int clampViewPositionVertical(View child, int top, int dy) {
            return 0;
        }

        public int getOrderedChildIndex(int index) {
            return index;
        }

        public int getViewHorizontalDragRange(View child) {
            return 0;
        }

        public int getViewVerticalDragRange(View child) {
            return 0;
        }

        public void onEdgeDragStarted(int edgeFlags, int pointerId) {
        }

        public boolean onEdgeLock(int edgeFlags) {
            return false;
        }

        public void onEdgeTouched(int edgeFlags, int pointerId) {
        }

        public void onViewCaptured(View capturedChild, int activePointerId) {
        }

        public void onViewDragStateChanged(int state) {
        }

        public void onViewPositionChanged(View changedView, int left, int top, int dx, int dy) {
        }

        public void onViewReleased(View releasedChild, float xvel, float yvel) {
        }

        public abstract boolean tryCaptureView(View child, int pointerId);
    }

    public static ViewDragHelper create(ViewGroup forParent, Callback cb) {
        return new ViewDragHelper(forParent.getContext(), forParent, null, cb);
    }

    public static ViewDragHelper create(ViewGroup forParent, Interpolator interpolator, Callback cb) {
        return new ViewDragHelper(forParent.getContext(), forParent, interpolator, cb);
    }

    public static ViewDragHelper create(ViewGroup forParent, float sensitivity, Callback cb) {
        ViewDragHelper viewDragHelperCreate = create(forParent, cb);
        viewDragHelperCreate.mTouchSlop = (int) (viewDragHelperCreate.mTouchSlop * (1.0f / sensitivity));
        return viewDragHelperCreate;
    }

    public static ViewDragHelper create(ViewGroup forParent, float sensitivity, Interpolator interpolator, Callback cb) {
        ViewDragHelper viewDragHelperCreate = create(forParent, interpolator, cb);
        viewDragHelperCreate.mTouchSlop = (int) (viewDragHelperCreate.mTouchSlop * (1.0f / sensitivity));
        return viewDragHelperCreate;
    }

    private ViewDragHelper(Context context, ViewGroup forParent, Interpolator interpolator, Callback cb) {
        if (forParent == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cb == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.mParentView = forParent;
        this.mCallback = cb;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mEdgeSize = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMaxVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mMinVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mScroller = ScrollerCompat.create(context, interpolator == null ? INTERPOLATOR : interpolator);
    }

    public void setMinVelocity(float minVel) {
        this.mMinVelocity = minVel;
    }

    public float getMinVelocity() {
        return this.mMinVelocity;
    }

    public int getViewDragState() {
        return this.mDragState;
    }

    public void setEdgeTrackingEnabled(int edgeFlags) {
        this.mTrackingEdges = edgeFlags;
    }

    public int getEdgeSize() {
        return this.mEdgeSize;
    }

    public void captureChildView(View childView, int activePointerId) {
        if (childView.getParent() != this.mParentView) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.mParentView + ")");
        }
        this.mCapturedView = childView;
        this.mActivePointerId = activePointerId;
        this.mCallback.onViewCaptured(childView, activePointerId);
        setDragState(1);
    }

    public View getCapturedView() {
        return this.mCapturedView;
    }

    public int getActivePointerId() {
        return this.mActivePointerId;
    }

    public int getTouchSlop() {
        return this.mTouchSlop;
    }

    public void cancel() {
        this.mActivePointerId = -1;
        clearMotionHistory();
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public void abort() {
        cancel();
        if (this.mDragState == 2) {
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            this.mScroller.abortAnimation();
            int currX2 = this.mScroller.getCurrX();
            int currY2 = this.mScroller.getCurrY();
            this.mCallback.onViewPositionChanged(this.mCapturedView, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        setDragState(0);
    }

    public boolean smoothSlideViewTo(View child, int finalLeft, int finalTop) {
        this.mCapturedView = child;
        this.mActivePointerId = -1;
        return forceSettleCapturedViewAt(finalLeft, finalTop, 0, 0);
    }

    public boolean settleCapturedViewAt(int finalLeft, int finalTop) {
        if (!this.mReleaseInProgress) {
            throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
        }
        return forceSettleCapturedViewAt(finalLeft, finalTop, (int) VelocityTrackerCompat.getXVelocity(this.mVelocityTracker, this.mActivePointerId), (int) VelocityTrackerCompat.getYVelocity(this.mVelocityTracker, this.mActivePointerId));
    }

    private boolean forceSettleCapturedViewAt(int finalLeft, int finalTop, int xvel, int yvel) {
        int left = this.mCapturedView.getLeft();
        int top = this.mCapturedView.getTop();
        int i = finalLeft - left;
        int i2 = finalTop - top;
        if (i == 0 && i2 == 0) {
            this.mScroller.abortAnimation();
            setDragState(0);
            return false;
        }
        this.mScroller.startScroll(left, top, i, i2, computeSettleDuration(this.mCapturedView, i, i2, xvel, yvel));
        setDragState(2);
        return true;
    }

    private int computeSettleDuration(View child, int dx, int dy, int xvel, int yvel) {
        float f;
        float f2;
        float f3;
        float f4;
        int iClampMag = clampMag(xvel, (int) this.mMinVelocity, (int) this.mMaxVelocity);
        int iClampMag2 = clampMag(yvel, (int) this.mMinVelocity, (int) this.mMaxVelocity);
        int iAbs = Math.abs(dx);
        int iAbs2 = Math.abs(dy);
        int iAbs3 = Math.abs(iClampMag);
        int iAbs4 = Math.abs(iClampMag2);
        int i = iAbs3 + iAbs4;
        int i2 = iAbs + iAbs2;
        if (iClampMag != 0) {
            f = iAbs3;
            f2 = i;
        } else {
            f = iAbs;
            f2 = i2;
        }
        float f5 = f / f2;
        if (iClampMag2 != 0) {
            f3 = iAbs4;
            f4 = i;
        } else {
            f3 = iAbs2;
            f4 = i2;
        }
        return (int) ((computeAxisDuration(dx, iClampMag, this.mCallback.getViewHorizontalDragRange(child)) * f5) + (computeAxisDuration(dy, iClampMag2, this.mCallback.getViewVerticalDragRange(child)) * (f3 / f4)));
    }

    private int computeAxisDuration(int delta, int velocity, int motionRange) {
        int iAbs;
        if (delta == 0) {
            return 0;
        }
        int width = this.mParentView.getWidth();
        float f = width / 2;
        float fDistanceInfluenceForSnapDuration = f + (distanceInfluenceForSnapDuration(Math.min(1.0f, Math.abs(delta) / width)) * f);
        int iAbs2 = Math.abs(velocity);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(delta) / motionRange) + 1.0f) * 256.0f);
        }
        return Math.min(iAbs, MAX_SETTLE_DURATION);
    }

    private int clampMag(int value, int absMin, int absMax) {
        int iAbs = Math.abs(value);
        if (iAbs < absMin) {
            return 0;
        }
        if (iAbs > absMax) {
            return value > 0 ? absMax : -absMax;
        }
        return value;
    }

    private float clampMag(float value, float absMin, float absMax) {
        float fAbs = Math.abs(value);
        if (fAbs < absMin) {
            return 0.0f;
        }
        if (fAbs > absMax) {
            return value > 0.0f ? absMax : -absMax;
        }
        return value;
    }

    private float distanceInfluenceForSnapDuration(float f) {
        return (float) Math.sin((float) (((double) (f - 0.5f)) * 0.4712389167638204d));
    }

    public void flingCapturedView(int minLeft, int minTop, int maxLeft, int maxTop) {
        if (!this.mReleaseInProgress) {
            throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
        }
        this.mScroller.fling(this.mCapturedView.getLeft(), this.mCapturedView.getTop(), (int) VelocityTrackerCompat.getXVelocity(this.mVelocityTracker, this.mActivePointerId), (int) VelocityTrackerCompat.getYVelocity(this.mVelocityTracker, this.mActivePointerId), minLeft, maxLeft, minTop, maxTop);
        setDragState(2);
    }

    public boolean continueSettling(boolean deferCallbacks) {
        if (this.mCapturedView == null) {
            return false;
        }
        if (this.mDragState == 2) {
            boolean zComputeScrollOffset = this.mScroller.computeScrollOffset();
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            int left = currX - this.mCapturedView.getLeft();
            int top = currY - this.mCapturedView.getTop();
            if (!zComputeScrollOffset && top != 0) {
                this.mCapturedView.setTop(0);
                return true;
            }
            if (left != 0) {
                this.mCapturedView.offsetLeftAndRight(left);
            }
            if (top != 0) {
                this.mCapturedView.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.mCallback.onViewPositionChanged(this.mCapturedView, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.mScroller.getFinalX() && currY == this.mScroller.getFinalY()) {
                this.mScroller.abortAnimation();
                zComputeScrollOffset = this.mScroller.isFinished();
            }
            if (!zComputeScrollOffset) {
                if (deferCallbacks) {
                    this.mParentView.post(this.mSetIdleRunnable);
                } else {
                    setDragState(0);
                }
            }
        }
        return this.mDragState == 2;
    }

    private void dispatchViewReleased(float xvel, float yvel) {
        this.mReleaseInProgress = true;
        this.mCallback.onViewReleased(this.mCapturedView, xvel, yvel);
        this.mReleaseInProgress = false;
        if (this.mDragState == 1) {
            setDragState(0);
        }
    }

    private void clearMotionHistory() {
        float[] fArr = this.mInitialMotionX;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.mInitialMotionY, 0.0f);
        Arrays.fill(this.mLastMotionX, 0.0f);
        Arrays.fill(this.mLastMotionY, 0.0f);
        Arrays.fill(this.mInitialEdgesTouched, 0);
        Arrays.fill(this.mEdgeDragsInProgress, 0);
        Arrays.fill(this.mEdgeDragsLocked, 0);
        this.mPointersDown = 0;
    }

    private void clearMotionHistory(int pointerId) {
        float[] fArr = this.mInitialMotionX;
        if (fArr == null || fArr.length <= pointerId) {
            return;
        }
        fArr[pointerId] = 0.0f;
        this.mInitialMotionY[pointerId] = 0.0f;
        this.mLastMotionX[pointerId] = 0.0f;
        this.mLastMotionY[pointerId] = 0.0f;
        this.mInitialEdgesTouched[pointerId] = 0;
        this.mEdgeDragsInProgress[pointerId] = 0;
        this.mEdgeDragsLocked[pointerId] = 0;
        this.mPointersDown = (~(1 << pointerId)) & this.mPointersDown;
    }

    private void ensureMotionHistorySizeForId(int pointerId) {
        float[] fArr = this.mInitialMotionX;
        if (fArr == null || fArr.length <= pointerId) {
            int i = pointerId + 1;
            float[] fArr2 = new float[i];
            float[] fArr3 = new float[i];
            float[] fArr4 = new float[i];
            float[] fArr5 = new float[i];
            int[] iArr = new int[i];
            int[] iArr2 = new int[i];
            int[] iArr3 = new int[i];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.mInitialMotionY;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.mLastMotionX;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.mLastMotionY;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.mInitialEdgesTouched;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.mEdgeDragsInProgress;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.mEdgeDragsLocked;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.mInitialMotionX = fArr2;
            this.mInitialMotionY = fArr3;
            this.mLastMotionX = fArr4;
            this.mLastMotionY = fArr5;
            this.mInitialEdgesTouched = iArr;
            this.mEdgeDragsInProgress = iArr2;
            this.mEdgeDragsLocked = iArr3;
        }
    }

    private void saveInitialMotion(float x, float y, int pointerId) {
        ensureMotionHistorySizeForId(pointerId);
        this.mInitialMotionX[pointerId] = x;
        this.mLastMotionX[pointerId] = x;
        this.mInitialMotionY[pointerId] = y;
        this.mLastMotionY[pointerId] = y;
        this.mInitialEdgesTouched[pointerId] = getEdgesTouched((int) x, (int) y);
        this.mPointersDown |= 1 << pointerId;
    }

    private void saveLastMotion(MotionEvent ev) {
        float[] fArr;
        int pointerCount = MotionEventCompat.getPointerCount(ev);
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = MotionEventCompat.getPointerId(ev, i);
            float x = MotionEventCompat.getX(ev, i);
            float y = MotionEventCompat.getY(ev, i);
            float[] fArr2 = this.mLastMotionX;
            if (fArr2 != null && (fArr = this.mLastMotionY) != null && fArr2.length > pointerId && fArr.length > pointerId) {
                fArr2[pointerId] = x;
                fArr[pointerId] = y;
            }
        }
    }

    public boolean isPointerDown(int pointerId) {
        return (this.mPointersDown & (1 << pointerId)) != 0;
    }

    void setDragState(int state) {
        if (this.mDragState != state) {
            this.mDragState = state;
            this.mCallback.onViewDragStateChanged(state);
            if (this.mDragState == 0) {
                this.mCapturedView = null;
            }
        }
    }

    boolean tryCaptureViewForDrag(View toCapture, int pointerId) {
        if (toCapture == this.mCapturedView && this.mActivePointerId == pointerId) {
            return true;
        }
        if (toCapture == null || !this.mCallback.tryCaptureView(toCapture, pointerId)) {
            return false;
        }
        this.mActivePointerId = pointerId;
        captureChildView(toCapture, pointerId);
        return true;
    }

    protected boolean canScroll(View v, boolean checkV, int dx, int dy, int x, int y) {
        int i;
        if (v instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v;
            int scrollX = v.getScrollX();
            int scrollY = v.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i2 = x + scrollX;
                if (i2 >= childAt.getLeft() && i2 < childAt.getRight() && (i = y + scrollY) >= childAt.getTop() && i < childAt.getBottom() && canScroll(childAt, true, dx, dy, i2 - childAt.getLeft(), i - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (checkV) {
            return ViewCompat.canScrollHorizontally(v, -dx) || ViewCompat.canScrollVertically(v, -dy);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    public boolean shouldInterceptTouchEvent(MotionEvent ev) {
        int actionMasked = MotionEventCompat.getActionMasked(ev);
        int actionIndex = MotionEventCompat.getActionIndex(ev);
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(ev);
        if (actionMasked == 0) {
            shouldInterceptTouchEventActionDown(ev);
        } else if (actionMasked == 1) {
            cancel();
        } else if (actionMasked == 2) {
            shouldInterceptTouchEventActionMove(ev);
        } else if (actionMasked == 3) {
            cancel();
        } else if (actionMasked == 5) {
            shouldInterceptTouchEventActionPointerDown(ev, actionIndex);
        } else if (actionMasked == 6) {
            clearMotionHistory(MotionEventCompat.getPointerId(ev, actionIndex));
        }
        return this.mDragState == 1;
    }

    private void shouldInterceptTouchEventActionMove(MotionEvent ev) {
        int pointerCount = MotionEventCompat.getPointerCount(ev);
        for (int i = 0; i < pointerCount && this.mInitialMotionX != null && this.mInitialMotionY != null; i++) {
            int pointerId = MotionEventCompat.getPointerId(ev, i);
            if (pointerId < this.mInitialMotionX.length && pointerId < this.mInitialMotionY.length) {
                float x = MotionEventCompat.getX(ev, i);
                float y = MotionEventCompat.getY(ev, i);
                float f = x - this.mInitialMotionX[pointerId];
                float f2 = y - this.mInitialMotionY[pointerId];
                reportNewEdgeDrags(f, f2, pointerId);
                if (this.mDragState == 1) {
                    break;
                }
                View viewFindTopChildUnder = findTopChildUnder((int) this.mInitialMotionX[pointerId], (int) this.mInitialMotionY[pointerId]);
                if (checkTouchSlop(viewFindTopChildUnder, f, f2) && tryCaptureViewForDrag(viewFindTopChildUnder, pointerId)) {
                    break;
                }
            }
        }
        saveLastMotion(ev);
    }

    private void shouldInterceptTouchEventActionPointerDown(MotionEvent ev, int actionIndex) {
        View viewFindTopChildUnder;
        int pointerId = MotionEventCompat.getPointerId(ev, actionIndex);
        float x = MotionEventCompat.getX(ev, actionIndex);
        float y = MotionEventCompat.getY(ev, actionIndex);
        saveInitialMotion(x, y, pointerId);
        int i = this.mDragState;
        if (i == 0) {
            int i2 = this.mInitialEdgesTouched[pointerId];
            int i3 = this.mTrackingEdges;
            if ((i2 & i3) != 0) {
                this.mCallback.onEdgeTouched(i2 & i3, pointerId);
                return;
            }
            return;
        }
        if (i == 2 && (viewFindTopChildUnder = findTopChildUnder((int) x, (int) y)) == this.mCapturedView) {
            tryCaptureViewForDrag(viewFindTopChildUnder, pointerId);
        }
    }

    private void shouldInterceptTouchEventActionDown(MotionEvent ev) {
        float x = ev.getX();
        float y = ev.getY();
        int pointerId = MotionEventCompat.getPointerId(ev, 0);
        saveInitialMotion(x, y, pointerId);
        View viewFindTopChildUnder = findTopChildUnder((int) x, (int) y);
        if (viewFindTopChildUnder == this.mCapturedView && this.mDragState == 2) {
            tryCaptureViewForDrag(viewFindTopChildUnder, pointerId);
        }
        int i = this.mInitialEdgesTouched[pointerId];
        int i2 = this.mTrackingEdges;
        if ((i & i2) != 0) {
            this.mCallback.onEdgeTouched(i & i2, pointerId);
        }
    }

    public void processTouchEvent(MotionEvent ev) {
        int actionMasked = MotionEventCompat.getActionMasked(ev);
        int actionIndex = MotionEventCompat.getActionIndex(ev);
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(ev);
        if (actionMasked == 0) {
            processTouchEventActionDown(ev);
            return;
        }
        if (actionMasked == 1) {
            if (this.mDragState == 1) {
                releaseViewForPointerUp();
            }
            cancel();
        } else {
            if (actionMasked == 2) {
                processTouchEventActionMove(ev);
                return;
            }
            if (actionMasked == 3) {
                if (this.mDragState == 1) {
                    dispatchViewReleased(0.0f, 0.0f);
                }
                cancel();
            } else if (actionMasked == 5) {
                processTouchEventActionPointerDown(ev, actionIndex);
            } else {
                if (actionMasked != 6) {
                    return;
                }
                processTouchEventActionPointerUp(ev, actionIndex);
            }
        }
    }

    private void processTouchEventActionPointerUp(MotionEvent ev, int actionIndex) {
        int i;
        int pointerId = MotionEventCompat.getPointerId(ev, actionIndex);
        if (this.mDragState == 1 && pointerId == this.mActivePointerId) {
            int pointerCount = MotionEventCompat.getPointerCount(ev);
            int i2 = 0;
            while (true) {
                if (i2 >= pointerCount) {
                    i = -1;
                    break;
                }
                int pointerId2 = MotionEventCompat.getPointerId(ev, i2);
                if (pointerId2 != this.mActivePointerId) {
                    View viewFindTopChildUnder = findTopChildUnder((int) MotionEventCompat.getX(ev, i2), (int) MotionEventCompat.getY(ev, i2));
                    View view = this.mCapturedView;
                    if (viewFindTopChildUnder == view && tryCaptureViewForDrag(view, pointerId2)) {
                        i = this.mActivePointerId;
                        break;
                    }
                }
                i2++;
            }
            if (i == -1) {
                releaseViewForPointerUp();
            }
        }
        clearMotionHistory(pointerId);
    }

    private void processTouchEventActionMove(MotionEvent ev) {
        if (this.mDragState == 1) {
            int iFindPointerIndex = MotionEventCompat.findPointerIndex(ev, this.mActivePointerId);
            float x = MotionEventCompat.getX(ev, iFindPointerIndex);
            float y = MotionEventCompat.getY(ev, iFindPointerIndex);
            float[] fArr = this.mLastMotionX;
            int i = this.mActivePointerId;
            int i2 = (int) (x - fArr[i]);
            int i3 = (int) (y - this.mLastMotionY[i]);
            dragTo(this.mCapturedView.getLeft() + i2, this.mCapturedView.getTop() + i3, i2, i3);
            saveLastMotion(ev);
            return;
        }
        int pointerCount = MotionEventCompat.getPointerCount(ev);
        for (int i4 = 0; i4 < pointerCount; i4++) {
            int pointerId = MotionEventCompat.getPointerId(ev, i4);
            float x2 = MotionEventCompat.getX(ev, i4);
            float y2 = MotionEventCompat.getY(ev, i4);
            float f = x2 - this.mInitialMotionX[pointerId];
            float f2 = y2 - this.mInitialMotionY[pointerId];
            reportNewEdgeDrags(f, f2, pointerId);
            if (this.mDragState == 1) {
                break;
            }
            View viewFindTopChildUnder = findTopChildUnder((int) this.mInitialMotionX[pointerId], (int) this.mInitialMotionY[pointerId]);
            if (checkTouchSlop(viewFindTopChildUnder, f, f2) && tryCaptureViewForDrag(viewFindTopChildUnder, pointerId)) {
                break;
            }
        }
        saveLastMotion(ev);
    }

    private void processTouchEventActionPointerDown(MotionEvent ev, int actionIndex) {
        int pointerId = MotionEventCompat.getPointerId(ev, actionIndex);
        float x = MotionEventCompat.getX(ev, actionIndex);
        float y = MotionEventCompat.getY(ev, actionIndex);
        saveInitialMotion(x, y, pointerId);
        if (this.mDragState == 0) {
            tryCaptureViewForDrag(findTopChildUnder((int) x, (int) y), pointerId);
            int i = this.mInitialEdgesTouched[pointerId];
            int i2 = this.mTrackingEdges;
            if ((i & i2) != 0) {
                this.mCallback.onEdgeTouched(i & i2, pointerId);
                return;
            }
            return;
        }
        if (isCapturedViewUnder((int) x, (int) y)) {
            tryCaptureViewForDrag(this.mCapturedView, pointerId);
        }
    }

    private void processTouchEventActionDown(MotionEvent ev) {
        float x = ev.getX();
        float y = ev.getY();
        int pointerId = MotionEventCompat.getPointerId(ev, 0);
        View viewFindTopChildUnder = findTopChildUnder((int) x, (int) y);
        saveInitialMotion(x, y, pointerId);
        tryCaptureViewForDrag(viewFindTopChildUnder, pointerId);
        int i = this.mInitialEdgesTouched[pointerId];
        int i2 = this.mTrackingEdges;
        if ((i & i2) != 0) {
            this.mCallback.onEdgeTouched(i & i2, pointerId);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.go.disney.disneycruise.onboard.widget.ViewDragHelper$Callback] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void reportNewEdgeDrags(float f, float f2, int i) {
        int i2;
        boolean zCheckNewEdgeDrag = checkNewEdgeDrag(f, f2, i, 1);
        ?? r0 = zCheckNewEdgeDrag;
        if (checkNewEdgeDrag(f2, f, i, 4)) {
            r0 = (zCheckNewEdgeDrag ? 1 : 0) | 4;
        }
        ?? r1 = r0;
        if (checkNewEdgeDrag(f, f2, i, 2)) {
            r1 = (r0 == true ? 1 : 0) | 2;
        }
        ?? r2 = r1;
        if (checkNewEdgeDrag(f2, f, i, 8)) {
            i2 = (r1 == true ? 1 : 0) | 8;
        }
        if (r2 == 0) {
            r2 = i2;
            return;
        }
        r2 = i2;
        int[] iArr = this.mEdgeDragsInProgress;
        iArr[i] = (iArr[i] | r2) == true ? 1 : 0;
        this.mCallback.onEdgeDragStarted(r2, i);
    }

    private boolean checkNewEdgeDrag(float delta, float odelta, int pointerId, int edge) {
        float fAbs = Math.abs(delta);
        float fAbs2 = Math.abs(odelta);
        if ((this.mInitialEdgesTouched[pointerId] & edge) == edge && (this.mTrackingEdges & edge) != 0 && (this.mEdgeDragsLocked[pointerId] & edge) != edge && (this.mEdgeDragsInProgress[pointerId] & edge) != edge) {
            int i = this.mTouchSlop;
            if (fAbs > i || fAbs2 > i) {
                if (fAbs < fAbs2 * 0.5f && this.mCallback.onEdgeLock(edge)) {
                    int[] iArr = this.mEdgeDragsLocked;
                    iArr[pointerId] = iArr[pointerId] | edge;
                    return false;
                }
                if ((this.mEdgeDragsInProgress[pointerId] & edge) == 0 && fAbs > this.mTouchSlop) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkTouchSlop(View child, float dx, float dy) {
        if (child == null) {
            return false;
        }
        boolean z = this.mCallback.getViewHorizontalDragRange(child) > 0;
        boolean z2 = this.mCallback.getViewVerticalDragRange(child) > 0;
        if (z && z2) {
            float f = (dx * dx) + (dy * dy);
            int i = this.mTouchSlop;
            return f > ((float) (i * i));
        }
        if (z) {
            return Math.abs(dx) > ((float) this.mTouchSlop);
        }
        return z2 && Math.abs(dy) > ((float) this.mTouchSlop);
    }

    public boolean checkTouchSlop(int directions) {
        int length = this.mInitialMotionX.length;
        for (int i = 0; i < length; i++) {
            if (checkTouchSlop(directions, i)) {
                return true;
            }
        }
        return false;
    }

    public boolean checkTouchSlop(int directions, int pointerId) {
        if (!isPointerDown(pointerId)) {
            return false;
        }
        boolean z = (directions & 1) == 1;
        boolean z2 = (directions & 2) == 2;
        float f = this.mLastMotionX[pointerId] - this.mInitialMotionX[pointerId];
        float f2 = this.mLastMotionY[pointerId] - this.mInitialMotionY[pointerId];
        if (z && z2) {
            float f3 = (f * f) + (f2 * f2);
            int i = this.mTouchSlop;
            return f3 > ((float) (i * i));
        }
        if (z) {
            return Math.abs(f) > ((float) this.mTouchSlop);
        }
        return z2 && Math.abs(f2) > ((float) this.mTouchSlop);
    }

    public boolean isEdgeTouched(int edges) {
        int length = this.mInitialEdgesTouched.length;
        for (int i = 0; i < length; i++) {
            if (isEdgeTouched(edges, i)) {
                return true;
            }
        }
        return false;
    }

    public boolean isEdgeTouched(int edges, int pointerId) {
        return isPointerDown(pointerId) && (this.mInitialEdgesTouched[pointerId] & edges) != 0;
    }

    public boolean isDragging() {
        return this.mDragState == 1;
    }

    private void releaseViewForPointerUp() {
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxVelocity);
        dispatchViewReleased(clampMag(VelocityTrackerCompat.getXVelocity(this.mVelocityTracker, this.mActivePointerId), this.mMinVelocity, this.mMaxVelocity), clampMag(VelocityTrackerCompat.getYVelocity(this.mVelocityTracker, this.mActivePointerId), this.mMinVelocity, this.mMaxVelocity));
    }

    private void dragTo(int left, int top, int dx, int dy) {
        int left2 = this.mCapturedView.getLeft();
        int top2 = this.mCapturedView.getTop();
        if (dx != 0) {
            left = this.mCallback.clampViewPositionHorizontal(this.mCapturedView, left, dx);
            this.mCapturedView.offsetLeftAndRight(left - left2);
        }
        int i = left;
        if (dy != 0) {
            top = this.mCallback.clampViewPositionVertical(this.mCapturedView, top, dy);
            this.mCapturedView.offsetTopAndBottom(top - top2);
        }
        int i2 = top;
        if (dx == 0 && dy == 0) {
            return;
        }
        this.mCallback.onViewPositionChanged(this.mCapturedView, i, i2, i - left2, i2 - top2);
    }

    public boolean isCapturedViewUnder(int x, int y) {
        return isViewUnder(this.mCapturedView, x, y);
    }

    public boolean isViewUnder(View view, int x, int y) {
        return view != null && x >= view.getLeft() && x < view.getRight() && y >= view.getTop() && y < view.getBottom();
    }

    public View findTopChildUnder(int x, int y) {
        for (int childCount = this.mParentView.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.mParentView.getChildAt(this.mCallback.getOrderedChildIndex(childCount));
            if (x >= childAt.getLeft() && x < childAt.getRight() && y >= childAt.getTop() && y < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    private int getEdgesTouched(int x, int y) {
        int i = x < this.mParentView.getLeft() + this.mEdgeSize ? 1 : 0;
        if (y < this.mParentView.getTop() + this.mEdgeSize) {
            i |= 4;
        }
        if (x > this.mParentView.getRight() - this.mEdgeSize) {
            i |= 2;
        }
        return y > this.mParentView.getBottom() - this.mEdgeSize ? i | 8 : i;
    }
}
