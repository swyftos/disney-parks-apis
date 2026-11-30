package com.disney.wdpro.opp.dine.ui.widget.expandable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import com.google.common.base.s;
import com.google.common.collect.n1;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CommonExpandableLayout extends FrameLayout {
    public static final int DEFAULT_ANIMATION_DURATION = 600;
    protected AnimatorSet animatorSet;
    protected BeforeStartAnimationListener beforeStartAnimationListenerListener;
    protected FrameLayout expandableContainer;
    private final List<OnExpandableViewToggleListener> expandableViewToggleListeners;
    protected boolean expandedState;
    protected Animator fadeAnim;
    protected LayoutInflater inflaterService;

    public interface BeforeStartAnimationListener {
        List<Animator> addPropertiesToAnimate(boolean z);
    }

    public interface OnExpandableViewToggleListener {
        void onCollapsed(boolean z);

        void onExpanded(boolean z);
    }

    public CommonExpandableLayout(Context context) {
        super(context);
        this.expandableViewToggleListeners = n1.i();
        init(context, null, 0);
    }

    private View.OnClickListener getOnClickListener() {
        return new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CommonExpandableLayout commonExpandableLayout = CommonExpandableLayout.this;
                commonExpandableLayout.toggleExpandedView(commonExpandableLayout.expandedState, false);
                CommonExpandableLayout commonExpandableLayout2 = CommonExpandableLayout.this;
                commonExpandableLayout2.expandedState = !commonExpandableLayout2.expandedState;
            }
        };
    }

    private void playTogetherAllValueAnimators(boolean z) {
        List<Animator> listAddPropertiesToAnimate = this.beforeStartAnimationListenerListener.addPropertiesToAnimate(z);
        listAddPropertiesToAnimate.add(this.fadeAnim);
        this.animatorSet.playTogether(listAddPropertiesToAnimate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void whenAnimationCollapse(boolean z) {
        this.expandableContainer.setVisibility(8);
        Iterator<OnExpandableViewToggleListener> it = this.expandableViewToggleListeners.iterator();
        while (it.hasNext()) {
            it.next().onCollapsed(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void whenAnimationExpand(boolean z) {
        this.expandableContainer.setVisibility(0);
        Iterator<OnExpandableViewToggleListener> it = this.expandableViewToggleListeners.iterator();
        while (it.hasNext()) {
            it.next().onExpanded(z);
        }
    }

    protected void extractArgs(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CommonExpandableLayout, 0, 0);
        try {
            this.expandedState = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CommonExpandableLayout_expandedInInitialState, false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    protected void inflateView(Context context) {
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.inflaterService = layoutInflater;
        layoutInflater.inflate(R.layout.common_custom_expandable_layout, (ViewGroup) this, true);
    }

    protected void init(Context context, AttributeSet attributeSet, int i) {
        inflateView(context);
        extractArgs(context, attributeSet);
        this.expandableContainer = (FrameLayout) findViewById(R.id.expandable_layout_container);
        toggleExpandedView(!this.expandedState, true);
    }

    protected void setBeforeStartAnimationListener(BeforeStartAnimationListener beforeStartAnimationListener) {
        this.beforeStartAnimationListenerListener = beforeStartAnimationListener;
    }

    public void setOnExpandableViewToggleListener(OnExpandableViewToggleListener onExpandableViewToggleListener) {
        this.expandableViewToggleListeners.add(onExpandableViewToggleListener);
    }

    protected void setViewToFireExpandCollapseActions(View view) {
        s.s(view);
        view.setOnClickListener(getOnClickListener());
    }

    public void toggleExpandedView(boolean z, final boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.animatorSet = animatorSet;
        animatorSet.setDuration(600L);
        Animator animator = this.fadeAnim;
        if (animator != null && animator.isRunning()) {
            this.fadeAnim.cancel();
        }
        if (z) {
            if (z2) {
                whenAnimationCollapse(z2);
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.expandableContainer, "alpha", 1.0f, AnimUtils.SCALE_DOWN);
            this.fadeAnim = objectAnimatorOfFloat;
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    CommonExpandableLayout.this.whenAnimationCollapse(z2);
                }
            });
            if (this.beforeStartAnimationListenerListener != null) {
                playTogetherAllValueAnimators(false);
            } else {
                this.animatorSet.play(this.fadeAnim);
            }
            this.animatorSet.start();
            return;
        }
        if (z2) {
            whenAnimationExpand(z2);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.expandableContainer, "alpha", AnimUtils.SCALE_DOWN, 1.0f);
        this.fadeAnim = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                CommonExpandableLayout.this.whenAnimationExpand(z2);
            }
        });
        if (this.beforeStartAnimationListenerListener != null) {
            playTogetherAllValueAnimators(true);
        } else {
            this.animatorSet.play(this.fadeAnim);
        }
        this.animatorSet.start();
    }

    public CommonExpandableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.expandableViewToggleListeners = n1.i();
        init(context, attributeSet, 0);
    }

    public CommonExpandableLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.expandableViewToggleListeners = n1.i();
        init(context, attributeSet, i);
    }
}
