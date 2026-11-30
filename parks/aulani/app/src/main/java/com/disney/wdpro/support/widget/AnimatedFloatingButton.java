package com.disney.wdpro.support.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class AnimatedFloatingButton extends LinearLayoutCompat {
    public static final float ALPHA_OFF = 1.0f;
    public static final int BOUNCE_ANIMATION_DELAY = 30000;
    public static final int EASE_ANIMATION_DURATION_SHORT = 100;
    public static final int EASE_IN_ANIMATION_DELAY = 3000;
    public static final int EASE_OUT_ANIMATION_DELAY = 500;
    public static final int NO_DURATION = 1;
    private static final String PROPERTY_X = "x";
    private final Context context;
    private final Point displayPoint;
    protected AnimatorListenerAdapter easeInAnimationListener;
    private View.OnClickListener onClickListener;
    private final View viewContainer;

    public AnimatedFloatingButton(Context context) {
        this(context, null);
    }

    public AnimatedFloatingButton(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatedFloatingButton(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        Point point = new Point();
        this.displayPoint = point;
        this.easeInAnimationListener = new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.widget.AnimatedFloatingButton.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                AnimatedFloatingButton.this.viewContainer.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AnimatedFloatingButton.this.animateEaseOut();
            }
        };
        this.context = context;
        Rect bounds = ((Activity) context).getWindowManager().getCurrentWindowMetrics().getBounds();
        point.set(bounds.width(), bounds.height());
        setBackground(ContextCompat.getDrawable(context, R.drawable.btn_animated_chat_snowball_blue));
        View viewInflate = inflate(context, R.layout.view_cta_animated_chat, this);
        this.viewContainer = viewInflate;
        viewInflate.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.support.widget.AnimatedFloatingButton.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
                AccessibilityUtil.addButtonSuffix(AnimatedFloatingButton.this.viewContainer, AnimatedFloatingButton.this.getEaseOutTextView().getContentDescription().toString());
                super.onInitializeAccessibilityEvent(host, event);
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View host, int action, Bundle args) {
                if (action == 16) {
                    AnimatedFloatingButton.this.doOnClick();
                    return true;
                }
                return super.performAccessibilityAction(host, action, args);
            }
        });
    }

    public void showAnimated() {
        this.viewContainer.measure(0, 0);
        animateEaseIn();
        animateBounce();
    }

    public void show() {
        this.viewContainer.measure(0, 0);
        float measuredWidth = this.displayPoint.x - this.viewContainer.getMeasuredWidth();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.viewContainer, PROPERTY_X, measuredWidth, getResources().getDimensionPixelSize(R.dimen.chat_holder_padding_right) + measuredWidth);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(1L);
        objectAnimatorOfFloat.start();
        getEaseOutTextView().setVisibility(0);
        this.viewContainer.setVisibility(0);
        animateBounce();
    }

    @Deprecated
    public void setup(String easeInText, String easeOutText, View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
        getEaseOutTextView().setText(easeOutText);
    }

    public void setup(String easeOutText, View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
        getEaseOutTextView().setText(easeOutText);
    }

    private void animateEaseIn() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.viewContainer, PROPERTY_X, this.displayPoint.x, this.displayPoint.x - this.viewContainer.getMeasuredWidth());
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setStartDelay(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        objectAnimatorOfFloat.addListener(this.easeInAnimationListener);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateEaseOut() {
        float measuredWidth = this.displayPoint.x - this.viewContainer.getMeasuredWidth();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.viewContainer, PROPERTY_X, measuredWidth, getResources().getDimensionPixelSize(R.dimen.chat_holder_padding_right) + measuredWidth);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setStartDelay(500L);
        objectAnimatorOfFloat.start();
    }

    public void animateBounce() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.viewContainer, PROPERTY_X, (this.displayPoint.x - this.viewContainer.getMeasuredWidth()) + getResources().getDimensionPixelSize(R.dimen.chat_holder_padding_right), this.displayPoint.x - this.viewContainer.getMeasuredWidth());
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setStartDelay(30000L);
        objectAnimatorOfFloat.addListener(this.easeInAnimationListener);
        objectAnimatorOfFloat.start();
    }

    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (this.viewContainer == null || ev.getAction() != 0) {
            return true;
        }
        if (AccessibilityUtil.getInstance(this.context).isEnabled()) {
            this.viewContainer.performAccessibilityAction(16, null);
            return true;
        }
        doOnClick();
        return true;
    }

    protected View getViewContainer() {
        return this.viewContainer;
    }

    protected TextView getEaseOutTextView() {
        return (TextView) findViewById(R.id.cta_easeOutTextView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doOnClick() {
        View view;
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener == null || (view = this.viewContainer) == null) {
            return;
        }
        onClickListener.onClick(view);
    }
}
