package com.disney.wdpro.support.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.R$styleable;
import com.google.common.collect.Lists;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ExpandableFlowLayout extends FrameLayout {
    private List<ObjectAnimator> animations;
    private int firstCollapsedChildIndex;
    private View firstCollapsibleView;
    private boolean isAnimating;
    private boolean isExpandable;
    private boolean isExpanded;
    private int notCollapsibleCalculatedLines;
    private int notCollapsibleLines;
    private float spacingHorizontal;
    private float spacingVertical;

    public ExpandableFlowLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.animations = Lists.newArrayList();
        this.firstCollapsedChildIndex = -1;
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        float fApplyDimension = TypedValue.applyDimension(1, 12.0f, getResources().getDisplayMetrics());
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.FlowLayout);
        this.spacingHorizontal = typedArrayObtainStyledAttributes.getDimension(R$styleable.FlowLayout_item_spacing, fApplyDimension);
        this.spacingVertical = typedArrayObtainStyledAttributes.getDimension(R$styleable.FlowLayout_row_spacing, fApplyDimension);
        typedArrayObtainStyledAttributes.recycle();
        this.isExpanded = false;
        this.isAnimating = false;
        this.notCollapsibleLines = 2;
    }

    private int countVisibleItems() {
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (getChildAt(i2).getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        int iMax;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int iResolveSize = View.resolveSize(getWidth(), widthMeasureSpec);
        if (!isCollapsibleByView()) {
            if (countVisibleItems() <= 6) {
                iMax = Math.max(countVisibleItems(), this.notCollapsibleLines);
            } else {
                iMax = this.notCollapsibleLines;
            }
            this.notCollapsibleCalculatedLines = iMax;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i3 < getChildCount()) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                childAt.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, i2, childAt.getLayoutParams().width), ViewGroup.getChildMeasureSpec(heightMeasureSpec, i2, childAt.getLayoutParams().height));
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (childAt.getLayoutParams().width == -1) {
                    DLog.w("a child width of MATCH_PARENT not supported in FlowLayout", new Object[i2]);
                    measuredWidth = iResolveSize;
                }
                int i6 = (measuredWidth + paddingLeft) + getPaddingRight() > iResolveSize ? 1 : i2;
                View view = this.firstCollapsibleView;
                if (view == childAt) {
                    this.notCollapsibleCalculatedLines = i5;
                    this.isExpandable = true;
                }
                if (this.isExpanded || view != childAt) {
                    if (i6 != 0) {
                        paddingLeft = getPaddingLeft();
                        i5++;
                        if (this.isExpanded || i5 <= (i = this.notCollapsibleCalculatedLines) || i == 0) {
                            paddingTop = (int) (paddingTop + this.spacingVertical + i4);
                        }
                    }
                    paddingLeft = (int) (paddingLeft + measuredWidth + this.spacingHorizontal);
                    i4 = measuredHeight;
                }
                int i7 = this.notCollapsibleCalculatedLines;
                if (i7 > 0 && i5 >= i7) {
                    this.isExpandable = true;
                    if (!this.isExpanded) {
                        break;
                    }
                }
            }
            i3++;
            i2 = 0;
        }
        setMeasuredDimension(iResolveSize, View.resolveSize(paddingTop + i4 + getPaddingBottom(), heightMeasureSpec));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int paddingLeft = getPaddingLeft();
        int i = right - left;
        int i2 = 1;
        int paddingTop = getPaddingTop();
        int i3 = 0;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredWidth + paddingLeft + getPaddingRight() > i) {
                    paddingLeft = getPaddingLeft();
                    paddingTop = (int) (paddingTop + this.spacingVertical + i3);
                    i2++;
                }
                if (!this.isExpanded && i2 > this.notCollapsibleCalculatedLines) {
                    this.firstCollapsedChildIndex = i4;
                    return;
                }
                if (getSystemAnimationDuration() > 0.0f && this.isAnimating && this.isExpanded && i2 > this.notCollapsibleCalculatedLines) {
                    childAt.setAlpha(0.0f);
                    this.animations.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f));
                }
                childAt.layout(paddingLeft, paddingTop, paddingLeft + measuredWidth, paddingTop + measuredHeight);
                paddingLeft = (int) (paddingLeft + measuredWidth + this.spacingHorizontal);
                i3 = measuredHeight;
            }
        }
    }

    private float getSystemAnimationDuration() {
        return Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 0.0f);
    }

    public void toggle(boolean withAnimation) {
        this.isExpanded = !this.isExpanded;
        if (withAnimation) {
            Animator animatorItemHeightAnimator = itemHeightAnimator(this);
            if (this.isExpanded) {
                animatorItemHeightAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.views.ExpandableFlowLayout.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animation) {
                        ExpandableFlowLayout.this.isAnimating = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        if (ExpandableFlowLayout.this.animations.isEmpty()) {
                            return;
                        }
                        animatorSet.playTogether(ExpandableFlowLayout.this.animations);
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        ExpandableFlowLayout.this.animations.clear();
                        ExpandableFlowLayout.this.isAnimating = false;
                        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.views.ExpandableFlowLayout.1.1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animation2) {
                                ExpandableFlowLayout.this.accessibilityFocusFirstCollapsedChild();
                            }
                        });
                    }
                });
            }
            animatorItemHeightAnimator.start();
        }
    }

    public boolean isExpandable() {
        return this.isExpandable;
    }

    public void setExpanded(boolean value) {
        this.isExpanded = value;
    }

    public boolean isExpanded() {
        return this.isExpanded;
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

    public void setNotCollapsibleLines(Integer notCollapsibleLines) {
        this.notCollapsibleLines = notCollapsibleLines.intValue();
    }

    public void setFirstCollapsibleView(View firstCollapsibleView) {
        this.firstCollapsibleView = firstCollapsibleView;
    }

    public boolean isCollapsibleByView() {
        return this.firstCollapsibleView != null;
    }

    private static class LayoutHeightUpdateListener implements ValueAnimator.AnimatorUpdateListener {
        private final View view;

        public LayoutHeightUpdateListener(View view) {
            this.view = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
            layoutParams.height = ((Integer) animation.getAnimatedValue()).intValue();
            this.view.setLayoutParams(layoutParams);
        }
    }
}
