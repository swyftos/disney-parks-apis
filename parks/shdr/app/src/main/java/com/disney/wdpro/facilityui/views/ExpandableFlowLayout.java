package com.disney.wdpro.facilityui.views;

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
import com.disney.wdpro.facilityui.R;
import com.google.common.collect.Lists;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ExpandableFlowLayout extends FrameLayout {
    private static final int DEFAULT_COLLAPSED_LINES = 2;
    private static final float DEFAULT_SPACING = 12.0f;
    private List<ObjectAnimator> animations;
    private boolean canBeExpanded;
    private int firstCollapsedChildIndex;
    private View firstCollapsibleView;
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
        this.animations = Lists.newArrayList();
        this.firstCollapsedChildIndex = -1;
        init(null);
    }

    public ExpandableFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.animations = Lists.newArrayList();
        this.firstCollapsedChildIndex = -1;
        init(attributeSet);
    }

    private void init(AttributeSet attributeSet) {
        float fApplyDimension = TypedValue.applyDimension(1, DEFAULT_SPACING, getResources().getDisplayMetrics());
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.FlowLayout);
        this.spacingHorizontal = typedArrayObtainStyledAttributes.getDimension(R.styleable.FlowLayout_item_spacing, fApplyDimension);
        this.spacingVertical = typedArrayObtainStyledAttributes.getDimension(R.styleable.FlowLayout_row_spacing, fApplyDimension);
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
        int paddingLeft = getPaddingLeft();
        int i5 = i3 - i;
        int i6 = 1;
        int paddingTop = getPaddingTop();
        int i7 = 0;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredWidth + paddingLeft + getPaddingRight() > i5) {
                    paddingLeft = getPaddingLeft();
                    paddingTop = (int) (paddingTop + this.spacingVertical + i7);
                    i6++;
                }
                boolean z2 = this.isExpanded;
                if (!z2 && i6 > this.notCollapsibleCalculatedLines) {
                    this.firstCollapsedChildIndex = i8;
                    return;
                }
                if (this.isAnimating && z2 && i6 > this.notCollapsibleCalculatedLines) {
                    childAt.setAlpha(0.0f);
                    this.animations.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f));
                }
                childAt.layout(paddingLeft, paddingTop, paddingLeft + measuredWidth, paddingTop + measuredHeight);
                paddingLeft = (int) (paddingLeft + measuredWidth + this.spacingHorizontal);
                i7 = measuredHeight;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0092 A[PHI: r3 r9
  0x0092: PHI (r3v3 int) = (r3v1 int), (r3v8 int) binds: [B:26:0x007f, B:31:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0092: PHI (r9v3 int) = (r9v1 int), (r9v5 int) binds: [B:26:0x007f, B:31:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int iResolveSize = View.resolveSize(getWidth(), i);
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
                    measuredWidth = iResolveSize;
                }
                if (i5 == 0) {
                    i6 = measuredHeight;
                }
                int i8 = (measuredWidth + paddingLeft) + getPaddingRight() > iResolveSize ? 1 : i4;
                View view = this.firstCollapsibleView;
                if (view == childAt) {
                    this.notCollapsibleCalculatedLines = i7;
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
        setMeasuredDimension(iResolveSize, View.resolveSize(paddingTop + i6 + getPaddingBottom(), i2));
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
                animatorItemHeightAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.facilityui.views.ExpandableFlowLayout.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        ObjectAnimator[] objectAnimatorArr = (ObjectAnimator[]) ExpandableFlowLayout.this.animations.toArray(new ObjectAnimator[ExpandableFlowLayout.this.animations.size()]);
                        if (ExpandableFlowLayout.this.animations.isEmpty()) {
                            return;
                        }
                        animatorSet.playTogether(objectAnimatorArr);
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        ExpandableFlowLayout.this.animations.clear();
                        ExpandableFlowLayout.this.isAnimating = false;
                        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.facilityui.views.ExpandableFlowLayout.1.1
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
}
