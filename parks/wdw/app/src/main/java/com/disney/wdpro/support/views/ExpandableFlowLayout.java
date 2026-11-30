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
import com.google.common.collect.q1;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class ExpandableFlowLayout extends FrameLayout {
    private static final int DEFAULT_COLLAPSED_LINES = 2;
    private static final float DEFAULT_SPACING = 12.0f;
    private static final int NUMBER_OF_ITEMS_PER_CATEGORY = 6;
    private static final int TOGGLE_ANIMATION_DURATION = 200;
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

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: com.disney.wdpro.support.views.ExpandableFlowLayout$a$a, reason: collision with other inner class name */
        class C0021a extends AnimatorListenerAdapter {
            C0021a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ExpandableFlowLayout.this.c();
            }
        }

        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AnimatorSet animatorSet = new AnimatorSet();
            if (ExpandableFlowLayout.this.animations.isEmpty()) {
                return;
            }
            animatorSet.playTogether(ExpandableFlowLayout.this.animations);
            animatorSet.setDuration(200L);
            animatorSet.start();
            ExpandableFlowLayout.this.animations.clear();
            ExpandableFlowLayout.this.isAnimating = false;
            animatorSet.addListener(new C0021a());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ExpandableFlowLayout.this.isAnimating = true;
        }
    }

    private static class b implements ValueAnimator.AnimatorUpdateListener {
        private final View view;

        public b(View view) {
            this.view = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
            layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            this.view.setLayoutParams(layoutParams);
        }
    }

    public ExpandableFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.animations = q1.i();
        this.firstCollapsedChildIndex = -1;
        e(attributeSet);
    }

    private int d() {
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (getChildAt(i2).getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private void e(AttributeSet attributeSet) {
        float fApplyDimension = TypedValue.applyDimension(1, DEFAULT_SPACING, getResources().getDisplayMetrics());
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h80.n.FlowLayout);
        this.spacingHorizontal = typedArrayObtainStyledAttributes.getDimension(h80.n.FlowLayout_item_spacing, fApplyDimension);
        this.spacingVertical = typedArrayObtainStyledAttributes.getDimension(h80.n.FlowLayout_row_spacing, fApplyDimension);
        typedArrayObtainStyledAttributes.recycle();
        this.isExpanded = false;
        this.isAnimating = false;
        this.notCollapsibleLines = 2;
    }

    private float getSystemAnimationDuration() {
        return Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 0.0f);
    }

    private Animator i(View view) {
        int measuredHeight = view.getMeasuredHeight();
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(measuredHeight, 0));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(measuredHeight, view.getMeasuredHeight());
        valueAnimatorOfInt.addUpdateListener(new b(view));
        return valueAnimatorOfInt;
    }

    public void c() {
        int i = this.firstCollapsedChildIndex;
        if (i > 0) {
            getChildAt(i).sendAccessibilityEvent(8);
        }
    }

    public boolean f() {
        return this.firstCollapsibleView != null;
    }

    public boolean g() {
        return this.isExpandable;
    }

    public boolean h() {
        return this.isExpanded;
    }

    public void j(boolean z) {
        this.isExpanded = !this.isExpanded;
        if (z) {
            Animator animatorI = i(this);
            if (this.isExpanded) {
                animatorI.addListener(new a());
            }
            animatorI.start();
        }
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
                if (!this.isExpanded && i6 > this.notCollapsibleCalculatedLines) {
                    this.firstCollapsedChildIndex = i8;
                    return;
                }
                if (getSystemAnimationDuration() > 0.0f && this.isAnimating && this.isExpanded && i6 > this.notCollapsibleCalculatedLines) {
                    childAt.setAlpha(0.0f);
                    this.animations.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f));
                }
                childAt.layout(paddingLeft, paddingTop, paddingLeft + measuredWidth, paddingTop + measuredHeight);
                paddingLeft = (int) (paddingLeft + measuredWidth + this.spacingHorizontal);
                i7 = measuredHeight;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int iResolveSize = View.resolveSize(getWidth(), i);
        if (!f()) {
            this.notCollapsibleCalculatedLines = d() <= NUMBER_OF_ITEMS_PER_CATEGORY ? Math.max(d(), this.notCollapsibleLines) : this.notCollapsibleLines;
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
                int i8 = (measuredWidth + paddingLeft) + getPaddingRight() > iResolveSize ? 1 : i4;
                View view = this.firstCollapsibleView;
                if (view == childAt) {
                    this.notCollapsibleCalculatedLines = i7;
                    this.isExpandable = true;
                }
                if (this.isExpanded || view != childAt) {
                    if (i8 != 0) {
                        paddingLeft = getPaddingLeft();
                        i7++;
                        if (this.isExpanded || i7 <= (i3 = this.notCollapsibleCalculatedLines) || i3 == 0) {
                            paddingTop = (int) (paddingTop + this.spacingVertical + i6);
                        }
                    }
                    paddingLeft = (int) (paddingLeft + measuredWidth + this.spacingHorizontal);
                    i6 = measuredHeight;
                }
                int i9 = this.notCollapsibleCalculatedLines;
                if (i9 > 0 && i7 >= i9) {
                    this.isExpandable = true;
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

    public void setNotCollapsibleLines(Integer num) {
        this.notCollapsibleLines = num.intValue();
    }
}
