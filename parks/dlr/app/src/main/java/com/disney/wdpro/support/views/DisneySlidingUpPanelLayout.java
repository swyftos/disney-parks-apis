package com.disney.wdpro.support.views;

import android.R;
import android.annotation.SuppressLint;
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
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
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
    private final k0 mDragHelper;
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
    private e mLastNotDraggingSlideState;
    private View mMainView;
    private int mMinFlingVelocity;
    private boolean mOverlayContent;
    private int mPanelHeight;
    private List<d> mPanelSlideListeners;
    private int mParallaxOffset;
    private float mPrevMotionY;
    private View mScrollableView;
    private f mScrollableViewHelper;
    private int mScrollableViewResId;
    private final Drawable mShadowDrawable;
    private int mShadowHeight;
    private float mSlideOffset;
    private int mSlideRange;
    private e mSlideState;
    private View mSlideableView;
    private final Rect mTmpRect;
    private static final e DEFAULT_SLIDE_STATE = e.COLLAPSED;
    private static final int[] DEFAULT_ATTRS = {R.attr.gravity};

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$support$views$DisneySlidingUpPanelLayout$PanelState;

        static {
            int[] iArr = new int[e.values().length];
            $SwitchMap$com$disney$wdpro$support$views$DisneySlidingUpPanelLayout$PanelState = iArr;
            try {
                iArr[e.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$views$DisneySlidingUpPanelLayout$PanelState[e.ANCHORED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$views$DisneySlidingUpPanelLayout$PanelState[e.HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$views$DisneySlidingUpPanelLayout$PanelState[e.COLLAPSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private class b extends k0.a {
        private void n(int i) {
            DisneySlidingUpPanelLayout disneySlidingUpPanelLayout = DisneySlidingUpPanelLayout.this;
            disneySlidingUpPanelLayout.mLastNotDraggingSlideState = disneySlidingUpPanelLayout.mSlideState;
            DisneySlidingUpPanelLayout.this.setPanelStateInternal(e.DRAGGING);
            DisneySlidingUpPanelLayout disneySlidingUpPanelLayout2 = DisneySlidingUpPanelLayout.this;
            disneySlidingUpPanelLayout2.mSlideOffset = disneySlidingUpPanelLayout2.x(i);
            DisneySlidingUpPanelLayout.this.v();
            DisneySlidingUpPanelLayout disneySlidingUpPanelLayout3 = DisneySlidingUpPanelLayout.this;
            disneySlidingUpPanelLayout3.y(disneySlidingUpPanelLayout3.mSlideableView);
            c cVar = (c) DisneySlidingUpPanelLayout.this.mMainView.getLayoutParams();
            int height = ((DisneySlidingUpPanelLayout.this.getHeight() - DisneySlidingUpPanelLayout.this.getPaddingBottom()) - DisneySlidingUpPanelLayout.this.getPaddingTop()) - DisneySlidingUpPanelLayout.this.mPanelHeight;
            if (DisneySlidingUpPanelLayout.this.mSlideOffset > 0.0f || DisneySlidingUpPanelLayout.this.mOverlayContent) {
                if (((ViewGroup.MarginLayoutParams) cVar).height == -1 || DisneySlidingUpPanelLayout.this.mOverlayContent) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) cVar).height = -1;
                DisneySlidingUpPanelLayout.this.mMainView.requestLayout();
                return;
            }
            int paddingBottom = DisneySlidingUpPanelLayout.this.mIsSlidingUp ? i - DisneySlidingUpPanelLayout.this.getPaddingBottom() : ((DisneySlidingUpPanelLayout.this.getHeight() - DisneySlidingUpPanelLayout.this.getPaddingBottom()) - DisneySlidingUpPanelLayout.this.mSlideableView.getMeasuredHeight()) - i;
            ((ViewGroup.MarginLayoutParams) cVar).height = paddingBottom;
            if (paddingBottom == height) {
                ((ViewGroup.MarginLayoutParams) cVar).height = -1;
            }
            DisneySlidingUpPanelLayout.this.mMainView.requestLayout();
        }

        @Override // com.disney.wdpro.support.views.k0.a
        public int b(View view, int i, int i2) {
            int iW = DisneySlidingUpPanelLayout.this.w(0.0f);
            int iW2 = DisneySlidingUpPanelLayout.this.w(1.0f);
            return DisneySlidingUpPanelLayout.this.mIsSlidingUp ? Math.min(Math.max(i, iW2), iW) : Math.min(Math.max(i, iW), iW2);
        }

        @Override // com.disney.wdpro.support.views.k0.a
        public int e(View view) {
            return DisneySlidingUpPanelLayout.this.mSlideRange;
        }

        @Override // com.disney.wdpro.support.views.k0.a
        public void i(View view, int i) {
            DisneySlidingUpPanelLayout.this.N();
        }

        @Override // com.disney.wdpro.support.views.k0.a
        public void j(int i) {
            if (DisneySlidingUpPanelLayout.this.mDragHelper.y() == 0) {
                DisneySlidingUpPanelLayout disneySlidingUpPanelLayout = DisneySlidingUpPanelLayout.this;
                disneySlidingUpPanelLayout.mSlideOffset = disneySlidingUpPanelLayout.x(disneySlidingUpPanelLayout.mSlideableView.getTop());
                DisneySlidingUpPanelLayout.this.v();
                if (DisneySlidingUpPanelLayout.this.mSlideOffset == 1.0f) {
                    DisneySlidingUpPanelLayout.this.Q();
                    DisneySlidingUpPanelLayout.this.setPanelStateInternal(e.EXPANDED);
                } else if (DisneySlidingUpPanelLayout.this.mSlideOffset == 0.0f) {
                    DisneySlidingUpPanelLayout disneySlidingUpPanelLayout2 = DisneySlidingUpPanelLayout.this;
                    disneySlidingUpPanelLayout2.setPanelStateInternal(disneySlidingUpPanelLayout2.isReturnToAnchorEnabled ? e.ANCHORED : e.COLLAPSED);
                } else if (DisneySlidingUpPanelLayout.this.mSlideOffset < 0.0f) {
                    DisneySlidingUpPanelLayout.this.setPanelStateInternal(e.HIDDEN);
                    DisneySlidingUpPanelLayout.this.mSlideableView.setVisibility(4);
                } else {
                    DisneySlidingUpPanelLayout.this.Q();
                    DisneySlidingUpPanelLayout.this.setPanelStateInternal(e.ANCHORED);
                }
            }
        }

        @Override // com.disney.wdpro.support.views.k0.a
        public void k(View view, int i, int i2, int i3, int i4) {
            n(i2);
            DisneySlidingUpPanelLayout.this.invalidate();
        }

        @Override // com.disney.wdpro.support.views.k0.a
        public void l(View view, float f, float f2) {
            int iW;
            if (DisneySlidingUpPanelLayout.this.mIsSlidingUp) {
                f2 = -f2;
            }
            if (!DisneySlidingUpPanelLayout.this.isReturnToAnchorEnabled) {
                DisneySlidingUpPanelLayout.this.mAnchorPoint = 1.0f;
            }
            if (f2 > 0.0f && DisneySlidingUpPanelLayout.this.mSlideOffset <= DisneySlidingUpPanelLayout.this.mAnchorPoint) {
                DisneySlidingUpPanelLayout disneySlidingUpPanelLayout = DisneySlidingUpPanelLayout.this;
                iW = disneySlidingUpPanelLayout.w(disneySlidingUpPanelLayout.mAnchorPoint);
            } else if (f2 > 0.0f) {
                iW = DisneySlidingUpPanelLayout.this.w(1.0f);
            } else if (f2 < 0.0f && DisneySlidingUpPanelLayout.this.mSlideOffset >= DisneySlidingUpPanelLayout.this.mAnchorPoint) {
                DisneySlidingUpPanelLayout disneySlidingUpPanelLayout2 = DisneySlidingUpPanelLayout.this;
                iW = disneySlidingUpPanelLayout2.w(disneySlidingUpPanelLayout2.mAnchorPoint);
            } else if (f2 < 0.0f) {
                DisneySlidingUpPanelLayout disneySlidingUpPanelLayout3 = DisneySlidingUpPanelLayout.this;
                iW = disneySlidingUpPanelLayout3.w(disneySlidingUpPanelLayout3.isReturnToAnchorEnabled ? DisneySlidingUpPanelLayout.this.mAnchorPoint : 0.0f);
            } else if (DisneySlidingUpPanelLayout.this.mSlideOffset >= (DisneySlidingUpPanelLayout.this.mAnchorPoint + 1.0f) / 2.0f) {
                iW = DisneySlidingUpPanelLayout.this.w(1.0f);
            } else if (DisneySlidingUpPanelLayout.this.mSlideOffset >= DisneySlidingUpPanelLayout.this.mAnchorPoint / 2.0f) {
                DisneySlidingUpPanelLayout disneySlidingUpPanelLayout4 = DisneySlidingUpPanelLayout.this;
                iW = disneySlidingUpPanelLayout4.w(disneySlidingUpPanelLayout4.mAnchorPoint);
            } else {
                DisneySlidingUpPanelLayout disneySlidingUpPanelLayout5 = DisneySlidingUpPanelLayout.this;
                iW = disneySlidingUpPanelLayout5.w(disneySlidingUpPanelLayout5.isReturnToAnchorEnabled ? DisneySlidingUpPanelLayout.this.mAnchorPoint : 0.0f);
            }
            DisneySlidingUpPanelLayout.this.mDragHelper.O(view.getLeft(), iW);
            DisneySlidingUpPanelLayout.this.invalidate();
        }

        @Override // com.disney.wdpro.support.views.k0.a
        public boolean m(View view, int i) {
            return !DisneySlidingUpPanelLayout.this.mIsUnableToDrag && view == DisneySlidingUpPanelLayout.this.mSlideableView;
        }

        private b() {
        }
    }

    public interface d {
        void onPanelSlide(View view, float f);

        void onPanelStateChanged(View view, e eVar, e eVar2);
    }

    public enum e {
        EXPANDED,
        COLLAPSED,
        ANCHORED,
        HIDDEN,
        DRAGGING
    }

    public static class f {
        /* JADX WARN: Code duplicated, block: B:24:0x0075  */
        /* JADX WARN: Code duplicated, block: B:26:0x0079  */
        /* JADX WARN: Code duplicated, block: B:28:0x0081  */
        /* JADX WARN: Code duplicated, block: B:30:0x008b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x008c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:32:0x008e  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
        public int a(View view, boolean z) {
            RecyclerView recyclerView;
            RecyclerView.q layoutManager;
            int childLayoutPosition;
            int decoratedTop;
            if (view == null) {
                return 0;
            }
            if (view instanceof ScrollView) {
                if (z) {
                    return view.getScrollY();
                }
                ScrollView scrollView = (ScrollView) view;
                return scrollView.getChildAt(0).getBottom() - (scrollView.getHeight() + scrollView.getScrollY());
            }
            if (!(view instanceof ListView)) {
                if (view instanceof RecyclerView) {
                    recyclerView = (RecyclerView) view;
                    if (recyclerView.getChildCount() > 0) {
                        layoutManager = recyclerView.getLayoutManager();
                        if (recyclerView.getAdapter() == null) {
                            return 0;
                        }
                        if (z) {
                            View childAt = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                            return (((recyclerView.getAdapter().getItemCount() - 1) * layoutManager.getDecoratedMeasuredHeight(childAt)) + layoutManager.getDecoratedBottom(childAt)) - recyclerView.getBottom();
                        }
                        View childAt2 = recyclerView.getChildAt(0);
                        childLayoutPosition = recyclerView.getChildLayoutPosition(childAt2) * layoutManager.getDecoratedMeasuredHeight(childAt2);
                        decoratedTop = layoutManager.getDecoratedTop(childAt2);
                    }
                }
                return 0;
            }
            ListView listView = (ListView) view;
            if (listView.getChildCount() <= 0) {
                if (view instanceof RecyclerView) {
                    recyclerView = (RecyclerView) view;
                    if (recyclerView.getChildCount() > 0) {
                        layoutManager = recyclerView.getLayoutManager();
                        if (recyclerView.getAdapter() == null) {
                            return 0;
                        }
                        if (z) {
                            View childAt3 = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                            return (((recyclerView.getAdapter().getItemCount() - 1) * layoutManager.getDecoratedMeasuredHeight(childAt3)) + layoutManager.getDecoratedBottom(childAt3)) - recyclerView.getBottom();
                        }
                        View childAt4 = recyclerView.getChildAt(0);
                        childLayoutPosition = recyclerView.getChildLayoutPosition(childAt4) * layoutManager.getDecoratedMeasuredHeight(childAt4);
                        decoratedTop = layoutManager.getDecoratedTop(childAt4);
                    }
                }
                return 0;
            }
            if (listView.getAdapter() == null) {
                return 0;
            }
            if (z) {
                View childAt5 = listView.getChildAt(0);
                childLayoutPosition = listView.getFirstVisiblePosition() * childAt5.getHeight();
                decoratedTop = childAt5.getTop();
            } else {
                View childAt6 = listView.getChildAt(listView.getChildCount() - 1);
                childLayoutPosition = (((listView.getAdapter().getCount() - listView.getLastVisiblePosition()) - 1) * childAt6.getHeight()) + childAt6.getBottom();
                decoratedTop = listView.getBottom();
            }
            return childLayoutPosition - decoratedTop;
        }
    }

    public DisneySlidingUpPanelLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean A(MotionEvent motionEvent, float f2) {
        this.mIsScrollableViewHandlingTouch = false;
        this.mPrevMotionY = f2;
        return super.dispatchTouchEvent(motionEvent);
    }

    private boolean B(MotionEvent motionEvent, float f2) {
        float f3 = f2 - this.mPrevMotionY;
        this.mPrevMotionY = f2;
        if (!I(this.mScrollableView, (int) this.mInitialMotionX, (int) this.mInitialMotionY)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        boolean z = this.mIsSlidingUp;
        if ((z ? 1 : -1) * f3 > 0.0f) {
            if (this.mScrollableViewHelper.a(this.mScrollableView, z) > 0) {
                this.mIsScrollableViewHandlingTouch = true;
                return super.dispatchTouchEvent(motionEvent);
            }
            if (this.mIsScrollableViewHandlingTouch) {
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(3);
                super.dispatchTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                motionEvent.setAction(0);
            }
            this.mIsScrollableViewHandlingTouch = false;
            return onTouchEvent(motionEvent);
        }
        if (f3 * (z ? 1 : -1) >= 0.0f) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.mSlideOffset < 1.0f) {
            this.mIsScrollableViewHandlingTouch = false;
            return onTouchEvent(motionEvent);
        }
        if (!this.mIsScrollableViewHandlingTouch && this.mDragHelper.A()) {
            this.mDragHelper.d();
            motionEvent.setAction(0);
        }
        this.mIsScrollableViewHandlingTouch = true;
        return super.dispatchTouchEvent(motionEvent);
    }

    private boolean C(MotionEvent motionEvent) {
        if (this.mIsScrollableViewHandlingTouch) {
            this.mDragHelper.M(0);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private static boolean D(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    private boolean E(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.mIsUnableToDrag = false;
        this.mInitialMotionX = x;
        this.mInitialMotionY = y;
        if (I(this.mDragView, (int) x, (int) y)) {
            return this.mDragHelper.P(motionEvent);
        }
        this.mDragHelper.d();
        this.mIsUnableToDrag = true;
        return false;
    }

    private boolean F(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float fAbs = Math.abs(x - this.mInitialMotionX);
        float fAbs2 = Math.abs(y - this.mInitialMotionY);
        if (fAbs2 <= this.mDragHelper.x() || fAbs <= fAbs2) {
            return this.mDragHelper.P(motionEvent);
        }
        this.mDragHelper.d();
        this.mIsUnableToDrag = true;
        return false;
    }

    private boolean G(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float fAbs = Math.abs(x - this.mInitialMotionX);
        float fAbs2 = Math.abs(y - this.mInitialMotionY);
        int iX = this.mDragHelper.x();
        if (this.mDragHelper.A()) {
            this.mDragHelper.D(motionEvent);
            return true;
        }
        float f2 = iX;
        if (fAbs2 > f2 || fAbs > f2 || this.mSlideOffset <= 0.0f || I(this.mSlideableView, (int) this.mInitialMotionX, (int) this.mInitialMotionY) || this.mFadeOnClickListener == null) {
            return this.mDragHelper.P(motionEvent);
        }
        playSoundEffect(0);
        this.mFadeOnClickListener.onClick(this);
        return true;
    }

    private boolean I(View view, int i, int i2) {
        int i3;
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr2);
        int i4 = iArr2[0] + i;
        int i5 = iArr2[1] + i2;
        int i6 = iArr[0];
        return i4 >= i6 && i4 < i6 + view.getWidth() && i5 >= (i3 = iArr[1]) && i5 < i3 + view.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(View view) {
        e eVar;
        if (isEnabled() && H()) {
            e eVar2 = this.mSlideState;
            e eVar3 = e.EXPANDED;
            if (eVar2 == eVar3 || eVar2 == (eVar = e.ANCHORED)) {
                setPanelState(e.COLLAPSED);
            } else if (this.mAnchorPoint < 1.0f) {
                setPanelState(eVar);
            } else {
                setPanelState(eVar3);
            }
        }
    }

    private float K(e eVar) {
        int i = a.$SwitchMap$com$disney$wdpro$support$views$DisneySlidingUpPanelLayout$PanelState[eVar.ordinal()];
        if (i == 1) {
            return 1.0f;
        }
        if (i == 2) {
            return this.mAnchorPoint;
        }
        if (i != 3) {
            return 0.0f;
        }
        return x(w(0.0f) + (this.mIsSlidingUp ? this.mPanelHeight : -this.mPanelHeight));
    }

    private void L(View view, c cVar, int i, int i2) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        if (view == this.mMainView) {
            if (!this.mOverlayContent && this.mSlideState != e.HIDDEN) {
                i -= this.mPanelHeight;
            }
            i2 -= ((ViewGroup.MarginLayoutParams) cVar).leftMargin + ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
        } else if (view == this.mSlideableView) {
            i -= ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) cVar).width;
        if (i3 == -2) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        } else {
            iMakeMeasureSpec = i3 == -1 ? View.MeasureSpec.makeMeasureSpec(i2, 1073741824) : View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        if (((ViewGroup.MarginLayoutParams) cVar).height == -2) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE);
        } else {
            float fA = cVar.a();
            if (fA <= 0.0f || fA >= 1.0f) {
                int i4 = ((ViewGroup.MarginLayoutParams) cVar).height;
                if (i4 != -1) {
                    i = i4;
                }
            } else {
                i = (int) (i * fA);
            }
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        }
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        View view2 = this.mSlideableView;
        if (view == view2) {
            this.mSlideRange = view2.getMeasuredHeight() - this.mPanelHeight;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPanelStateInternal(e eVar) {
        e eVar2 = this.mSlideState;
        if (eVar2 == eVar) {
            return;
        }
        this.mSlideState = eVar;
        z(this, eVar2, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public void v() {
        if (this.mParallaxOffset > 0) {
            this.mMainView.setTranslationY(getCurrentParallaxOffset());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int w(float f2) {
        View view = this.mSlideableView;
        int measuredHeight = view != null ? view.getMeasuredHeight() : 0;
        int i = (int) (f2 * this.mSlideRange);
        return this.mIsSlidingUp ? ((getMeasuredHeight() - getPaddingBottom()) - this.mPanelHeight) - i : (getPaddingTop() - measuredHeight) + this.mPanelHeight + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float x(int i) {
        float f2;
        int i2;
        int iW = w(0.0f);
        if (this.mIsSlidingUp) {
            f2 = iW - i;
            i2 = this.mSlideRange;
        } else {
            f2 = i - iW;
            i2 = this.mSlideRange;
        }
        return f2 / i2;
    }

    public boolean H() {
        return (!this.mIsTouchEnabled || this.mSlideableView == null || this.mSlideState == e.HIDDEN) ? false : true;
    }

    public void M(d dVar) {
        this.mPanelSlideListeners.remove(dVar);
    }

    void N() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    boolean O(float f2, int i) {
        if (isEnabled() && this.mSlideableView != null) {
            int iW = w(f2);
            k0 k0Var = this.mDragHelper;
            View view = this.mSlideableView;
            if (k0Var.U(view, view.getLeft(), iW)) {
                N();
                r0.e0(this);
                return true;
            }
        }
        return false;
    }

    protected void P() {
        O(0.0f, 0);
    }

    void Q() {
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
        if (view == null || !D(view)) {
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

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof c) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        k0 k0Var = this.mDragHelper;
        if (k0Var == null || !k0Var.n(true)) {
            return;
        }
        if (isEnabled()) {
            r0.e0(this);
        } else {
            this.mDragHelper.c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled() || !H() || (this.mIsUnableToDrag && actionMasked != 0)) {
            this.mDragHelper.c();
            return super.dispatchTouchEvent(motionEvent);
        }
        float y = motionEvent.getY();
        if (actionMasked == 0) {
            return A(motionEvent, y);
        }
        if (actionMasked != 1) {
            return actionMasked != 2 ? super.dispatchTouchEvent(motionEvent) : B(motionEvent, y);
        }
        return C(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        View view;
        int bottom;
        int bottom2;
        super.draw(canvas);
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
        this.mShadowDrawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean zDrawChild;
        int iSave = canvas.save();
        if (this.mSlideableView != view) {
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
            zDrawChild = super.drawChild(canvas, view, j);
            int i = this.mCoveredFadeColor;
            if (i != 0) {
                float f2 = this.mSlideOffset;
                if (f2 > 0.0f) {
                    this.mCoveredFadePaint.setColor((i & 16777215) | (((int) ((((-16777216) & i) >>> 24) * f2)) << 24));
                    canvas.drawRect(this.mTmpRect, this.mCoveredFadePaint);
                }
            }
        } else {
            zDrawChild = super.drawChild(canvas, view, j);
        }
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new c();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public float getAnchorPoint() {
        return this.mAnchorPoint;
    }

    public int getCoveredFadeColor() {
        return this.mCoveredFadeColor;
    }

    public int getCurrentParallaxOffset() {
        int iMax = (int) (this.mParallaxOffset * Math.max(this.mSlideOffset, 0.0f));
        return this.mIsSlidingUp ? -iMax : iMax;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public int getPanelHeight() {
        return this.mPanelHeight;
    }

    public e getPanelState() {
        return this.mSlideState;
    }

    public int getShadowHeight() {
        return this.mShadowHeight;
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

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.mIsScrollableViewHandlingTouch || !H()) {
            this.mDragHelper.c();
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            return E(motionEvent);
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                return F(motionEvent);
            }
            if (actionMasked != 3) {
                return this.mDragHelper.P(motionEvent);
            }
        }
        return G(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int childCount = getChildCount();
            if (this.mFirstLayout) {
                this.mSlideOffset = K(this.mSlideState);
            }
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                c cVar = (c) childAt.getLayoutParams();
                if (childAt.getVisibility() != 8 || (i5 != 0 && !this.mFirstLayout)) {
                    int measuredHeight = childAt.getMeasuredHeight();
                    int iW = childAt == this.mSlideableView ? w(this.mSlideOffset) : paddingTop;
                    if (!this.mIsSlidingUp && childAt == this.mMainView && !this.mOverlayContent) {
                        iW = w(this.mSlideOffset) + this.mSlideableView.getMeasuredHeight();
                    }
                    int i6 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin + paddingLeft;
                    childAt.layout(i6, iW, childAt.getMeasuredWidth() + i6, measuredHeight + iW);
                }
            }
            if (this.mFirstLayout) {
                Q();
            }
            v();
            this.mFirstLayout = false;
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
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
            this.mSlideState = e.HIDDEN;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            c cVar = (c) childAt2.getLayoutParams();
            if (childAt2.getVisibility() != 8 || i3 != 0) {
                L(childAt2, cVar, paddingTop, paddingLeft);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            e eVar = (e) bundle.getSerializable(PANEL_STATE_PARCEL);
            if (eVar == null) {
                eVar = DEFAULT_SLIDE_STATE;
            }
            this.mSlideState = eVar;
            super.onRestoreInstanceState(bundle.getParcelable(SUPER_PARCEL));
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(SUPER_PARCEL, super.onSaveInstanceState());
        e eVar = this.mSlideState;
        if (eVar != e.DRAGGING) {
            bundle.putSerializable(PANEL_STATE_PARCEL, eVar);
            return bundle;
        }
        bundle.putSerializable(PANEL_STATE_PARCEL, this.mLastNotDraggingSlideState);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            this.mFirstLayout = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || !H()) {
            return super.onTouchEvent(motionEvent);
        }
        try {
            this.mDragHelper.D(motionEvent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void setAnchorPoint(float f2) {
        if (f2 <= 0.0f || f2 > 1.0f) {
            return;
        }
        this.mAnchorPoint = f2;
        this.mFirstLayout = true;
        requestLayout();
    }

    public void setClipPanel(boolean z) {
        this.mClipPanel = z;
    }

    public void setCoveredFadeColor(int i) {
        this.mCoveredFadeColor = i;
        requestLayout();
    }

    public void setDragView(View view) {
        View view2 = this.mDragView;
        if (view2 != null) {
            view2.setOnClickListener(null);
        }
        this.mDragView = view;
        if (view == null) {
            return;
        }
        view.setClickable(true);
        this.mDragView.setFocusable(false);
        this.mDragView.setFocusableInTouchMode(false);
        this.mDragView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.a.J(view3);
            }
        });
    }

    public void setFadeOnClickListener(View.OnClickListener onClickListener) {
        this.mFadeOnClickListener = onClickListener;
    }

    public void setGravity(int i) {
        if (i != 48 && i != 80) {
            throw new IllegalArgumentException("gravity must be set to either top or bottom");
        }
        this.mIsSlidingUp = i == 80;
        if (this.mFirstLayout) {
            return;
        }
        requestLayout();
    }

    public void setMinFlingVelocity(int i) {
        this.mMinFlingVelocity = i;
    }

    public void setOverlayed(boolean z) {
        this.mOverlayContent = z;
    }

    public void setPanelHeight(int i) {
        if (getPanelHeight() == i) {
            return;
        }
        this.mPanelHeight = i;
        if (!this.mFirstLayout) {
            requestLayout();
        }
        if (getPanelState() == e.COLLAPSED) {
            P();
            invalidate();
        }
    }

    public void setPanelState(e eVar) {
        e eVar2;
        e eVar3;
        if (eVar == null || eVar == (eVar2 = e.DRAGGING)) {
            throw new IllegalArgumentException("Panel state cannot be null or DRAGGING.");
        }
        if (isEnabled()) {
            boolean z = this.mFirstLayout;
            if ((!z && this.mSlideableView == null) || eVar == (eVar3 = this.mSlideState) || eVar3 == eVar2) {
                return;
            }
            if (z) {
                setPanelStateInternal(eVar);
                return;
            }
            if (eVar3 == e.HIDDEN) {
                this.mSlideableView.setVisibility(0);
                requestLayout();
            }
            int i = a.$SwitchMap$com$disney$wdpro$support$views$DisneySlidingUpPanelLayout$PanelState[eVar.ordinal()];
            if (i == 1) {
                O(1.0f, 0);
                return;
            }
            if (i == 2) {
                O(this.mAnchorPoint, 0);
            } else if (i == 3) {
                O(x(w(0.0f) + (this.mIsSlidingUp ? this.mPanelHeight : -this.mPanelHeight)), 0);
            } else {
                if (i != 4) {
                    return;
                }
                O(0.0f, 0);
            }
        }
    }

    public void setParallaxOffset(int i) {
        this.mParallaxOffset = i;
        if (this.mFirstLayout) {
            return;
        }
        requestLayout();
    }

    public void setReturnToAnchorEnabled(boolean z) {
        this.isReturnToAnchorEnabled = z;
    }

    public void setScrollableView(View view) {
        this.mScrollableView = view;
    }

    public void setScrollableViewHelper(f fVar) {
        this.mScrollableViewHelper = fVar;
    }

    public void setShadowHeight(int i) {
        this.mShadowHeight = i;
        if (this.mFirstLayout) {
            return;
        }
        invalidate();
    }

    public void setTouchEnabled(boolean z) {
        this.mIsTouchEnabled = z;
    }

    public void u(d dVar) {
        this.mPanelSlideListeners.add(dVar);
    }

    void y(View view) {
        Iterator<d> it = this.mPanelSlideListeners.iterator();
        while (it.hasNext()) {
            it.next().onPanelSlide(view, this.mSlideOffset);
        }
    }

    void z(View view, e eVar, e eVar2) {
        Iterator<d> it = this.mPanelSlideListeners.iterator();
        while (it.hasNext()) {
            it.next().onPanelStateChanged(view, eVar, eVar2);
        }
        sendAccessibilityEvent(32);
    }

    public static class c extends ViewGroup.MarginLayoutParams {
        private static final int[] ATTRS = {R.attr.layout_weight};
        private float weight;

        public c() {
            super(-1, -1);
            this.weight = 0.0f;
        }

        public float a() {
            return this.weight;
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.weight = 0.0f;
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.weight = 0.0f;
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.weight = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ATTRS);
            this.weight = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public DisneySlidingUpPanelLayout(Context context, AttributeSet attributeSet, int i) {
        Interpolator interpolatorLoadInterpolator;
        super(context, attributeSet, i);
        this.mMinFlingVelocity = DEFAULT_MIN_FLING_VELOCITY;
        this.mCoveredFadeColor = DEFAULT_FADE_COLOR;
        this.mCoveredFadePaint = new Paint();
        this.mPanelHeight = -1;
        this.mShadowHeight = -1;
        this.mParallaxOffset = -1;
        this.mOverlayContent = false;
        this.mClipPanel = true;
        this.mDragViewResId = -1;
        this.mScrollableViewHelper = new f();
        e eVar = DEFAULT_SLIDE_STATE;
        this.mSlideState = eVar;
        this.mLastNotDraggingSlideState = eVar;
        this.mAnchorPoint = 1.0f;
        this.mIsScrollableViewHandlingTouch = false;
        this.mPanelSlideListeners = new ArrayList();
        this.mFirstLayout = true;
        this.mTmpRect = new Rect();
        if (isInEditMode()) {
            this.mShadowDrawable = null;
            this.mDragHelper = null;
            return;
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DEFAULT_ATTRS);
            setGravity(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, h70.n.SlidingUpPanelLayout);
            this.mPanelHeight = typedArrayObtainStyledAttributes2.getDimensionPixelSize(h70.n.SlidingUpPanelLayout_umanoPanelHeight, -1);
            this.mShadowHeight = typedArrayObtainStyledAttributes2.getDimensionPixelSize(h70.n.SlidingUpPanelLayout_umanoShadowHeight, -1);
            this.mParallaxOffset = typedArrayObtainStyledAttributes2.getDimensionPixelSize(h70.n.SlidingUpPanelLayout_umanoParallaxOffset, -1);
            this.mMinFlingVelocity = typedArrayObtainStyledAttributes2.getInt(h70.n.SlidingUpPanelLayout_umanoFlingVelocity, DEFAULT_MIN_FLING_VELOCITY);
            this.mCoveredFadeColor = typedArrayObtainStyledAttributes2.getColor(h70.n.SlidingUpPanelLayout_umanoFadeColor, DEFAULT_FADE_COLOR);
            this.mDragViewResId = typedArrayObtainStyledAttributes2.getResourceId(h70.n.SlidingUpPanelLayout_umanoDragView, -1);
            this.mScrollableViewResId = typedArrayObtainStyledAttributes2.getResourceId(h70.n.SlidingUpPanelLayout_umanoScrollableView, -1);
            this.mOverlayContent = typedArrayObtainStyledAttributes2.getBoolean(h70.n.SlidingUpPanelLayout_umanoOverlay, false);
            this.mClipPanel = typedArrayObtainStyledAttributes2.getBoolean(h70.n.SlidingUpPanelLayout_umanoClipPanel, true);
            this.mAnchorPoint = typedArrayObtainStyledAttributes2.getFloat(h70.n.SlidingUpPanelLayout_umanoAnchorPoint, 1.0f);
            this.mSlideState = e.values()[typedArrayObtainStyledAttributes2.getInt(h70.n.SlidingUpPanelLayout_umanoInitialState, eVar.ordinal())];
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(h70.n.SlidingUpPanelLayout_umanoScrollInterpolator, -1);
            interpolatorLoadInterpolator = resourceId != -1 ? AnimationUtils.loadInterpolator(context, resourceId) : null;
            typedArrayObtainStyledAttributes2.recycle();
        } else {
            interpolatorLoadInterpolator = null;
        }
        float f2 = context.getResources().getDisplayMetrics().density;
        if (this.mPanelHeight == -1) {
            this.mPanelHeight = (int) ((68.0f * f2) + 0.5f);
        }
        if (this.mShadowHeight == -1) {
            this.mShadowHeight = (int) ((4.0f * f2) + 0.5f);
        }
        if (this.mParallaxOffset == -1) {
            this.mParallaxOffset = (int) (0.0f * f2);
        }
        this.mShadowDrawable = this.mShadowHeight > 0 ? getResources().getDrawable(this.mIsSlidingUp ? h70.e.above_shadow : h70.e.below_shadow, null) : null;
        setWillNotDraw(false);
        k0 k0VarO = k0.o(this, 0.5f, interpolatorLoadInterpolator, new b());
        this.mDragHelper = k0VarO;
        k0VarO.N(this.mMinFlingVelocity * f2);
        this.mIsTouchEnabled = true;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public void setDragView(int i) {
        this.mDragViewResId = i;
        setDragView(findViewById(i));
    }
}
