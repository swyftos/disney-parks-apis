package com.disney.wdpro.support.views;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import com.disney.wdpro.dlog.DLog;
import com.sothree.slidinguppanel.ScrollableViewHelper;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DisneySlidingUpPanelLayout extends ViewGroup {
    private static final float DEFAULT_ANCHOR_POINT = 1.0f;
    private static final boolean DEFAULT_CLIP_PANEL_FLAG = true;
    private static final int DEFAULT_FADE_COLOR = -1728053248;
    private static final int DEFAULT_MIN_FLING_VELOCITY = 400;
    private static final boolean DEFAULT_OVERLAY_FLAG = false;
    private static final int DEFAULT_PANEL_HEIGHT = 68;
    private static final int DEFAULT_PARALLAX_OFFSET = 0;
    private static final int DEFAULT_SHADOW_HEIGHT = 4;
    private static final String PANEL_STATE_PARCEL = "panelState";
    private static final String SUPER_PARCEL = "superParcel";
    private boolean isReturnToAnchorEnabled;
    private float mAnchorPoint;
    private boolean mClipPanel;
    private int mCoveredFadeColor;
    private final Paint mCoveredFadePaint;
    private final ViewDragHelper mDragHelper;
    private View mDragView;
    private int mDragViewResId;
    private View.OnClickListener mFadeOnClickListener;
    private boolean mFirstLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private boolean mIsScrollableViewHandlingTouch;
    private boolean mIsSlidingUp;
    private boolean mIsTouchEnabled;
    private boolean mIsUnableToDrag;
    private SlidingUpPanelLayout.PanelState mLastNotDraggingSlideState;
    private View mMainView;
    private int mMinFlingVelocity;
    private boolean mOverlayContent;
    private int mPanelHeight;
    private List<SlidingUpPanelLayout.PanelSlideListener> mPanelSlideListeners;
    private int mParallaxOffset;
    private float mPrevMotionY;
    private View mScrollableView;
    private ScrollableViewHelper mScrollableViewHelper;
    private int mScrollableViewResId;
    private final Drawable mShadowDrawable;
    private int mShadowHeight;
    private float mSlideOffset;
    private int mSlideRange;
    private SlidingUpPanelLayout.PanelState mSlideState;
    private View mSlideableView;
    private final Rect mTmpRect;
    private static final SlidingUpPanelLayout.PanelState DEFAULT_SLIDE_STATE = SlidingUpPanelLayout.PanelState.COLLAPSED;
    private static final int[] DEFAULT_ATTRS = {R.attr.gravity};

    public static class SimplePanelSlideListener implements SlidingUpPanelLayout.PanelSlideListener {
        @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
        public void onPanelSlide(View panel, float slideOffset) {
        }

        @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
        public void onPanelStateChanged(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
        }
    }

    public DisneySlidingUpPanelLayout(Context context) {
        this(context, null);
    }

    public DisneySlidingUpPanelLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public DisneySlidingUpPanelLayout(Context context, AttributeSet attrs, int defStyle) {
        Interpolator interpolatorLoadInterpolator;
        super(context, attrs, defStyle);
        this.mMinFlingVelocity = DEFAULT_MIN_FLING_VELOCITY;
        this.mCoveredFadeColor = DEFAULT_FADE_COLOR;
        this.mCoveredFadePaint = new Paint();
        this.mPanelHeight = -1;
        this.mShadowHeight = -1;
        this.mParallaxOffset = -1;
        this.mOverlayContent = false;
        this.mClipPanel = true;
        this.mDragViewResId = -1;
        this.mScrollableViewHelper = new ScrollableViewHelper();
        SlidingUpPanelLayout.PanelState panelState = DEFAULT_SLIDE_STATE;
        this.mSlideState = panelState;
        this.mLastNotDraggingSlideState = panelState;
        this.mAnchorPoint = 1.0f;
        this.mIsScrollableViewHandlingTouch = false;
        this.mPanelSlideListeners = new ArrayList();
        this.mFirstLayout = true;
        this.mTmpRect = new Rect();
        AnonymousClass1 anonymousClass1 = null;
        if (isInEditMode()) {
            this.mShadowDrawable = null;
            this.mDragHelper = null;
            return;
        }
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, DEFAULT_ATTRS);
            setGravity(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attrs, com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout);
            this.mPanelHeight = typedArrayObtainStyledAttributes2.getDimensionPixelSize(com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout_umanoPanelHeight, -1);
            this.mShadowHeight = typedArrayObtainStyledAttributes2.getDimensionPixelSize(com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout_umanoShadowHeight, -1);
            this.mParallaxOffset = typedArrayObtainStyledAttributes2.getDimensionPixelSize(com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout_umanoParallaxOffset, -1);
            this.mMinFlingVelocity = typedArrayObtainStyledAttributes2.getInt(com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout_umanoFlingVelocity, DEFAULT_MIN_FLING_VELOCITY);
            this.mCoveredFadeColor = typedArrayObtainStyledAttributes2.getColor(com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout_umanoFadeColor, DEFAULT_FADE_COLOR);
            this.mDragViewResId = typedArrayObtainStyledAttributes2.getResourceId(com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout_umanoDragView, -1);
            this.mScrollableViewResId = typedArrayObtainStyledAttributes2.getResourceId(com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout_umanoScrollableView, -1);
            this.mOverlayContent = typedArrayObtainStyledAttributes2.getBoolean(com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout_umanoOverlay, false);
            this.mClipPanel = typedArrayObtainStyledAttributes2.getBoolean(com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout_umanoClipPanel, true);
            this.mAnchorPoint = typedArrayObtainStyledAttributes2.getFloat(com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout_umanoAnchorPoint, 1.0f);
            this.mSlideState = SlidingUpPanelLayout.PanelState.values()[typedArrayObtainStyledAttributes2.getInt(com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout_umanoInitialState, panelState.ordinal())];
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(com.sothree.slidinguppanel.library.R.styleable.SlidingUpPanelLayout_umanoScrollInterpolator, -1);
            interpolatorLoadInterpolator = resourceId != -1 ? AnimationUtils.loadInterpolator(context, resourceId) : null;
            typedArrayObtainStyledAttributes2.recycle();
        } else {
            interpolatorLoadInterpolator = null;
        }
        float f = context.getResources().getDisplayMetrics().density;
        if (this.mPanelHeight == -1) {
            this.mPanelHeight = (int) ((68.0f * f) + 0.5f);
        }
        if (this.mShadowHeight == -1) {
            this.mShadowHeight = (int) ((4.0f * f) + 0.5f);
        }
        if (this.mParallaxOffset == -1) {
            this.mParallaxOffset = (int) (0.0f * f);
        }
        this.mShadowDrawable = this.mShadowHeight > 0 ? getResources().getDrawable(this.mIsSlidingUp ? com.sothree.slidinguppanel.library.R.drawable.above_shadow : com.sothree.slidinguppanel.library.R.drawable.below_shadow, null) : null;
        setWillNotDraw(false);
        ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(this, 0.5f, interpolatorLoadInterpolator, new DragHelperCallback(this, anonymousClass1));
        this.mDragHelper = viewDragHelperCreate;
        viewDragHelperCreate.setMinVelocity(this.mMinFlingVelocity * f);
        this.mIsTouchEnabled = true;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.mDragViewResId;
        if (i != -1) {
            setDragView(findViewById(i));
        }
        int i2 = this.mScrollableViewResId;
        if (i2 != -1) {
            setScrollableView(findViewById(i2));
        }
    }

    public void setGravity(int gravity) {
        if (gravity != 48 && gravity != 80) {
            throw new IllegalArgumentException("gravity must be set to either top or bottom");
        }
        this.mIsSlidingUp = gravity == 80;
        if (this.mFirstLayout) {
            return;
        }
        requestLayout();
    }

    public void setCoveredFadeColor(int color) {
        this.mCoveredFadeColor = color;
        requestLayout();
    }

    public int getCoveredFadeColor() {
        return this.mCoveredFadeColor;
    }

    public void setTouchEnabled(boolean enabled) {
        this.mIsTouchEnabled = enabled;
    }

    public boolean isTouchEnabled() {
        return (!this.mIsTouchEnabled || this.mSlideableView == null || this.mSlideState == SlidingUpPanelLayout.PanelState.HIDDEN) ? false : true;
    }

    public void setReturnToAnchorEnabled(boolean enabled) {
        this.isReturnToAnchorEnabled = enabled;
    }

    public void setPanelHeight(int val) {
        if (getPanelHeight() == val) {
            return;
        }
        this.mPanelHeight = val;
        if (!this.mFirstLayout) {
            requestLayout();
        }
        if (getPanelState() == SlidingUpPanelLayout.PanelState.COLLAPSED) {
            smoothToBottom();
            invalidate();
        }
    }

    protected void smoothToBottom() {
        smoothSlideTo(0.0f, 0);
    }

    public int getShadowHeight() {
        return this.mShadowHeight;
    }

    public void setShadowHeight(int val) {
        this.mShadowHeight = val;
        if (this.mFirstLayout) {
            return;
        }
        invalidate();
    }

    public int getPanelHeight() {
        return this.mPanelHeight;
    }

    public int getCurrentParallaxOffset() {
        int iMax = (int) (this.mParallaxOffset * Math.max(this.mSlideOffset, 0.0f));
        return this.mIsSlidingUp ? -iMax : iMax;
    }

    public void setParallaxOffset(int val) {
        this.mParallaxOffset = val;
        if (this.mFirstLayout) {
            return;
        }
        requestLayout();
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public void setMinFlingVelocity(int val) {
        this.mMinFlingVelocity = val;
    }

    public void addPanelSlideListener(SlidingUpPanelLayout.PanelSlideListener listener) {
        this.mPanelSlideListeners.add(listener);
    }

    public void removePanelSlideListener(SlidingUpPanelLayout.PanelSlideListener listener) {
        this.mPanelSlideListeners.remove(listener);
    }

    public void setFadeOnClickListener(View.OnClickListener listener) {
        this.mFadeOnClickListener = listener;
    }

    public void setDragView(View dragView) {
        View view = this.mDragView;
        if (view != null) {
            view.setOnClickListener(null);
        }
        this.mDragView = dragView;
        if (dragView == null) {
            return;
        }
        dragView.setClickable(true);
        this.mDragView.setFocusable(false);
        this.mDragView.setFocusableInTouchMode(false);
        this.mDragView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.DisneySlidingUpPanelLayout$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m150x4d6d4676(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setDragView$0$com-disney-wdpro-support-views-DisneySlidingUpPanelLayout, reason: not valid java name */
    /* synthetic */ void m150x4d6d4676(View view) {
        if (isEnabled() && isTouchEnabled()) {
            if (this.mSlideState == SlidingUpPanelLayout.PanelState.EXPANDED || this.mSlideState == SlidingUpPanelLayout.PanelState.ANCHORED) {
                setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
            } else if (this.mAnchorPoint < 1.0f) {
                setPanelState(SlidingUpPanelLayout.PanelState.ANCHORED);
            } else {
                setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED);
            }
        }
    }

    public void setDragView(int dragViewResId) {
        this.mDragViewResId = dragViewResId;
        setDragView(findViewById(dragViewResId));
    }

    public void setScrollableView(View scrollableView) {
        this.mScrollableView = scrollableView;
    }

    public void setScrollableViewHelper(ScrollableViewHelper helper) {
        this.mScrollableViewHelper = helper;
    }

    public void setAnchorPoint(float anchorPoint) {
        if (anchorPoint <= 0.0f || anchorPoint > 1.0f) {
            return;
        }
        this.mAnchorPoint = anchorPoint;
        this.mFirstLayout = true;
        requestLayout();
    }

    public float getAnchorPoint() {
        return this.mAnchorPoint;
    }

    public void setOverlayed(boolean overlayed) {
        this.mOverlayContent = overlayed;
    }

    public boolean isOverlayed() {
        return this.mOverlayContent;
    }

    public void setClipPanel(boolean clip) {
        this.mClipPanel = clip;
    }

    public boolean isClipPanel() {
        return this.mClipPanel;
    }

    void dispatchOnPanelSlide(View panel) {
        Iterator<SlidingUpPanelLayout.PanelSlideListener> it = this.mPanelSlideListeners.iterator();
        while (it.hasNext()) {
            it.next().onPanelSlide(panel, this.mSlideOffset);
        }
    }

    void dispatchOnPanelStateChanged(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
        Iterator<SlidingUpPanelLayout.PanelSlideListener> it = this.mPanelSlideListeners.iterator();
        while (it.hasNext()) {
            it.next().onPanelStateChanged(panel, previousState, newState);
        }
        sendAccessibilityEvent(32);
    }

    void updateObscuredViewVisibility() {
        int left;
        int right;
        int top;
        int bottom;
        if (getChildCount() == 0) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int width = getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        View view = this.mSlideableView;
        int i = 0;
        if (view == null || !hasOpaqueBackground(view)) {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        } else {
            left = this.mSlideableView.getLeft();
            right = this.mSlideableView.getRight();
            top = this.mSlideableView.getTop();
            bottom = this.mSlideableView.getBottom();
        }
        View childAt = getChildAt(0);
        int iMax = Math.max(paddingLeft, childAt.getLeft());
        int iMax2 = Math.max(paddingTop, childAt.getTop());
        int iMin = Math.min(width, childAt.getRight());
        int iMin2 = Math.min(height, childAt.getBottom());
        if (iMax >= left && iMax2 >= top && iMin <= right && iMin2 <= bottom) {
            i = 4;
        }
        childAt.setVisibility(i);
    }

    void setAllChildrenVisible() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    private static boolean hasOpaqueBackground(View v) {
        Drawable background = v.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode != 1073741824) {
            throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
        }
        if (mode2 != 1073741824) {
            throw new IllegalStateException("Height must have an exact value or MATCH_PARENT");
        }
        int childCount = getChildCount();
        if (childCount != 2) {
            throw new IllegalStateException("Sliding up panel layout must have exactly 2 children!");
        }
        this.mMainView = getChildAt(0);
        View childAt = getChildAt(1);
        this.mSlideableView = childAt;
        if (this.mDragView == null) {
            setDragView(childAt);
        }
        if (this.mSlideableView.getVisibility() != 0) {
            this.mSlideState = SlidingUpPanelLayout.PanelState.HIDDEN;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i = 0; i < childCount; i++) {
            View childAt2 = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
            if (childAt2.getVisibility() != 8 || i != 0) {
                onMeasureChild(childAt2, layoutParams, paddingTop, paddingLeft);
            }
        }
        setMeasuredDimension(size, size2);
    }

    private void onMeasureChild(View child, LayoutParams lp, int layoutHeight, int layoutWidth) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        if (child == this.mMainView) {
            if (!this.mOverlayContent && this.mSlideState != SlidingUpPanelLayout.PanelState.HIDDEN) {
                layoutHeight -= this.mPanelHeight;
            }
            layoutWidth -= lp.leftMargin + lp.rightMargin;
        } else if (child == this.mSlideableView) {
            layoutHeight -= lp.topMargin;
        }
        if (lp.width == -2) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(layoutWidth, Integer.MIN_VALUE);
        } else if (lp.width == -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(layoutWidth, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(lp.width, 1073741824);
        }
        if (lp.height == -2) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(layoutHeight, Integer.MIN_VALUE);
        } else {
            float weight = lp.getWeight();
            if (weight > 0.0f && weight < 1.0f) {
                layoutHeight = (int) (layoutHeight * weight);
            } else if (lp.height != -1) {
                layoutHeight = lp.height;
            }
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(layoutHeight, 1073741824);
        }
        child.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        View view = this.mSlideableView;
        if (child == view) {
            this.mSlideRange = view.getMeasuredHeight() - this.mPanelHeight;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        try {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int childCount = getChildCount();
            if (this.mFirstLayout) {
                this.mSlideOffset = onLayoutFirstLayout(this.mSlideState);
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (childAt.getVisibility() != 8 || (i != 0 && !this.mFirstLayout)) {
                    int measuredHeight = childAt.getMeasuredHeight();
                    int iComputePanelTopPosition = childAt == this.mSlideableView ? computePanelTopPosition(this.mSlideOffset) : paddingTop;
                    if (!this.mIsSlidingUp && childAt == this.mMainView && !this.mOverlayContent) {
                        iComputePanelTopPosition = computePanelTopPosition(this.mSlideOffset) + this.mSlideableView.getMeasuredHeight();
                    }
                    int i2 = layoutParams.leftMargin + paddingLeft;
                    childAt.layout(i2, iComputePanelTopPosition, childAt.getMeasuredWidth() + i2, measuredHeight + iComputePanelTopPosition);
                }
            }
            if (this.mFirstLayout) {
                updateObscuredViewVisibility();
            }
            applyParallaxForCurrentSlideOffset();
            this.mFirstLayout = false;
        } catch (IllegalArgumentException e) {
            DLog.e("SlidingUpPanelLayout", new Object[]{e});
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.views.DisneySlidingUpPanelLayout$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState;

        static {
            int[] iArr = new int[SlidingUpPanelLayout.PanelState.values().length];
            $SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState = iArr;
            try {
                iArr[SlidingUpPanelLayout.PanelState.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState[SlidingUpPanelLayout.PanelState.ANCHORED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState[SlidingUpPanelLayout.PanelState.HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState[SlidingUpPanelLayout.PanelState.COLLAPSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private float onLayoutFirstLayout(SlidingUpPanelLayout.PanelState mSlideState) {
        int i = AnonymousClass1.$SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState[mSlideState.ordinal()];
        if (i == 1) {
            return 1.0f;
        }
        if (i == 2) {
            return this.mAnchorPoint;
        }
        if (i != 3) {
            return 0.0f;
        }
        return computeSlideOffset(computePanelTopPosition(0.0f) + (this.mIsSlidingUp ? this.mPanelHeight : -this.mPanelHeight));
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (h != oldh) {
            this.mFirstLayout = true;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (this.mIsScrollableViewHandlingTouch || !isTouchEnabled()) {
            this.mDragHelper.abort();
            return false;
        }
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            return isInterceptActionDown(ev);
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                return isInterceptActionMove(ev);
            }
            if (actionMasked != 3) {
                return this.mDragHelper.shouldInterceptTouchEvent(ev);
            }
        }
        return isInterceptActionUp(ev);
    }

    private boolean isInterceptActionDown(MotionEvent ev) {
        float x = ev.getX();
        float y = ev.getY();
        this.mIsUnableToDrag = false;
        this.mInitialMotionX = x;
        this.mInitialMotionY = y;
        if (!isViewUnder(this.mDragView, (int) x, (int) y)) {
            this.mDragHelper.cancel();
            this.mIsUnableToDrag = true;
            return false;
        }
        return this.mDragHelper.shouldInterceptTouchEvent(ev);
    }

    private boolean isInterceptActionMove(MotionEvent ev) {
        float x = ev.getX();
        float y = ev.getY();
        float fAbs = Math.abs(x - this.mInitialMotionX);
        float fAbs2 = Math.abs(y - this.mInitialMotionY);
        if (fAbs2 > this.mDragHelper.getTouchSlop() && fAbs > fAbs2) {
            this.mDragHelper.cancel();
            this.mIsUnableToDrag = true;
            return false;
        }
        return this.mDragHelper.shouldInterceptTouchEvent(ev);
    }

    private boolean isInterceptActionUp(MotionEvent ev) {
        float x = ev.getX();
        float y = ev.getY();
        float fAbs = Math.abs(x - this.mInitialMotionX);
        float fAbs2 = Math.abs(y - this.mInitialMotionY);
        int touchSlop = this.mDragHelper.getTouchSlop();
        if (this.mDragHelper.isDragging()) {
            this.mDragHelper.processTouchEvent(ev);
            return true;
        }
        float f = touchSlop;
        if (fAbs2 <= f && fAbs <= f && this.mSlideOffset > 0.0f && !isViewUnder(this.mSlideableView, (int) this.mInitialMotionX, (int) this.mInitialMotionY) && this.mFadeOnClickListener != null) {
            playSoundEffect(0);
            this.mFadeOnClickListener.onClick(this);
            return true;
        }
        return this.mDragHelper.shouldInterceptTouchEvent(ev);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        if (!isEnabled() || !isTouchEnabled()) {
            return super.onTouchEvent(ev);
        }
        try {
            this.mDragHelper.processTouchEvent(ev);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        int actionMasked = ev.getActionMasked();
        if (!isEnabled() || !isTouchEnabled() || (this.mIsUnableToDrag && actionMasked != 0)) {
            this.mDragHelper.abort();
            return super.dispatchTouchEvent(ev);
        }
        float y = ev.getY();
        if (actionMasked == 0) {
            return dispatchTouchEventActionDown(ev, y);
        }
        if (actionMasked == 1) {
            return dispatchTouchEventActionUp(ev);
        }
        if (actionMasked == 2) {
            return dispatchTouchEventActionMove(ev, y);
        }
        return super.dispatchTouchEvent(ev);
    }

    private boolean dispatchTouchEventActionDown(MotionEvent ev, float y) {
        this.mIsScrollableViewHandlingTouch = false;
        this.mPrevMotionY = y;
        return super.dispatchTouchEvent(ev);
    }

    private boolean dispatchTouchEventActionMove(MotionEvent ev, float y) {
        float f = y - this.mPrevMotionY;
        this.mPrevMotionY = y;
        if (!isViewUnder(this.mScrollableView, (int) this.mInitialMotionX, (int) this.mInitialMotionY)) {
            return super.dispatchTouchEvent(ev);
        }
        boolean z = this.mIsSlidingUp;
        if ((z ? 1 : -1) * f > 0.0f) {
            if (this.mScrollableViewHelper.getScrollableViewScrollPosition(this.mScrollableView, z) > 0) {
                this.mIsScrollableViewHandlingTouch = true;
                return super.dispatchTouchEvent(ev);
            }
            if (this.mIsScrollableViewHandlingTouch) {
                MotionEvent motionEventObtain = MotionEvent.obtain(ev);
                motionEventObtain.setAction(3);
                super.dispatchTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                ev.setAction(0);
            }
            this.mIsScrollableViewHandlingTouch = false;
            return onTouchEvent(ev);
        }
        if (f * (z ? 1 : -1) >= 0.0f) {
            return super.dispatchTouchEvent(ev);
        }
        if (this.mSlideOffset < 1.0f) {
            this.mIsScrollableViewHandlingTouch = false;
            return onTouchEvent(ev);
        }
        if (!this.mIsScrollableViewHandlingTouch && this.mDragHelper.isDragging()) {
            this.mDragHelper.cancel();
            ev.setAction(0);
        }
        this.mIsScrollableViewHandlingTouch = true;
        return super.dispatchTouchEvent(ev);
    }

    private boolean dispatchTouchEventActionUp(MotionEvent ev) {
        if (this.mIsScrollableViewHandlingTouch) {
            this.mDragHelper.setDragState(0);
        }
        return super.dispatchTouchEvent(ev);
    }

    private boolean isViewUnder(View view, int x, int y) {
        int i;
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr2);
        int i2 = iArr2[0] + x;
        int i3 = iArr2[1] + y;
        int i4 = iArr[0];
        return i2 >= i4 && i2 < i4 + view.getWidth() && i3 >= (i = iArr[1]) && i3 < i + view.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int computePanelTopPosition(float slideOffset) {
        View view = this.mSlideableView;
        int measuredHeight = view != null ? view.getMeasuredHeight() : 0;
        int i = (int) (slideOffset * this.mSlideRange);
        if (this.mIsSlidingUp) {
            return ((getMeasuredHeight() - getPaddingBottom()) - this.mPanelHeight) - i;
        }
        return (getPaddingTop() - measuredHeight) + this.mPanelHeight + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float computeSlideOffset(int topPosition) {
        float f;
        int i;
        int iComputePanelTopPosition = computePanelTopPosition(0.0f);
        if (this.mIsSlidingUp) {
            f = iComputePanelTopPosition - topPosition;
            i = this.mSlideRange;
        } else {
            f = topPosition - iComputePanelTopPosition;
            i = this.mSlideRange;
        }
        return f / i;
    }

    public SlidingUpPanelLayout.PanelState getPanelState() {
        return this.mSlideState;
    }

    public void setPanelState(SlidingUpPanelLayout.PanelState state) {
        SlidingUpPanelLayout.PanelState panelState;
        if (state == null || state == SlidingUpPanelLayout.PanelState.DRAGGING) {
            throw new IllegalArgumentException("Panel state cannot be null or DRAGGING.");
        }
        if (isEnabled()) {
            if ((!this.mFirstLayout && this.mSlideableView == null) || state == (panelState = this.mSlideState) || panelState == SlidingUpPanelLayout.PanelState.DRAGGING) {
                return;
            }
            if (this.mFirstLayout) {
                setPanelStateInternal(state);
                return;
            }
            if (this.mSlideState == SlidingUpPanelLayout.PanelState.HIDDEN) {
                this.mSlideableView.setVisibility(0);
                requestLayout();
            }
            int i = AnonymousClass1.$SwitchMap$com$sothree$slidinguppanel$SlidingUpPanelLayout$PanelState[state.ordinal()];
            if (i == 1) {
                smoothSlideTo(1.0f, 0);
                return;
            }
            if (i == 2) {
                smoothSlideTo(this.mAnchorPoint, 0);
            } else if (i == 3) {
                smoothSlideTo(computeSlideOffset(computePanelTopPosition(0.0f) + (this.mIsSlidingUp ? this.mPanelHeight : -this.mPanelHeight)), 0);
            } else {
                if (i != 4) {
                    return;
                }
                smoothSlideTo(0.0f, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPanelStateInternal(SlidingUpPanelLayout.PanelState state) {
        SlidingUpPanelLayout.PanelState panelState = this.mSlideState;
        if (panelState == state) {
            return;
        }
        this.mSlideState = state;
        dispatchOnPanelStateChanged(this, panelState, state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyParallaxForCurrentSlideOffset() {
        if (this.mParallaxOffset > 0) {
            this.mMainView.setTranslationY(getCurrentParallaxOffset());
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View child, long drawingTime) {
        boolean zDrawChild;
        int iSave = canvas.save();
        if (this.mSlideableView != child) {
            canvas.getClipBounds(this.mTmpRect);
            if (!this.mOverlayContent) {
                if (this.mIsSlidingUp) {
                    Rect rect = this.mTmpRect;
                    rect.bottom = Math.min(rect.bottom, this.mSlideableView.getTop());
                } else {
                    Rect rect2 = this.mTmpRect;
                    rect2.top = Math.max(rect2.top, this.mSlideableView.getBottom());
                }
            }
            if (this.mClipPanel) {
                canvas.clipRect(this.mTmpRect);
            }
            zDrawChild = super.drawChild(canvas, child, drawingTime);
            int i = this.mCoveredFadeColor;
            if (i != 0) {
                float f = this.mSlideOffset;
                if (f > 0.0f) {
                    this.mCoveredFadePaint.setColor((i & 16777215) | (((int) ((((-16777216) & i) >>> 24) * f)) << 24));
                    canvas.drawRect(this.mTmpRect, this.mCoveredFadePaint);
                }
            }
        } else {
            zDrawChild = super.drawChild(canvas, child, drawingTime);
        }
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    boolean smoothSlideTo(float slideOffset, int velocity) {
        if (isEnabled() && this.mSlideableView != null) {
            int iComputePanelTopPosition = computePanelTopPosition(slideOffset);
            ViewDragHelper viewDragHelper = this.mDragHelper;
            View view = this.mSlideableView;
            if (viewDragHelper.smoothSlideViewTo(view, view.getLeft(), iComputePanelTopPosition)) {
                setAllChildrenVisible();
                ViewCompat.postInvalidateOnAnimation(this);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        ViewDragHelper viewDragHelper = this.mDragHelper;
        if (viewDragHelper == null || !viewDragHelper.continueSettling(true)) {
            return;
        }
        if (!isEnabled()) {
            this.mDragHelper.abort();
        } else {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.View
    public void draw(Canvas c) {
        View view;
        int bottom;
        int bottom2;
        super.draw(c);
        if (this.mShadowDrawable == null || (view = this.mSlideableView) == null) {
            return;
        }
        int right = view.getRight();
        if (this.mIsSlidingUp) {
            bottom = this.mSlideableView.getTop() - this.mShadowHeight;
            bottom2 = this.mSlideableView.getTop();
        } else {
            bottom = this.mSlideableView.getBottom();
            bottom2 = this.mSlideableView.getBottom() + this.mShadowHeight;
        }
        this.mShadowDrawable.setBounds(this.mSlideableView.getLeft(), bottom, right, bottom2);
        this.mShadowDrawable.draw(c);
    }

    public boolean canScroll(View v, boolean checkV, int dx, int x, int y) {
        int i;
        if (v instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v;
            int scrollX = v.getScrollX();
            int scrollY = v.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i2 = x + scrollX;
                if (i2 >= childAt.getLeft() && i2 < childAt.getRight() && (i = y + scrollY) >= childAt.getTop() && i < childAt.getBottom() && canScroll(childAt, true, dx, i2 - childAt.getLeft(), i - childAt.getTop())) {
                    return true;
                }
            }
        }
        return checkV && v.canScrollHorizontally(-dx);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        if (p instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) p);
        }
        return new LayoutParams(p);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams p) {
        return (p instanceof LayoutParams) && super.checkLayoutParams(p);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) {
        return new LayoutParams(getContext(), attrs);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(SUPER_PARCEL, super.onSaveInstanceState());
        if (this.mSlideState != SlidingUpPanelLayout.PanelState.DRAGGING) {
            bundle.putSerializable(PANEL_STATE_PARCEL, this.mSlideState);
            return bundle;
        }
        bundle.putSerializable(PANEL_STATE_PARCEL, this.mLastNotDraggingSlideState);
        return bundle;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (state instanceof Bundle) {
            Bundle bundle = (Bundle) state;
            SlidingUpPanelLayout.PanelState panelState = (SlidingUpPanelLayout.PanelState) bundle.getSerializable(PANEL_STATE_PARCEL);
            if (panelState == null) {
                panelState = DEFAULT_SLIDE_STATE;
            }
            this.mSlideState = panelState;
            super.onRestoreInstanceState(bundle.getParcelable(SUPER_PARCEL));
        }
    }

    private class DragHelperCallback extends ViewDragHelper.Callback {
        private DragHelperCallback() {
        }

        /* synthetic */ DragHelperCallback(DisneySlidingUpPanelLayout disneySlidingUpPanelLayout, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.disney.wdpro.support.views.ViewDragHelper.Callback
        public boolean tryCaptureView(View child, int pointerId) {
            return !DisneySlidingUpPanelLayout.this.mIsUnableToDrag && child == DisneySlidingUpPanelLayout.this.mSlideableView;
        }

        @Override // com.disney.wdpro.support.views.ViewDragHelper.Callback
        public void onViewDragStateChanged(int state) {
            if (DisneySlidingUpPanelLayout.this.mDragHelper.getViewDragState() == 0) {
                DisneySlidingUpPanelLayout disneySlidingUpPanelLayout = DisneySlidingUpPanelLayout.this;
                disneySlidingUpPanelLayout.mSlideOffset = disneySlidingUpPanelLayout.computeSlideOffset(disneySlidingUpPanelLayout.mSlideableView.getTop());
                DisneySlidingUpPanelLayout.this.applyParallaxForCurrentSlideOffset();
                if (DisneySlidingUpPanelLayout.this.mSlideOffset == 1.0f) {
                    DisneySlidingUpPanelLayout.this.updateObscuredViewVisibility();
                    DisneySlidingUpPanelLayout.this.setPanelStateInternal(SlidingUpPanelLayout.PanelState.EXPANDED);
                } else if (DisneySlidingUpPanelLayout.this.mSlideOffset == 0.0f) {
                    DisneySlidingUpPanelLayout disneySlidingUpPanelLayout2 = DisneySlidingUpPanelLayout.this;
                    disneySlidingUpPanelLayout2.setPanelStateInternal(disneySlidingUpPanelLayout2.isReturnToAnchorEnabled ? SlidingUpPanelLayout.PanelState.ANCHORED : SlidingUpPanelLayout.PanelState.COLLAPSED);
                } else if (DisneySlidingUpPanelLayout.this.mSlideOffset < 0.0f) {
                    DisneySlidingUpPanelLayout.this.setPanelStateInternal(SlidingUpPanelLayout.PanelState.HIDDEN);
                    DisneySlidingUpPanelLayout.this.mSlideableView.setVisibility(4);
                } else {
                    DisneySlidingUpPanelLayout.this.updateObscuredViewVisibility();
                    DisneySlidingUpPanelLayout.this.setPanelStateInternal(SlidingUpPanelLayout.PanelState.ANCHORED);
                }
            }
        }

        @Override // com.disney.wdpro.support.views.ViewDragHelper.Callback
        public void onViewCaptured(View capturedChild, int activePointerId) {
            DisneySlidingUpPanelLayout.this.setAllChildrenVisible();
        }

        @Override // com.disney.wdpro.support.views.ViewDragHelper.Callback
        public void onViewPositionChanged(View changedView, int left, int top, int dx, int dy) {
            onPanelDragged(top);
            DisneySlidingUpPanelLayout.this.invalidate();
        }

        @Override // com.disney.wdpro.support.views.ViewDragHelper.Callback
        public void onViewReleased(View releasedChild, float xvel, float yvel) {
            int iComputePanelTopPosition;
            if (DisneySlidingUpPanelLayout.this.mIsSlidingUp) {
                yvel = -yvel;
            }
            if (!DisneySlidingUpPanelLayout.this.isReturnToAnchorEnabled) {
                DisneySlidingUpPanelLayout.this.mAnchorPoint = 1.0f;
            }
            if (yvel > 0.0f && DisneySlidingUpPanelLayout.this.mSlideOffset <= DisneySlidingUpPanelLayout.this.mAnchorPoint) {
                DisneySlidingUpPanelLayout disneySlidingUpPanelLayout = DisneySlidingUpPanelLayout.this;
                iComputePanelTopPosition = disneySlidingUpPanelLayout.computePanelTopPosition(disneySlidingUpPanelLayout.mAnchorPoint);
            } else if (yvel > 0.0f) {
                iComputePanelTopPosition = DisneySlidingUpPanelLayout.this.computePanelTopPosition(1.0f);
            } else if (yvel < 0.0f && DisneySlidingUpPanelLayout.this.mSlideOffset >= DisneySlidingUpPanelLayout.this.mAnchorPoint) {
                DisneySlidingUpPanelLayout disneySlidingUpPanelLayout2 = DisneySlidingUpPanelLayout.this;
                iComputePanelTopPosition = disneySlidingUpPanelLayout2.computePanelTopPosition(disneySlidingUpPanelLayout2.mAnchorPoint);
            } else if (yvel < 0.0f) {
                DisneySlidingUpPanelLayout disneySlidingUpPanelLayout3 = DisneySlidingUpPanelLayout.this;
                iComputePanelTopPosition = disneySlidingUpPanelLayout3.computePanelTopPosition(disneySlidingUpPanelLayout3.isReturnToAnchorEnabled ? DisneySlidingUpPanelLayout.this.mAnchorPoint : 0.0f);
            } else if (DisneySlidingUpPanelLayout.this.mSlideOffset >= (DisneySlidingUpPanelLayout.this.mAnchorPoint + 1.0f) / 2.0f) {
                iComputePanelTopPosition = DisneySlidingUpPanelLayout.this.computePanelTopPosition(1.0f);
            } else if (DisneySlidingUpPanelLayout.this.mSlideOffset >= DisneySlidingUpPanelLayout.this.mAnchorPoint / 2.0f) {
                DisneySlidingUpPanelLayout disneySlidingUpPanelLayout4 = DisneySlidingUpPanelLayout.this;
                iComputePanelTopPosition = disneySlidingUpPanelLayout4.computePanelTopPosition(disneySlidingUpPanelLayout4.mAnchorPoint);
            } else {
                DisneySlidingUpPanelLayout disneySlidingUpPanelLayout5 = DisneySlidingUpPanelLayout.this;
                iComputePanelTopPosition = disneySlidingUpPanelLayout5.computePanelTopPosition(disneySlidingUpPanelLayout5.isReturnToAnchorEnabled ? DisneySlidingUpPanelLayout.this.mAnchorPoint : 0.0f);
            }
            DisneySlidingUpPanelLayout.this.mDragHelper.settleCapturedViewAt(releasedChild.getLeft(), iComputePanelTopPosition);
            DisneySlidingUpPanelLayout.this.invalidate();
        }

        @Override // com.disney.wdpro.support.views.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View child) {
            return DisneySlidingUpPanelLayout.this.mSlideRange;
        }

        @Override // com.disney.wdpro.support.views.ViewDragHelper.Callback
        public int clampViewPositionVertical(View child, int top, int dy) {
            int iComputePanelTopPosition = DisneySlidingUpPanelLayout.this.computePanelTopPosition(0.0f);
            int iComputePanelTopPosition2 = DisneySlidingUpPanelLayout.this.computePanelTopPosition(1.0f);
            if (DisneySlidingUpPanelLayout.this.mIsSlidingUp) {
                return Math.min(Math.max(top, iComputePanelTopPosition2), iComputePanelTopPosition);
            }
            return Math.min(Math.max(top, iComputePanelTopPosition), iComputePanelTopPosition2);
        }

        private void onPanelDragged(int newTop) {
            DisneySlidingUpPanelLayout disneySlidingUpPanelLayout = DisneySlidingUpPanelLayout.this;
            disneySlidingUpPanelLayout.mLastNotDraggingSlideState = disneySlidingUpPanelLayout.mSlideState;
            DisneySlidingUpPanelLayout.this.setPanelStateInternal(SlidingUpPanelLayout.PanelState.DRAGGING);
            DisneySlidingUpPanelLayout disneySlidingUpPanelLayout2 = DisneySlidingUpPanelLayout.this;
            disneySlidingUpPanelLayout2.mSlideOffset = disneySlidingUpPanelLayout2.computeSlideOffset(newTop);
            DisneySlidingUpPanelLayout.this.applyParallaxForCurrentSlideOffset();
            DisneySlidingUpPanelLayout disneySlidingUpPanelLayout3 = DisneySlidingUpPanelLayout.this;
            disneySlidingUpPanelLayout3.dispatchOnPanelSlide(disneySlidingUpPanelLayout3.mSlideableView);
            LayoutParams layoutParams = (LayoutParams) DisneySlidingUpPanelLayout.this.mMainView.getLayoutParams();
            int height = ((DisneySlidingUpPanelLayout.this.getHeight() - DisneySlidingUpPanelLayout.this.getPaddingBottom()) - DisneySlidingUpPanelLayout.this.getPaddingTop()) - DisneySlidingUpPanelLayout.this.mPanelHeight;
            if (DisneySlidingUpPanelLayout.this.mSlideOffset <= 0.0f && !DisneySlidingUpPanelLayout.this.mOverlayContent) {
                layoutParams.height = DisneySlidingUpPanelLayout.this.mIsSlidingUp ? newTop - DisneySlidingUpPanelLayout.this.getPaddingBottom() : ((DisneySlidingUpPanelLayout.this.getHeight() - DisneySlidingUpPanelLayout.this.getPaddingBottom()) - DisneySlidingUpPanelLayout.this.mSlideableView.getMeasuredHeight()) - newTop;
                if (layoutParams.height == height) {
                    layoutParams.height = -1;
                }
                DisneySlidingUpPanelLayout.this.mMainView.requestLayout();
                return;
            }
            if (layoutParams.height == -1 || DisneySlidingUpPanelLayout.this.mOverlayContent) {
                return;
            }
            layoutParams.height = -1;
            DisneySlidingUpPanelLayout.this.mMainView.requestLayout();
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        private static final int[] ATTRS = {R.attr.layout_weight};
        private float weight;

        public LayoutParams() {
            super(-1, -1);
            this.weight = 0.0f;
        }

        public LayoutParams(int width, int height) {
            super(width, height);
            this.weight = 0.0f;
        }

        public LayoutParams(int width, int height, float weight) {
            super(width, height);
            this.weight = weight;
        }

        public LayoutParams(ViewGroup.LayoutParams source) {
            super(source);
            this.weight = 0.0f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams source) {
            super(source);
            this.weight = 0.0f;
        }

        public LayoutParams(LayoutParams source) {
            super((ViewGroup.MarginLayoutParams) source);
            this.weight = 0.0f;
        }

        public LayoutParams(Context c, AttributeSet attrs) {
            super(c, attrs);
            this.weight = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = c.obtainStyledAttributes(attrs, ATTRS);
            this.weight = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }

        public float getWeight() {
            return this.weight;
        }
    }
}
