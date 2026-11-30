package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.DifferentialMotionFlingController;
import androidx.core.view.DifferentialMotionFlingTarget;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ScrollFeedbackProviderCompat;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class NestedScrollView extends FrameLayout implements NestedScrollingParent3, NestedScrollingChild3, ScrollingView {
    private static final AccessibilityDelegate ACCESSIBILITY_DELEGATE = null;
    static final int ANIMATED_SCROLL_GAP = 250;
    private static final float DECELERATION_RATE = 0.0f;
    private static final int DEFAULT_SMOOTH_SCROLL_DURATION = 250;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    private static final float INFLEXION = 0.35f;
    private static final int INVALID_POINTER = -1;
    static final float MAX_SCROLL_FACTOR = 0.5f;
    private static final int[] SCROLLVIEW_STYLEABLE = null;
    private static final float SCROLL_FRICTION = 0.015f;
    private static final String TAG = "NestedScrollView";
    private int mActivePointerId;
    private final NestedScrollingChildHelper mChildHelper;
    private View mChildToScrollTo;
    DifferentialMotionFlingController mDifferentialMotionFlingController;
    final DifferentialMotionFlingTargetImpl mDifferentialMotionFlingTarget;
    public EdgeEffect mEdgeGlowBottom;
    public EdgeEffect mEdgeGlowTop;
    private boolean mFillViewport;
    private boolean mIsBeingDragged;
    private boolean mIsLaidOut;
    private boolean mIsLayoutDirty;
    private int mLastMotionY;
    private long mLastScroll;
    private int mLastScrollerY;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private int mNestedYOffset;
    private OnScrollChangeListener mOnScrollChangeListener;
    private final NestedScrollingParentHelper mParentHelper;
    private final float mPhysicalCoeff;
    private SavedState mSavedState;
    private final int[] mScrollConsumed;
    ScrollFeedbackProviderCompat mScrollFeedbackProvider;
    private final int[] mScrollOffset;
    private OverScroller mScroller;
    private boolean mSmoothScrollingEnabled;
    private final Rect mTempRect;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private float mVerticalScrollFactor;

    static class AccessibilityDelegate extends AccessibilityDelegateCompat {
        AccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View r4, int r5, Bundle r6) {
            if (super.performAccessibilityAction(r4, r5, r6) == false) goto L5;
            return true;
        L5:
            NestedScrollView r7 = (NestedScrollView) r4;
            if (r7.isEnabled() == true) goto L8;
            return false;
        L8:
            int r3 = r7.getHeight();
            Rect r1 = new Rect();
            if (r7.getMatrix().isIdentity() == false) goto L14;
            if (r7.getGlobalVisibleRect(r1) == false) goto L14;
            r3 = r1.height();
        L14:
            if (r5 != 4096) goto L16;
        L27:
            int r8 = (r3 - r7.getPaddingBottom()) - r7.getPaddingTop();
            int r9 = Math.min(r7.getScrollY() + r8, r7.getScrollRange());
            if (r9 == r7.getScrollY()) goto L31;
            r7.smoothScrollTo(0, r9, true);
            return true;
        L31:
            return false;
        L16:
            if (r5 != 8192) goto L18;
        L22:
            int r10 = (r3 - r7.getPaddingBottom()) - r7.getPaddingTop();
            int r11 = Math.max(r7.getScrollY() - r10, 0);
            if (r11 == r7.getScrollY()) goto L26;
            r7.smoothScrollTo(0, r11, true);
            return true;
        L26:
            return false;
        L18:
            if (r5 == 16908344) goto L22;
            if (r5 == 16908346) goto L27;
            return false;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View r2, AccessibilityNodeInfoCompat r3) {
            super.onInitializeAccessibilityNodeInfo(r2, r3);
            NestedScrollView r4 = (NestedScrollView) r2;
            r3.setClassName(ScrollView.class.getName());
            if (r4.isEnabled() == false) goto L13;
            int r1 = r4.getScrollRange();
            if (r1 <= 0) goto L14;
            r3.setScrollable(true);
            if (r4.getScrollY() <= 0) goto L10;
            r3.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
            r3.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_UP);
        L10:
            if (r4.getScrollY() >= r1) goto L15;
            r3.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
            r3.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_DOWN);
            return;
        L15:
            return;
        L14:
            return;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View r1, AccessibilityEvent r2) {
            super.onInitializeAccessibilityEvent(r1, r2);
            NestedScrollView r3 = (NestedScrollView) r1;
            r2.setClassName(ScrollView.class.getName());
            if (r3.getScrollRange() <= 0) goto L5;
            boolean r0 = true;
        L6:
            r2.setScrollable(r0);
            r2.setScrollX(r3.getScrollX());
            r2.setScrollY(r3.getScrollY());
            AccessibilityRecordCompat.setMaxScrollX(r2, r3.getScrollX());
            AccessibilityRecordCompat.setMaxScrollY(r2, r3.getScrollRange());
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static boolean getClipToPadding(ViewGroup r0) {
            return r0.getClipToPadding();
        }
    }

    private static final class Api35Impl {
        private Api35Impl() {
        }

        public static void setFrameContentVelocity(View r0, float r1) {
            r0.setFrameContentVelocity(r1);     // Catch: LinkageError -> L4
            return;
        }
    }

    class DifferentialMotionFlingTargetImpl implements DifferentialMotionFlingTarget {
        final /* synthetic */ NestedScrollView this$0;

        DifferentialMotionFlingTargetImpl(NestedScrollView r1) {
            this.this$0 = r1;
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        public boolean startDifferentialMotionFling(float r2) {
            if (r2 != 0.0f) goto L6;
            return false;
        L6:
            stopDifferentialMotionFling();
            this.this$0.fling((int) r2);
            return true;
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        public void stopDifferentialMotionFling() {
            NestedScrollView.access$000(this.this$0).abortAnimation();
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        public float getScaledScrollFactor() {
            return -this.this$0.getVerticalScrollFactorCompat();
        }
    }

    public interface OnScrollChangeListener {
        void onScrollChange(NestedScrollView r1, int r2, int r3, int r4, int r5);
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        public int scrollPosition;

        SavedState(Parcelable r1) {
            super(r1);
        }

        SavedState(Parcel r1) {
            super(r1);
            this.scrollPosition = r1.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeInt(this.scrollPosition);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.scrollPosition + "}";
        }

        static {
            CREATOR = new AnonymousClass1();
        }
    }

    private static int clamp(int r1, int r2, int r3) {
        if (r2 >= r3) goto L10;
        if (r1 >= 0) goto L6;
        return 0;
    L6:
        if ((r2 + r1) > r3) goto L8;
        return r1;
    L8:
        return r3 - r2;
    L10:
        return 0;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View r1, View r2, int r3, int r4) {
        if ((r3 & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    static /* synthetic */ OverScroller access$000(NestedScrollView r0) {
        return r0.mScroller;
    }

    static {
        DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
        ACCESSIBILITY_DELEGATE = new AccessibilityDelegate();
        SCROLLVIEW_STYLEABLE = new int[]{R.attr.fillViewport};
    }

    public NestedScrollView(Context r2) {
        this(r2, null);
    }

    public NestedScrollView(Context r2, AttributeSet r3) {
        this(r2, r3, androidx.core.R.attr.nestedScrollViewStyle);
    }

    public NestedScrollView(Context r6, AttributeSet r7, int r8) {
        super(r6, r7, r8);
        this.mTempRect = new Rect();
        this.mIsLayoutDirty = true;
        this.mIsLaidOut = false;
        this.mChildToScrollTo = null;
        this.mIsBeingDragged = false;
        this.mSmoothScrollingEnabled = true;
        this.mActivePointerId = -1;
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        DifferentialMotionFlingTargetImpl r2 = new DifferentialMotionFlingTargetImpl(this);
        this.mDifferentialMotionFlingTarget = r2;
        this.mDifferentialMotionFlingController = new DifferentialMotionFlingController(getContext(), r2);
        this.mEdgeGlowTop = EdgeEffectCompat.create(r6, r7);
        this.mEdgeGlowBottom = EdgeEffectCompat.create(r6, r7);
        this.mPhysicalCoeff = ((r6.getResources().getDisplayMetrics().density * 160.0f) * 386.0878f) * 0.84f;
        initScrollView();
        TypedArray r9 = r6.obtainStyledAttributes(r7, SCROLLVIEW_STYLEABLE, r8, 0);
        setFillViewport(r9.getBoolean(0, false));
        r9.recycle();
        this.mParentHelper = new NestedScrollingParentHelper(this);
        this.mChildHelper = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        ViewCompat.setAccessibilityDelegate(this, ACCESSIBILITY_DELEGATE);
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public void dispatchNestedScroll(int r1, int r2, int r3, int r4, int[] r5, int r6, int[] r7) {
        this.mChildHelper.dispatchNestedScroll(r1, r2, r3, r4, r5, r6, r7);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int r1, int r2) {
        return this.mChildHelper.startNestedScroll(r1, r2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int r1) {
        this.mChildHelper.stopNestedScroll(r1);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int r1) {
        return this.mChildHelper.hasNestedScrollingParent(r1);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int r1, int r2, int r3, int r4, int[] r5, int r6) {
        return this.mChildHelper.dispatchNestedScroll(r1, r2, r3, r4, r5, r6);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int r1, int r2, int[] r3, int[] r4, int r5) {
        return this.mChildHelper.dispatchNestedPreScroll(r1, r2, r3, r4, r5);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean r1) {
        this.mChildHelper.setNestedScrollingEnabled(r1);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.mChildHelper.isNestedScrollingEnabled();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int r2) {
        return startNestedScroll(r2, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int r1, int r2, int r3, int r4, int[] r5) {
        return this.mChildHelper.dispatchNestedScroll(r1, r2, r3, r4, r5);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int r7, int r8, int[] r9, int[] r10) {
        return dispatchNestedPreScroll(r7, r8, r9, r10, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float r1, float r2, boolean r3) {
        return this.mChildHelper.dispatchNestedFling(r1, r2, r3);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float r1, float r2) {
        return this.mChildHelper.dispatchNestedPreFling(r1, r2);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void onNestedScroll(View r1, int r2, int r3, int r4, int r5, int r6, int[] r7) {
        onNestedScrollInternal(r5, r6, r7);
    }

    private void onNestedScrollInternal(int r11, int r12, int[] r13) {
        int r0 = getScrollY();
        scrollBy(0, r11);
        int r4 = getScrollY() - r0;
        if (r13 == null) goto L5;
        r13[1] = r13[1] + r4;
    L5:
        NestedScrollingChildHelper r2 = this.mChildHelper;
        r2.dispatchNestedScroll(0, r4, 0, r11 - r4, null, r12, r13);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View r2, View r3, int r4, int r5) {
        this.mParentHelper.onNestedScrollAccepted(r2, r3, r4, r5);
        startNestedScroll(2, r5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(View r2, int r3) {
        this.mParentHelper.onStopNestedScroll(r2, r3);
        stopNestedScroll(r3);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(View r1, int r2, int r3, int r4, int r5, int r6) {
        onNestedScrollInternal(r5, r6, null);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(View r1, int r2, int r3, int[] r4, int r5) {
        dispatchNestedPreScroll(r2, r3, r4, null, r5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View r2, View r3, int r4) {
        return onStartNestedScroll(r2, r3, r4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View r2, View r3, int r4) {
        onNestedScrollAccepted(r2, r3, r4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View r2) {
        onStopNestedScroll(r2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View r1, int r2, int r3, int r4, int r5) {
        onNestedScrollInternal(r5, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View r7, int r8, int r9, int[] r10) {
        onNestedPreScroll(r7, r8, r9, r10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View r1, float r2, float r3, boolean r4) {
        if (r4 == true) goto L5;
        dispatchNestedFling(0.0f, r3, true);
        fling((int) r3);
        return true;
    L5:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View r1, float r2, float r3) {
        return dispatchNestedPreFling(r2, r3);
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.mParentHelper.getNestedScrollAxes();
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() != 0) goto L6;
        return 0.0f;
    L6:
        int r0 = getVerticalFadingEdgeLength();
        int r1 = getScrollY();
        if (r1 < r0) goto L9;
        return 1.0f;
    L9:
        return r1 / r0;
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() != 0) goto L6;
        return 0.0f;
    L6:
        View r0 = getChildAt(0);
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        int r2 = getVerticalFadingEdgeLength();
        int r3 = ((r0.getBottom() + r1.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (r3 < r2) goto L9;
        return 1.0f;
    L9:
        return r3 / r2;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    private void initScrollView() {
        this.mScroller = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration r0 = ViewConfiguration.get(getContext());
        this.mTouchSlop = r0.getScaledTouchSlop();
        this.mMinimumVelocity = r0.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = r0.getScaledMaximumFlingVelocity();
    }

    @Override // android.view.ViewGroup
    public void addView(View r2) {
        if (getChildCount() > 0) goto L7;
        super.addView(r2);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View r2, int r3) {
        if (getChildCount() > 0) goto L7;
        super.addView(r2, r3);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View r2, ViewGroup.LayoutParams r3) {
        if (getChildCount() > 0) goto L7;
        super.addView(r2, r3);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View r2, int r3, ViewGroup.LayoutParams r4) {
        if (getChildCount() > 0) goto L7;
        super.addView(r2, r3, r4);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(OnScrollChangeListener r1) {
        this.mOnScrollChangeListener = r1;
    }

    private boolean canScroll() {
        if (getChildCount() <= 0) goto L8;
        View r0 = getChildAt(0);
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        if (((r0.getHeight() + r2.topMargin) + r2.bottomMargin) <= ((getHeight() - getPaddingTop()) - getPaddingBottom())) goto L8;
        return true;
    L8:
        return false;
    }

    public boolean isFillViewport() {
        return this.mFillViewport;
    }

    public void setFillViewport(boolean r2) {
        if (r2 == this.mFillViewport) goto L6;
        this.mFillViewport = r2;
        requestLayout();
        return;
    }

    public boolean isSmoothScrollingEnabled() {
        return this.mSmoothScrollingEnabled;
    }

    public void setSmoothScrollingEnabled(boolean r1) {
        this.mSmoothScrollingEnabled = r1;
    }

    @Override // android.view.View
    protected void onScrollChanged(int r7, int r8, int r9, int r10) {
        super.onScrollChanged(r7, r8, r9, r10);
        OnScrollChangeListener r0 = this.mOnScrollChangeListener;
        if (r0 == null) goto L6;
        r0.onScrollChange(this, r7, r8, r9, r10);
        return;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r5, int r6) {
        super.onMeasure(r5, r6);
        if (this.mFillViewport == true) goto L6;
        return;
    L6:
        if (View.MeasureSpec.getMode(r6) != 0) goto L9;
        return;
    L9:
        if (getChildCount() <= 0) goto L14;
        View r7 = getChildAt(0);
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) r7.getLayoutParams();
        int r1 = r7.getMeasuredHeight();
        int r2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - r0.topMargin) - r0.bottomMargin;
        if (r1 >= r2) goto L15;
        r7.measure(getChildMeasureSpec(r5, ((getPaddingLeft() + getPaddingRight()) + r0.leftMargin) + r0.rightMargin, r0.width), View.MeasureSpec.makeMeasureSpec(r2, 1073741824));
        return;
    L15:
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r2) {
        if (super.dispatchKeyEvent(r2) == false) goto L5;
        return true;
    L5:
        if (executeKeyEvent(r2) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean executeKeyEvent(KeyEvent r6) {
        this.mTempRect.setEmpty();
        int r2 = 130;
        if (canScroll() == true) goto L20;
        if (isFocused() == true) goto L7;
    L18:
        return false;
    L7:
        if (r6.getKeyCode() == 4) goto L18;
        View r7 = findFocus();
        if (r7 != this) goto L11;
        r7 = null;
    L11:
        View r8 = FocusFinder.getInstance().findNextFocus(this, r7, 130);
        if (r8 == null) goto L18;
        if (r8 == this) goto L18;
        if (r8.requestFocus(130) == false) goto L18;
        return true;
    L20:
        if (r6.getAction() != 0) goto L61;
        int r0 = r6.getKeyCode();
        if (r0 == 19) goto L56;
        if (r0 == 20) goto L50;
        if (r0 == 62) goto L45;
        if (r0 == 92) goto L43;
        if (r0 == 93) goto L41;
        if (r0 != 122) goto L34;
        pageScroll(33);
        return false;
    L34:
        if (r0 != 123) goto L61;
        pageScroll(130);
        return false;
    L41:
        return fullScroll(130);
    L43:
        return fullScroll(33);
    L45:
        if (r6.isShiftPressed() == false) goto L47;
        r2 = 33;
    L47:
        pageScroll(r2);
        return false;
    L50:
        if (r6.isAltPressed() == false) goto L54;
        return fullScroll(130);
    L54:
        return arrowScroll(130);
    L56:
        if (r6.isAltPressed() == false) goto L60;
        return fullScroll(33);
    L60:
        return arrowScroll(33);
    L61:
        return false;
    }

    private boolean inChild(int r4, int r5) {
        if (getChildCount() <= 0) goto L14;
        int r0 = getScrollY();
        View r3 = getChildAt(0);
        if (r5 < (r3.getTop() - r0)) goto L14;
        if (r5 >= (r3.getBottom() - r0)) goto L14;
        if (r4 < r3.getLeft()) goto L14;
        if (r4 >= r3.getRight()) goto L14;
        return true;
    L14:
        return false;
    }

    private void initOrResetVelocityTracker() {
        VelocityTracker r0 = this.mVelocityTracker;
        if (r0 != null) goto L6;
        this.mVelocityTracker = VelocityTracker.obtain();
        return;
    L6:
        r0.clear();
    }

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker != null) goto L6;
        this.mVelocityTracker = VelocityTracker.obtain();
        return;
    }

    private void recycleVelocityTracker() {
        VelocityTracker r0 = this.mVelocityTracker;
        if (r0 == null) goto L6;
        r0.recycle();
        this.mVelocityTracker = null;
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r1) {
        if (r1 == false) goto L4;
        recycleVelocityTracker();
    L4:
        super.requestDisallowInterceptTouchEvent(r1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r12) {
        int r0 = r12.getAction();
        boolean r1 = true;
        if (r0 == 2) goto L5;
    L7:
        int r2 = r0 & 255;
        if (r2 != 0) goto L10;
        int r3 = (int) r12.getY();
        if (inChild((int) r12.getX(), r3) == false) goto L38;
        this.mLastMotionY = r3;
        this.mActivePointerId = r12.getPointerId(0);
        initOrResetVelocityTracker();
        this.mVelocityTracker.addMovement(r12);
        this.mScroller.computeScrollOffset();
        if (stopGlowAnimations(r12) == false) goto L47;
    L50:
        this.mIsBeingDragged = r1;
        startNestedScroll(2, 0);
    L52:
        return this.mIsBeingDragged;
    L47:
        if (this.mScroller.isFinished() == false) goto L50;
        r1 = false;
        goto L50
    L38:
        if (stopGlowAnimations(r12) == false) goto L40;
    L43:
        this.mIsBeingDragged = r1;
        recycleVelocityTracker();
        goto L52
    L40:
        if (this.mScroller.isFinished() == false) goto L43;
        r1 = false;
        goto L43
    L10:
        if (r2 == 1) goto L31;
        if (r2 != 2) goto L13;
        int r4 = this.mActivePointerId;
        if (r4 == (-1)) goto L52;
        int r5 = r12.findPointerIndex(r4);
        if (r5 != (-1)) goto L24;
        Log.e(TAG, "Invalid pointerId=" + r4 + " in onInterceptTouchEvent");
        goto L52
    L24:
        int r6 = (int) r12.getY(r5);
        if (Math.abs(r6 - this.mLastMotionY) <= this.mTouchSlop) goto L52;
        if ((2 & getNestedScrollAxes()) != 0) goto L52;
        this.mIsBeingDragged = true;
        this.mLastMotionY = r6;
        initVelocityTrackerIfNotExists();
        this.mVelocityTracker.addMovement(r12);
        this.mNestedYOffset = 0;
        ViewParent r13 = getParent();
        if (r13 == null) goto L52;
        r13.requestDisallowInterceptTouchEvent(true);
        goto L52
    L13:
        if (r2 == 3) goto L31;
        if (r2 != 6) goto L52;
        onSecondaryPointerUp(r12);
    L31:
        this.mIsBeingDragged = false;
        this.mActivePointerId = -1;
        recycleVelocityTracker();
        if (this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) == false) goto L34;
        postInvalidateOnAnimation();
    L34:
        stopNestedScroll(0);
        goto L52
    L5:
        if (this.mIsBeingDragged == false) goto L7;
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r14) {
        initVelocityTrackerIfNotExists();
        int r0 = r14.getActionMasked();
        if (r0 != 0) goto L5;
        this.mNestedYOffset = 0;
    L5:
        MotionEvent r2 = MotionEvent.obtain(r14);
        r2.offsetLocation(0.0f, this.mNestedYOffset);
        if (r0 == 0) goto L55;
        if (r0 != 1) goto L9;
        NestedScrollView r5 = this;
        VelocityTracker r13 = r5.mVelocityTracker;
        r13.computeCurrentVelocity(1000, r5.mMaximumVelocity);
        int r15 = (int) r13.getYVelocity(r5.mActivePointerId);
        if (Math.abs(r15) < r5.mMinimumVelocity) goto L52;
        if (r5.edgeEffectFling(r15) == true) goto L54;
        int r16 = -r15;
        float r17 = r16;
        if (r5.dispatchNestedPreFling(0.0f, r17) == true) goto L54;
        r5.dispatchNestedFling(0.0f, r17, true);
        r5.fling(r16);
    L54:
        r5.endTouchDrag();
    L67:
        VelocityTracker r18 = r5.mVelocityTracker;
        if (r18 == null) goto L70;
        r18.addMovement(r2);
    L70:
        r2.recycle();
        return true;
    L52:
        if (r5.mScroller.springBack(r5.getScrollX(), r5.getScrollY(), 0, 0, 0, r5.getScrollRange()) == false) goto L54;
        r5.postInvalidateOnAnimation();
        goto L54
    L9:
        if (r0 != 2) goto L11;
        int r1 = r14.findPointerIndex(this.mActivePointerId);
        if (r1 != (-1)) goto L30;
        Log.e(TAG, "Invalid pointerId=" + this.mActivePointerId + " in onTouchEvent");
    L16:
        r5 = this;
        goto L67
    L30:
        int r3 = (int) r14.getY(r1);
        int r4 = this.mLastMotionY - r3;
        int r6 = r4 - releaseVerticalGlow(r4, r14.getX(r1));
        if (this.mIsBeingDragged == false) goto L33;
    L41:
        int r7 = r6;
        if (this.mIsBeingDragged == false) goto L16;
        r5 = this;
        int r19 = r5.scrollBy(r7, 1, r14, (int) r14.getX(r1), 0, false);
        r5.mLastMotionY = r3 - r19;
        r5.mNestedYOffset += r19;
        goto L67
    L33:
        if (Math.abs(r6) <= this.mTouchSlop) goto L41;
        ViewParent r8 = getParent();
        if (r8 == null) goto L37;
        r8.requestDisallowInterceptTouchEvent(true);
    L37:
        this.mIsBeingDragged = true;
        if (r6 <= 0) goto L40;
        r6 = r6 - this.mTouchSlop;
        goto L41
    L40:
        r6 = r6 + this.mTouchSlop;
        goto L41
    L11:
        if (r0 == 3) goto L20;
        if (r0 != 5) goto L15;
        int r9 = r14.getActionIndex();
        this.mLastMotionY = (int) r14.getY(r9);
        this.mActivePointerId = r14.getPointerId(r9);
        goto L16
    L15:
        if (r0 != 6) goto L16;
        onSecondaryPointerUp(r14);
        this.mLastMotionY = (int) r14.getY(r14.findPointerIndex(this.mActivePointerId));
        goto L16
    L20:
        if (this.mIsBeingDragged == true) goto L22;
    L26:
        endTouchDrag();
        goto L16
    L22:
        if (getChildCount() <= 0) goto L26;
        if (this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) == false) goto L26;
        postInvalidateOnAnimation();
        goto L26
    L55:
        r5 = this;
        if (r5.getChildCount() != 0) goto L59;
        return false;
    L59:
        if (r5.mIsBeingDragged == false) goto L64;
        ViewParent r110 = r5.getParent();
        if (r110 == null) goto L64;
        r110.requestDisallowInterceptTouchEvent(true);
    L64:
        if (r5.mScroller.isFinished() == true) goto L66;
        r5.abortAnimatedScroll();
    L66:
        r5.initializeTouchDrag((int) r14.getY(), r14.getPointerId(0));
        goto L67
    }

    private void initializeTouchDrag(int r1, int r2) {
        this.mLastMotionY = r1;
        this.mActivePointerId = r2;
        startNestedScroll(2, 0);
    }

    private void endTouchDrag() {
        this.mActivePointerId = -1;
        this.mIsBeingDragged = false;
        recycleVelocityTracker();
        stopNestedScroll(0);
        this.mEdgeGlowTop.onRelease();
        this.mEdgeGlowBottom.onRelease();
    }

    private int scrollBy(int r8, int r9, int r10, boolean r11) {
        return scrollBy(r8, -1, null, r9, r10, r11);
    }

    int scrollBy(int r20, int r21, MotionEvent r22, int r23, int r24, boolean r25) {
        if (r24 != 1) goto L5;
        startNestedScroll(2, r24);
    L5:
        boolean r14 = false;
        if (dispatchNestedPreScroll(0, r20, this.mScrollConsumed, this.mScrollOffset, r24) == false) goto L8;
        int r1 = r20 - this.mScrollConsumed[1];
        int r15 = this.mScrollOffset[1];
        int r2 = r1;
    L9:
        int r4 = getScrollY();
        int r6 = getScrollRange();
        if (canOverScroll() == false) goto L13;
        if (r25 == true) goto L13;
        boolean r16 = true;
    L14:
        int r17 = r2;
        if (overScrollByCompat(0, r2, 0, r4, 0, r6, 0, 0, true) == true) goto L17;
    L19:
        boolean r18 = false;
    L20:
        int r3 = getScrollY() - r4;
        if (r22 == null) goto L24;
        if (r3 == 0) goto L24;
        getScrollFeedbackProvider().onScrollProgress(r22.getDeviceId(), r22.getSource(), r21, r3);
    L24:
        int[] r7 = this.mScrollConsumed;
        r7[1] = 0;
        dispatchNestedScroll(0, r3, 0, r17 - r3, this.mScrollOffset, r24, r7);
        int r19 = r15 + this.mScrollOffset[1];
        int r5 = r17 - this.mScrollConsumed[1];
        int r8 = r4 + r5;
        if (r8 >= 0) goto L33;
        if (r16 == false) goto L42;
        EdgeEffectCompat.onPullDistance(this.mEdgeGlowTop, (-r5) / getHeight(), r23 / getWidth());
        if (r22 == null) goto L31;
        getScrollFeedbackProvider().onScrollLimit(r22.getDeviceId(), r22.getSource(), r21, true);
    L31:
        if (this.mEdgeGlowBottom.isFinished() == true) goto L42;
        this.mEdgeGlowBottom.onRelease();
    L42:
        if (this.mEdgeGlowTop.isFinished() == true) goto L44;
    L47:
        postInvalidateOnAnimation();
    L48:
        if (r14 == false) goto L53;
        if (r24 != 0) goto L53;
        VelocityTracker r9 = this.mVelocityTracker;
        if (r9 == null) goto L53;
        r9.clear();
    L53:
        if (r24 != 1) goto L55;
        stopNestedScroll(r24);
        this.mEdgeGlowTop.onRelease();
        this.mEdgeGlowBottom.onRelease();
    L55:
        return r19;
    L44:
        if (this.mEdgeGlowBottom.isFinished() == false) goto L47;
        r14 = r18;
        goto L48
    L33:
        if (r8 <= r6) goto L42;
        if (r16 == false) goto L42;
        EdgeEffectCompat.onPullDistance(this.mEdgeGlowBottom, r5 / getHeight(), 1.0f - (r23 / getWidth()));
        if (r22 == null) goto L39;
        getScrollFeedbackProvider().onScrollLimit(r22.getDeviceId(), r22.getSource(), r21, false);
    L39:
        if (this.mEdgeGlowTop.isFinished() == true) goto L42;
        this.mEdgeGlowTop.onRelease();
        goto L42
    L17:
        if (hasNestedScrollingParent(r24) == true) goto L19;
        r18 = true;
    L13:
        r16 = false;
        goto L14
    L8:
        r2 = r20;
        r15 = 0;
        goto L9
    }

    private boolean shouldAbsorb(EdgeEffect r3, int r4) {
        if (r4 <= 0) goto L6;
        return true;
    L6:
        if (getSplineFlingDistance(-r4) >= (EdgeEffectCompat.getDistance(r3) * getHeight())) goto L8;
        return true;
    L8:
        return false;
    }

    int consumeFlingInVerticalStretch(int r6) {
        int r0 = getHeight();
        if (r6 > 0) goto L5;
    L11:
        if (r6 < 0) goto L13;
        return r6;
    L13:
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) == 0.0f) goto L20;
        float r1 = r0;
        int r2 = Math.round((r1 / FLING_DESTRETCH_FACTOR) * EdgeEffectCompat.onPullDistance(this.mEdgeGlowBottom, (r6 * FLING_DESTRETCH_FACTOR) / r1, 0.5f));
        if (r2 == r6) goto L18;
        this.mEdgeGlowBottom.finish();
    L18:
        return r6 - r2;
    L20:
        return r6;
    L5:
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) == 0.0f) goto L11;
        int r3 = Math.round(((-r0) / FLING_DESTRETCH_FACTOR) * EdgeEffectCompat.onPullDistance(this.mEdgeGlowTop, ((-r6) * FLING_DESTRETCH_FACTOR) / r0, 0.5f));
        if (r3 == r6) goto L10;
        this.mEdgeGlowTop.finish();
    L10:
        return r6 - r3;
    }

    private float getSplineFlingDistance(int r9) {
        double r2 = Math.log((Math.abs(r9) * INFLEXION) / (this.mPhysicalCoeff * SCROLL_FRICTION));
        float r10 = DECELERATION_RATE;
        return (float) ((this.mPhysicalCoeff * SCROLL_FRICTION) * Math.exp((r10 / (((double) r10) - 1.0d)) * r2));
    }

    private boolean edgeEffectFling(int r4) {
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) == 0.0f) goto L11;
        if (shouldAbsorb(this.mEdgeGlowTop, r4) == false) goto L8;
        this.mEdgeGlowTop.onAbsorb(r4);
        return true;
    L8:
        fling(-r4);
        return true;
    L11:
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) == 0.0f) goto L18;
        int r5 = -r4;
        if (shouldAbsorb(this.mEdgeGlowBottom, r5) == false) goto L16;
        this.mEdgeGlowBottom.onAbsorb(r5);
        return true;
    L16:
        fling(r5);
        return true;
    L18:
        return false;
    }

    private boolean stopGlowAnimations(MotionEvent r6) {
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) == 0.0f) goto L5;
        EdgeEffectCompat.onPullDistance(this.mEdgeGlowTop, 0.0f, r6.getX() / getWidth());
        boolean r0 = true;
    L7:
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) == 0.0f) goto L10;
        EdgeEffectCompat.onPullDistance(this.mEdgeGlowBottom, 0.0f, 1.0f - (r6.getX() / getWidth()));
        return true;
    L10:
        return r0;
    L5:
        r0 = false;
        goto L7
    }

    private void onSecondaryPointerUp(MotionEvent r4) {
        int r0 = r4.getActionIndex();
        if (r4.getPointerId(r0) != this.mActivePointerId) goto L11;
        if (r0 != 0) goto L6;
        int r1 = 1;
    L7:
        this.mLastMotionY = (int) r4.getY(r1);
        this.mActivePointerId = r4.getPointerId(r1);
        VelocityTracker r3 = this.mVelocityTracker;
        if (r3 == null) goto L12;
        r3.clear();
        return;
    L12:
        return;
    L6:
        r1 = 0;
        goto L7
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent r13) {
        if (r13.getAction() == 8) goto L5;
    L20:
        return false;
    L5:
        if (this.mIsBeingDragged == true) goto L20;
        if (MotionEventCompat.isFromSource(r13, 2) == false) goto L10;
        float r1 = r13.getAxisValue(9);
        int r7 = 9;
        int r9 = (int) r13.getX();
    L14:
        if (r1 == 0.0f) goto L20;
        scrollBy(-((int) (r1 * getVerticalScrollFactorCompat())), r7, r13, r9, 1, MotionEventCompat.isFromSource(r13, InputDeviceCompat.SOURCE_MOUSE));
        if (r7 == 0) goto L21;
        this.mDifferentialMotionFlingController.onMotionEvent(r13, r7);
        return true;
    L21:
        return true;
    L10:
        if (MotionEventCompat.isFromSource(r13, 4194304) == false) goto L12;
        float r4 = r13.getAxisValue(26);
        r9 = getWidth() / 2;
        r7 = 26;
        r1 = r4;
        goto L14
    L12:
        r7 = 0;
        r9 = 0;
        r1 = 0.0f;
        goto L14
    }

    private boolean canOverScroll() {
        int r0 = getOverScrollMode();
        if (r0 == 0) goto L10;
        if (r0 == 1) goto L6;
        return false;
    L6:
        if (getScrollRange() > 0) goto L10;
        return false;
    L10:
        return true;
    }

    float getVerticalScrollFactorCompat() {
        if (this.mVerticalScrollFactor != 0.0f) goto L10;
        TypedValue r0 = new TypedValue();
        Context r1 = getContext();
        if (r1.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, r0, true) == false) goto L8;
        this.mVerticalScrollFactor = r0.getDimension(r1.getResources().getDisplayMetrics());
        goto L10
    L8:
        throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
    L10:
        return this.mVerticalScrollFactor;
    }

    @Override // android.view.View
    protected void onOverScrolled(int r1, int r2, boolean r3, boolean r4) {
        super.scrollTo(r1, r2);
    }

    boolean overScrollByCompat(int r12, int r13, int r14, int r15, int r16, int r17, int r18, int r19, boolean r20) {
        int r0 = getOverScrollMode();
        if (computeHorizontalScrollRange() <= computeHorizontalScrollExtent()) goto L5;
        boolean r1 = true;
    L7:
        if (computeVerticalScrollRange() <= computeVerticalScrollExtent()) goto L9;
        boolean r2 = true;
    L10:
        if (r0 == 0) goto L15;
        if (r0 != 1) goto L14;
        if (r1 == true) goto L15;
    L14:
        boolean r3 = false;
    L16:
        if (r0 == 0) goto L21;
        if (r0 != 1) goto L20;
        if (r2 == true) goto L21;
    L20:
        boolean r4 = false;
    L22:
        int r5 = r14 + r12;
        if (r3 == true) goto L25;
        int r6 = 0;
    L26:
        int r7 = r15 + r13;
        if (r4 == true) goto L29;
        int r8 = 0;
    L30:
        int r9 = -r6;
        int r10 = r6 + r16;
        int r11 = -r8;
        int r21 = r8 + r17;
        if (r5 <= r10) goto L33;
        r5 = r10;
        boolean r22 = true;
    L36:
        if (r7 <= r21) goto L38;
        r7 = r21;
        boolean r23 = true;
    L41:
        if (r23 == true) goto L43;
    L45:
        int r24 = r5;
    L46:
        onOverScrolled(r24, r7, r22, r23);
        if (r22 == true) goto L51;
        if (r23 == true) goto L51;
        return false;
    L51:
        return true;
    L43:
        if (hasNestedScrollingParent(1) == true) goto L45;
        int r110 = r5;
        this.mScroller.springBack(r110, r7, 0, 0, 0, getScrollRange());
        r24 = r110;
        goto L46
    L38:
        if (r7 >= r11) goto L40;
        r23 = true;
        r7 = r11;
        goto L41
    L40:
        r23 = false;
        goto L41
    L33:
        if (r5 >= r9) goto L35;
        r22 = true;
        r5 = r9;
        goto L36
    L35:
        r22 = false;
        goto L36
    L29:
        r8 = r19;
        goto L30
    L25:
        r6 = r18;
    L21:
        r4 = true;
    L15:
        r3 = true;
        goto L16
    L9:
        r2 = false;
        goto L10
    L5:
        r1 = false;
        goto L7
    }

    int getScrollRange() {
        if (getChildCount() <= 0) goto L6;
        View r0 = getChildAt(0);
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        return Math.max(0, ((r0.getHeight() + r2.topMargin) + r2.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    L6:
        return 0;
    }

    private View findFocusableViewInBounds(boolean r12, int r13, int r14) {
        ArrayList r11 = getFocusables(2);
        int r0 = r11.size();
        View r1 = null;
        int r3 = 0;
        boolean r4 = false;
    L3:
        if (r3 >= r0) goto L31;
        View r5 = (View) r11.get(r3);
        int r6 = r5.getTop();
        int r7 = r5.getBottom();
        if (r13 >= r7) goto L30;
        if (r6 >= r14) goto L30;
        if (r13 >= r6) goto L11;
        if (r7 >= r14) goto L11;
        boolean r9 = true;
    L12:
        if (r1 != null) goto L14;
        r1 = r5;
        r4 = r9;
        goto L30
    L14:
        if (r12 == true) goto L16;
    L17:
        if (r12 == false) goto L19;
    L21:
        boolean r8 = false;
    L22:
        if (r4 == false) goto L26;
        if (r9 == false) goto L30;
        if (r8 == false) goto L30;
    L29:
        r1 = r5;
        goto L30
    L26:
        if (r9 == false) goto L28;
        r1 = r5;
        r4 = true;
        goto L30
    L28:
        if (r8 == false) goto L30;
    L19:
        if (r7 <= r1.getBottom()) goto L21;
    L20:
        r8 = true;
        goto L22
    L16:
        if (r6 < r1.getTop()) goto L20;
    L11:
        r9 = false;
    L30:
        r3 = r3 + 1;
        goto L3
    L31:
        return r1;
    }

    public boolean pageScroll(int r5) {
        if (r5 != 130) goto L5;
        boolean r0 = true;
    L6:
        int r3 = getHeight();
        if (r0 == false) goto L13;
        this.mTempRect.top = getScrollY() + r3;
        int r1 = getChildCount();
        if (r1 <= 0) goto L16;
        View r2 = getChildAt(r1 - 1);
        int r4 = (r2.getBottom() + ((FrameLayout.LayoutParams) r2.getLayoutParams()).bottomMargin) + getPaddingBottom();
        if ((this.mTempRect.top + r3) <= r4) goto L16;
        this.mTempRect.top = r4 - r3;
    L16:
        Rect r6 = this.mTempRect;
        r6.bottom = r6.top + r3;
        return scrollAndFocus(r5, this.mTempRect.top, this.mTempRect.bottom);
    L13:
        this.mTempRect.top = getScrollY() - r3;
        if (this.mTempRect.top >= 0) goto L16;
        this.mTempRect.top = 0;
        goto L16
    L5:
        r0 = false;
        goto L6
    }

    public boolean fullScroll(int r6) {
        if (r6 != 130) goto L5;
        boolean r0 = true;
    L6:
        int r3 = getHeight();
        this.mTempRect.top = 0;
        this.mTempRect.bottom = r3;
        if (r0 == false) goto L12;
        int r1 = getChildCount();
        if (r1 <= 0) goto L12;
        View r2 = getChildAt(r1 - 1);
        FrameLayout.LayoutParams r4 = (FrameLayout.LayoutParams) r2.getLayoutParams();
        this.mTempRect.bottom = (r2.getBottom() + r4.bottomMargin) + getPaddingBottom();
        Rect r5 = this.mTempRect;
        r5.top = r5.bottom - r3;
    L12:
        return scrollAndFocus(r6, this.mTempRect.top, this.mTempRect.bottom);
    L5:
        r0 = false;
        goto L6
    }

    private boolean scrollAndFocus(int r7, int r8, int r9) {
        int r0 = getHeight();
        int r1 = getScrollY();
        int r2 = r0 + r1;
        boolean r3 = false;
        if (r7 != 33) goto L5;
        boolean r4 = true;
    L6:
        View r5 = findFocusableViewInBounds(r4, r8, r9);
        if (r5 != null) goto L9;
        r5 = this;
    L9:
        if (r8 < r1) goto L12;
        if (r9 > r2) goto L12;
    L17:
        if (r5 == findFocus()) goto L19;
        r5.requestFocus(r7);
    L19:
        return r3;
    L12:
        if (r4 == false) goto L14;
        int r10 = r8 - r1;
    L15:
        scrollBy(r10, 0, 1, true);
        r3 = true;
        goto L17
    L14:
        r10 = r9 - r2;
        goto L15
    L5:
        r4 = false;
        goto L6
    }

    public boolean arrowScroll(int r9) {
        View r0 = findFocus();
        if (r0 != this) goto L5;
        r0 = null;
    L5:
        View r1 = FocusFinder.getInstance().findNextFocus(this, r0, r9);
        int r2 = getMaxScrollAmount();
        if (r1 == null) goto L11;
        if (isWithinDeltaOfScreen(r1, r2, getHeight()) == false) goto L11;
        r1.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(r1, this.mTempRect);
        scrollBy(computeScrollDeltaToGetChildRectOnScreen(this.mTempRect), 0, 1, true);
        r1.requestFocus(r9);
    L25:
        if (r0 != null) goto L27;
    L31:
        return true;
    L27:
        if (r0.isFocused() == false) goto L31;
        if (isOffScreen(r0) == false) goto L31;
        int r10 = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(r10);
    L11:
        if (r9 == 33) goto L13;
    L15:
        if (r9 == 130) goto L17;
    L19:
        if (r2 != 0) goto L21;
        return false;
    L21:
        if (r9 == 130) goto L24;
        r2 = -r2;
    L24:
        scrollBy(r2, 0, 1, true);
        goto L25
    L17:
        if (getChildCount() <= 0) goto L19;
        View r3 = getChildAt(0);
        FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) r3.getLayoutParams();
        r2 = Math.min((r3.getBottom() + r6.bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), r2);
        goto L19
    L13:
        if (getScrollY() >= r2) goto L15;
        r2 = getScrollY();
        goto L19
    }

    private boolean isOffScreen(View r3) {
        return !isWithinDeltaOfScreen(r3, 0, getHeight());
    }

    private boolean isWithinDeltaOfScreen(View r2, int r3, int r4) {
        r2.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(r2, this.mTempRect);
        if ((this.mTempRect.bottom + r3) >= getScrollY()) goto L5;
        return false;
    L5:
        if ((this.mTempRect.top - r3) > (getScrollY() + r4)) goto L10;
        return true;
    L10:
        return false;
    }

    private void doScrollY(int r3) {
        if (r3 != 0) goto L4;
        return;
    L4:
        if (this.mSmoothScrollingEnabled == false) goto L7;
        smoothScrollBy(0, r3);
        return;
    L7:
        scrollBy(0, r3);
    }

    public final void smoothScrollBy(int r3, int r4) {
        smoothScrollBy(r3, r4, 250, false);
    }

    public final void smoothScrollBy(int r2, int r3, int r4) {
        smoothScrollBy(r2, r3, r4, false);
    }

    private void smoothScrollBy(int r9, int r10, int r11, boolean r12) {
        if (getChildCount() != 0) goto L6;
        return;
    L6:
        if ((AnimationUtils.currentAnimationTimeMillis() - this.mLastScroll) <= 250) goto L9;
        View r0 = getChildAt(0);
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        int r2 = (r0.getHeight() + r1.topMargin) + r1.bottomMargin;
        int r3 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r4 = getScrollY();
        int r13 = r10 + r4;
        int r6 = Math.max(0, Math.min(r13, Math.max(0, r2 - r3))) - r4;
        this.mScroller.startScroll(getScrollX(), r4, 0, r6, r11);
        runAnimatedScroll(r12);
    L12:
        this.mLastScroll = AnimationUtils.currentAnimationTimeMillis();
        return;
    L9:
        if (this.mScroller.isFinished() == true) goto L11;
        abortAnimatedScroll();
    L11:
        scrollBy(r9, r10);
        goto L12
    }

    public final void smoothScrollTo(int r3, int r4) {
        smoothScrollTo(r3, r4, 250, false);
    }

    public final void smoothScrollTo(int r2, int r3, int r4) {
        smoothScrollTo(r2, r3, r4, false);
    }

    void smoothScrollTo(int r2, int r3, boolean r4) {
        smoothScrollTo(r2, r3, 250, r4);
    }

    void smoothScrollTo(int r2, int r3, int r4, boolean r5) {
        smoothScrollBy(r2 - getScrollX(), r3 - getScrollY(), r4, r5);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollRange() {
        int r0 = getChildCount();
        int r1 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (r0 != 0) goto L5;
        return r1;
    L5:
        View r2 = getChildAt(0);
        FrameLayout.LayoutParams r3 = (FrameLayout.LayoutParams) r2.getLayoutParams();
        int r4 = r2.getBottom() + r3.bottomMargin;
        int r5 = getScrollY();
        int r6 = Math.max(0, r4 - r1);
        if (r5 < 0) goto L8;
        if (r5 > r6) goto L11;
        return r4;
    L11:
        return r4 + (r5 - r6);
    L8:
        return r4 - r5;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View r2, int r3, int r4) {
        ViewGroup.LayoutParams r5 = r2.getLayoutParams();
        r2.measure(getChildMeasureSpec(r3, getPaddingLeft() + getPaddingRight(), r5.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View r1, int r2, int r3, int r4, int r5) {
        ViewGroup.MarginLayoutParams r6 = (ViewGroup.MarginLayoutParams) r1.getLayoutParams();
        r1.measure(getChildMeasureSpec(r2, (((getPaddingLeft() + getPaddingRight()) + r6.leftMargin) + r6.rightMargin) + r3, r6.width), View.MeasureSpec.makeMeasureSpec(r6.topMargin + r6.bottomMargin, 0));
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mScroller.isFinished() == false) goto L5;
        return;
    L5:
        this.mScroller.computeScrollOffset();
        int r1 = this.mScroller.getCurrY();
        int r2 = consumeFlingInVerticalStretch(r1 - this.mLastScrollerY);
        this.mLastScrollerY = r1;
        int[] r3 = this.mScrollConsumed;
        r3[1] = 0;
        dispatchNestedPreScroll(0, r2, r3, null, 1);
        int r4 = r2 - this.mScrollConsumed[1];
        int r6 = getScrollRange();
        if (Build.VERSION.SDK_INT < 35) goto L8;
        Api35Impl.setFrameContentVelocity(this, Math.abs(this.mScroller.getCurrVelocity()));
    L8:
        if (r4 == 0) goto L11;
        int r5 = getScrollY();
        overScrollByCompat(0, r4, getScrollX(), r5, 0, r6, 0, 0, false);
        int r7 = getScrollY() - r5;
        int r8 = r4 - r7;
        int[] r9 = this.mScrollConsumed;
        r9[1] = 0;
        dispatchNestedScroll(0, r7, 0, r8, this.mScrollOffset, 1, r9);
        r4 = r8 - this.mScrollConsumed[1];
    L11:
        if (r4 == 0) goto L25;
        int r10 = getOverScrollMode();
        if (r10 == 0) goto L16;
        if (r10 != 1) goto L23;
        if (r6 > 0) goto L16;
    L23:
        abortAnimatedScroll();
    L16:
        if (r4 >= 0) goto L21;
        if (this.mEdgeGlowTop.isFinished() == false) goto L23;
        this.mEdgeGlowTop.onAbsorb((int) this.mScroller.getCurrVelocity());
        goto L23
    L21:
        if (this.mEdgeGlowBottom.isFinished() == false) goto L23;
        this.mEdgeGlowBottom.onAbsorb((int) this.mScroller.getCurrVelocity());
    L25:
        if (this.mScroller.isFinished() == true) goto L28;
        postInvalidateOnAnimation();
        return;
    L28:
        stopNestedScroll(1);
    }

    private int releaseVerticalGlow(int r4, float r5) {
        float r6 = r5 / getWidth();
        float r7 = r4 / getHeight();
        float r1 = 0.0f;
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) == 0.0f) goto L9;
        float r8 = -EdgeEffectCompat.onPullDistance(this.mEdgeGlowTop, -r7, r6);
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowTop) != 0.0f) goto L7;
        this.mEdgeGlowTop.onRelease();
    L7:
        r1 = r8;
    L13:
        int r9 = Math.round(r1 * getHeight());
        if (r9 == 0) goto L16;
        invalidate();
    L16:
        return r9;
    L9:
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) == 0.0f) goto L13;
        r8 = EdgeEffectCompat.onPullDistance(this.mEdgeGlowBottom, r7, 1.0f - r6);
        if (EdgeEffectCompat.getDistance(this.mEdgeGlowBottom) != 0.0f) goto L7;
        this.mEdgeGlowBottom.onRelease();
        goto L7
    }

    private void runAnimatedScroll(boolean r2) {
        if (r2 == false) goto L5;
        startNestedScroll(2, 1);
    L6:
        this.mLastScrollerY = getScrollY();
        postInvalidateOnAnimation();
        return;
    L5:
        stopNestedScroll(1);
        goto L6
    }

    private void abortAnimatedScroll() {
        this.mScroller.abortAnimation();
        stopNestedScroll(1);
    }

    private void scrollToChild(View r2) {
        r2.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(r2, this.mTempRect);
        int r3 = computeScrollDeltaToGetChildRectOnScreen(this.mTempRect);
        if (r3 == 0) goto L6;
        scrollBy(0, r3);
        return;
    }

    private boolean scrollToChildRect(Rect r3, boolean r4) {
        int r5 = computeScrollDeltaToGetChildRectOnScreen(r3);
        if (r5 == 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L11;
        if (r4 == false) goto L10;
        scrollBy(0, r5);
        return r1;
    L10:
        smoothScrollBy(0, r5);
    L11:
        return r1;
    L5:
        r1 = false;
        goto L6
    }

    protected int computeScrollDeltaToGetChildRectOnScreen(Rect r11) {
        if (getChildCount() != 0) goto L5;
        return 0;
    L5:
        int r0 = getHeight();
        int r2 = getScrollY();
        int r3 = r2 + r0;
        int r4 = getVerticalFadingEdgeLength();
        if (r11.top <= 0) goto L8;
        r2 = r2 + r4;
    L8:
        View r5 = getChildAt(0);
        FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) r5.getLayoutParams();
        if (r11.bottom >= ((r5.getHeight() + r6.topMargin) + r6.bottomMargin)) goto L11;
        int r7 = r3 - r4;
    L13:
        if (r11.bottom <= r7) goto L23;
        if (r11.top <= r2) goto L23;
        if (r11.height() <= r0) goto L19;
        int r10 = r11.top - r2;
    L21:
        return Math.min(r10, (r5.getBottom() + r6.bottomMargin) - r3);
    L19:
        r10 = r11.bottom - r7;
    L23:
        if (r11.top < r2) goto L25;
    L32:
        return 0;
    L25:
        if (r11.bottom >= r7) goto L32;
        if (r11.height() <= r0) goto L29;
        int r1 = 0 - (r7 - r11.bottom);
    L31:
        return Math.max(r1, -getScrollY());
    L29:
        r1 = 0 - (r2 - r11.top);
        goto L31
    L11:
        r7 = r3;
        goto L13
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View r2, View r3) {
        if (this.mIsLayoutDirty == true) goto L5;
        scrollToChild(r3);
    L6:
        super.requestChildFocus(r2, r3);
        return;
    L5:
        this.mChildToScrollTo = r3;
        goto L6
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int r3, Rect r4) {
        if (r3 != 2) goto L6;
        r3 = 130;
    L8:
        if (r4 != null) goto L10;
        View r0 = FocusFinder.getInstance().findNextFocus(this, null, r3);
    L12:
        if (r0 != null) goto L15;
        return false;
    L15:
        if (isOffScreen(r0) == false) goto L18;
        return false;
    L18:
        return r0.requestFocus(r3, r4);
    L10:
        r0 = FocusFinder.getInstance().findNextFocusFromRect(this, r4, r3);
        goto L12
    L6:
        if (r3 != 1) goto L8;
        r3 = 33;
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View r3, Rect r4, boolean r5) {
        r4.offset(r3.getLeft() - r3.getScrollX(), r3.getTop() - r3.getScrollY());
        return scrollToChildRect(r4, r5);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.mIsLayoutDirty = true;
        super.requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        super.onLayout(r2, r3, r4, r5, r6);
        int r7 = 0;
        this.mIsLayoutDirty = false;
        View r8 = this.mChildToScrollTo;
        if (r8 != null) goto L5;
    L7:
        this.mChildToScrollTo = null;
        if (this.mIsLaidOut == false) goto L10;
    L18:
        scrollTo(getScrollX(), getScrollY());
        this.mIsLaidOut = true;
        return;
    L10:
        if (this.mSavedState == null) goto L13;
        scrollTo(getScrollX(), this.mSavedState.scrollPosition);
        this.mSavedState = null;
    L13:
        if (getChildCount() <= 0) goto L15;
        View r9 = getChildAt(0);
        FrameLayout.LayoutParams r10 = (FrameLayout.LayoutParams) r9.getLayoutParams();
        r7 = (r9.getMeasuredHeight() + r10.topMargin) + r10.bottomMargin;
    L15:
        int r11 = ((r6 - r4) - getPaddingTop()) - getPaddingBottom();
        int r12 = getScrollY();
        int r13 = clamp(r12, r11, r7);
        if (r13 == r12) goto L18;
        scrollTo(getScrollX(), r13);
        goto L18
    L5:
        if (isViewDescendantOf(r8, this) == false) goto L7;
        scrollToChild(this.mChildToScrollTo);
        goto L7
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsLaidOut = false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        View r5 = findFocus();
        if (r5 == null) goto L10;
        if (this != r5) goto L7;
        return;
    L7:
        if (isWithinDeltaOfScreen(r5, 0, r4) == false) goto L11;
        r5.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(r5, this.mTempRect);
        doScrollY(computeScrollDeltaToGetChildRectOnScreen(this.mTempRect));
        return;
    L11:
        return;
    }

    private static boolean isViewDescendantOf(View r2, View r3) {
        if (r2 != r3) goto L5;
        return true;
    L5:
        Object r4 = r2.getParent();
        if ((r4 instanceof ViewGroup) == true) goto L8;
        return false;
    L8:
        if (isViewDescendantOf((View) r4, r3) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public void fling(int r13) {
        if (getChildCount() <= 0) goto L8;
        this.mScroller.fling(getScrollX(), getScrollY(), 0, r13, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
        runAnimatedScroll(true);
        if (Build.VERSION.SDK_INT < 35) goto L9;
        Api35Impl.setFrameContentVelocity(this, Math.abs(this.mScroller.getCurrVelocity()));
        return;
    L9:
        return;
    }

    @Override // android.view.View
    public void scrollTo(int r7, int r8) {
        if (getChildCount() <= 0) goto L10;
        View r0 = getChildAt(0);
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        int r2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int r3 = (r0.getWidth() + r1.leftMargin) + r1.rightMargin;
        int r4 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r5 = (r0.getHeight() + r1.topMargin) + r1.bottomMargin;
        int r9 = clamp(r7, r2, r3);
        int r10 = clamp(r8, r4, r5);
        if (r9 == getScrollX()) goto L7;
    L8:
        super.scrollTo(r9, r10);
        return;
    L7:
        if (r10 != getScrollY()) goto L8;
        return;
    }

    @Override // android.view.View
    public void draw(Canvas r10) {
        super.draw(r10);
        int r0 = getScrollY();
        int r2 = 0;
        if (this.mEdgeGlowTop.isFinished() == true) goto L16;
        int r1 = r10.save();
        int r3 = getWidth();
        int r4 = getHeight();
        int r5 = Math.min(0, r0);
        if (Api21Impl.getClipToPadding(this) == false) goto L7;
        r3 = r3 - (getPaddingLeft() + getPaddingRight());
        int r6 = getPaddingLeft();
    L9:
        if (Api21Impl.getClipToPadding(this) == false) goto L11;
        r4 = r4 - (getPaddingTop() + getPaddingBottom());
        r5 = r5 + getPaddingTop();
    L11:
        r10.translate(r6, r5);
        this.mEdgeGlowTop.setSize(r3, r4);
        if (this.mEdgeGlowTop.draw(r10) == false) goto L14;
        postInvalidateOnAnimation();
    L14:
        r10.restoreToCount(r1);
        goto L16
    L7:
        r6 = 0;
    L16:
        if (this.mEdgeGlowBottom.isFinished() == true) goto L28;
        int r7 = r10.save();
        int r8 = getWidth();
        int r9 = getHeight();
        int r11 = Math.max(getScrollRange(), r0) + r9;
        if (Api21Impl.getClipToPadding(this) == false) goto L21;
        r8 = r8 - (getPaddingLeft() + getPaddingRight());
        r2 = getPaddingLeft();
    L21:
        if (Api21Impl.getClipToPadding(this) == false) goto L23;
        r9 = r9 - (getPaddingTop() + getPaddingBottom());
        r11 = r11 - getPaddingBottom();
    L23:
        r10.translate(r2 - r8, r11);
        r10.rotate(180.0f, r8, 0.0f);
        this.mEdgeGlowBottom.setSize(r8, r9);
        if (this.mEdgeGlowBottom.draw(r10) == false) goto L26;
        postInvalidateOnAnimation();
    L26:
        r10.restoreToCount(r7);
        return;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r2);
        return;
    L6:
        SavedState r3 = (SavedState) r2;
        super.onRestoreInstanceState(r3.getSuperState());
        this.mSavedState = r3;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        r1.scrollPosition = getScrollY();
        return r1;
    }

    private ScrollFeedbackProviderCompat getScrollFeedbackProvider() {
        if (this.mScrollFeedbackProvider != null) goto L6;
        this.mScrollFeedbackProvider = ScrollFeedbackProviderCompat.createProvider(this);
    L6:
        return this.mScrollFeedbackProvider;
    }
}
