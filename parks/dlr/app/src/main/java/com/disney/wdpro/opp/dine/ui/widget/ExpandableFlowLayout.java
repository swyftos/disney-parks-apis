package com.disney.wdpro.opp.dine.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.facilityui.p2;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import com.google.common.collect.n1;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class ExpandableFlowLayout extends FrameLayout {
    private static final int DEFAULT_COLLAPSED_LINES = 2;
    private static final float DEFAULT_SPACING = 12.0f;
    private static final int NO_INDEX = -1;
    private List<ObjectAnimator> animations;
    private boolean canBeExpanded;
    private int firstCollapsedChildIndex;
    private View firstCollapsibleView;
    private int firstCollapsibleViewIndex;
    private boolean isAnimating;
    private boolean isExpanded;
    private int notCollapsibleCalculatedLines;
    private int notCollapsibleLines;
    private float spacingHorizontal;
    private float spacingVertical;

    private static class LayoutHeightUpdateListener implements ValueAnimator.AnimatorUpdateListener {
        private final View view;

        public LayoutHeightUpdateListener(View view) {
            this.view = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
            layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            this.view.setLayoutParams(layoutParams);
        }
    }

    public ExpandableFlowLayout(Context context) {
        super(context);
        this.animations = n1.i();
        this.firstCollapsedChildIndex = -1;
        this.firstCollapsibleViewIndex = -1;
        init(null);
    }

    private void init(AttributeSet attributeSet) {
        float fApplyDimension = TypedValue.applyDimension(1, DEFAULT_SPACING, getResources().getDisplayMetrics());
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p2.FlowLayout);
        this.spacingHorizontal = typedArrayObtainStyledAttributes.getDimension(p2.FlowLayout_item_spacing, fApplyDimension);
        this.spacingVertical = typedArrayObtainStyledAttributes.getDimension(p2.FlowLayout_row_spacing, fApplyDimension);
        typedArrayObtainStyledAttributes.recycle();
        this.isExpanded = false;
        this.isAnimating = false;
        this.notCollapsibleLines = 2;
    }

    private Animator itemHeightAnimator(View view) {
        int measuredHeight = view.getMeasuredHeight();
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(measuredHeight, 0));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(measuredHeight, view.getMeasuredHeight());
        valueAnimatorOfInt.addUpdateListener(new LayoutHeightUpdateListener(view));
        return valueAnimatorOfInt;
    }

    public void accessibilityFocusFirstCollapsedChild() {
        int i = this.firstCollapsedChildIndex;
        if (i > 0) {
            getChildAt(i).sendAccessibilityEvent(8);
        }
    }

    public boolean canBeExpanded() {
        return this.canBeExpanded;
    }

    public boolean isCollapsibleByView() {
        return this.firstCollapsibleView != null;
    }

    public boolean isExpanded() {
        return this.isExpanded;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int paddingLeft = getPaddingLeft();
        int i6 = i3 - i;
        int i7 = 1;
        int paddingTop = getPaddingTop();
        int i8 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (!this.isExpanded && (i5 = this.firstCollapsibleViewIndex) != -1 && i9 >= i5) {
                return;
            }
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredWidth + paddingLeft + getPaddingRight() > i6) {
                    paddingLeft = getPaddingLeft();
                    paddingTop = (int) (paddingTop + this.spacingVertical + i8);
                    i7++;
                }
                boolean z2 = this.isExpanded;
                if (!z2 && i7 > this.notCollapsibleCalculatedLines) {
                    this.firstCollapsedChildIndex = i9;
                    return;
                }
                if (this.isAnimating && z2 && i7 > this.notCollapsibleCalculatedLines) {
                    childAt.setAlpha(AnimUtils.SCALE_DOWN);
                    this.animations.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, AnimUtils.SCALE_DOWN, 1.0f));
                }
                childAt.layout(paddingLeft, paddingTop, paddingLeft + measuredWidth, paddingTop + measuredHeight);
                paddingLeft = (int) (paddingLeft + measuredWidth + this.spacingHorizontal);
                i8 = measuredHeight;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0098 A[PHI: r2 r9
  0x0098: PHI (r2v3 int) = (r2v1 int), (r2v8 int) binds: [B:26:0x0085, B:31:0x0095] A[DONT_GENERATE, DONT_INLINE]
  0x0098: PHI (r9v2 int) = (r9v1 int), (r9v4 int) binds: [B:26:0x0085, B:31:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = View.MeasureSpec.getSize(i);
        if (!isCollapsibleByView()) {
            this.notCollapsibleCalculatedLines = this.notCollapsibleLines;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1;
        while (i5 < getChildCount()) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i, i4, childAt.getLayoutParams().width), ViewGroup.getChildMeasureSpec(i2, i4, childAt.getLayoutParams().height));
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (childAt.getLayoutParams().width == -1) {
                    measuredWidth = size;
                }
                if (i5 == 0) {
                    i6 = (int) (i6 + measuredHeight + this.spacingVertical);
                }
                int i8 = (measuredWidth + paddingLeft) + getPaddingRight() > size ? 1 : i4;
                View view = this.firstCollapsibleView;
                if (view == childAt) {
                    this.notCollapsibleCalculatedLines = i7;
                    this.firstCollapsibleViewIndex = i5;
                    this.canBeExpanded = true;
                }
                if (this.isExpanded || view != childAt) {
                    if (i8 != 0) {
                        paddingLeft = getPaddingLeft();
                        i7++;
                        if (this.isExpanded || i7 <= (i3 = this.notCollapsibleCalculatedLines) || i3 == 0) {
                            paddingTop = (int) (paddingTop + this.spacingVertical + i6);
                        } else {
                            measuredHeight = i6;
                        }
                    } else {
                        measuredHeight = i6;
                    }
                    paddingLeft = (int) (paddingLeft + measuredWidth + this.spacingHorizontal);
                    i6 = measuredHeight;
                }
                int i9 = this.notCollapsibleCalculatedLines;
                if (i9 > 0 && i7 > i9) {
                    this.canBeExpanded = true;
                    if (!this.isExpanded) {
                        break;
                    }
                }
            }
            i5++;
            i4 = 0;
        }
        setMeasuredDimension(size, View.resolveSize(paddingTop + i6 + getPaddingBottom(), i2));
    }

    public void resetView() {
        this.isExpanded = false;
        this.isAnimating = false;
        this.notCollapsibleLines = 2;
        this.notCollapsibleCalculatedLines = 0;
        this.firstCollapsedChildIndex = -1;
        this.firstCollapsibleView = null;
    }

    public void setExpanded(boolean z) {
        this.isExpanded = z;
    }

    public void setFirstCollapsibleView(View view) {
        this.firstCollapsibleView = view;
    }

    public void setNotCollapsibleLines(int i) {
        this.notCollapsibleLines = i;
    }

    public void toggle(boolean z) {
        this.isExpanded = !this.isExpanded;
        if (z) {
            Animator animatorItemHeightAnimator = itemHeightAnimator(this);
            if (this.isExpanded) {
                animatorItemHeightAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.widget.ExpandableFlowLayout.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        ObjectAnimator[] objectAnimatorArr = (ObjectAnimator[]) ExpandableFlowLayout.this.animations.toArray(new ObjectAnimator[0]);
                        if (ExpandableFlowLayout.this.animations.isEmpty()) {
                            return;
                        }
                        animatorSet.playTogether(objectAnimatorArr);
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        ExpandableFlowLayout.this.animations.clear();
                        ExpandableFlowLayout.this.isAnimating = false;
                        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.widget.ExpandableFlowLayout.1.1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator2) {
                                ExpandableFlowLayout.this.accessibilityFocusFirstCollapsedChild();
                            }
                        });
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        ExpandableFlowLayout.this.isAnimating = true;
                    }
                });
            }
            animatorItemHeightAnimator.start();
        }
    }

    public ExpandableFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.animations = n1.i();
        this.firstCollapsedChildIndex = -1;
        this.firstCollapsibleViewIndex = -1;
        init(attributeSet);
    }
}
