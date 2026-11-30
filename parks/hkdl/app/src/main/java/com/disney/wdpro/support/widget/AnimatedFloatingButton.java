package com.disney.wdpro.support.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class AnimatedFloatingButton extends LinearLayoutCompat {
    private final Context context;
    private final Point displayPoint;
    protected AnimatorListenerAdapter easeInAnimationListener;
    private View.OnClickListener onClickListener;
    private final View viewContainer;

    class a extends View.AccessibilityDelegate {
        a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            v80.b.e(AnimatedFloatingButton.this.viewContainer, AnimatedFloatingButton.this.getEaseOutTextView().getContentDescription().toString());
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            AnimatedFloatingButton.this.n();
            return true;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AnimatedFloatingButton.this.m();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AnimatedFloatingButton.this.viewContainer.setVisibility(0);
        }
    }

    public AnimatedFloatingButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void l() {
        View view = this.viewContainer;
        int i = this.displayPoint.x;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "x", i, i - view.getMeasuredWidth());
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setStartDelay(3000L);
        objectAnimatorOfFloat.addListener(this.easeInAnimationListener);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void m() {
        float measuredWidth = this.displayPoint.x - this.viewContainer.getMeasuredWidth();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.viewContainer, "x", measuredWidth, getResources().getDimensionPixelSize(j70.d.chat_holder_padding_right) + measuredWidth);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setStartDelay(500L);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        View view;
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener == null || (view = this.viewContainer) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected TextView getEaseOutTextView() {
        return (TextView) findViewById(j70.g.cta_easeOutTextView);
    }

    protected View getViewContainer() {
        return this.viewContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void k() {
        View view = this.viewContainer;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "x", (this.displayPoint.x - view.getMeasuredWidth()) + getResources().getDimensionPixelSize(j70.d.chat_holder_padding_right), this.displayPoint.x - this.viewContainer.getMeasuredWidth());
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.setStartDelay(30000L);
        objectAnimatorOfFloat.addListener(this.easeInAnimationListener);
        objectAnimatorOfFloat.start();
    }

    public void o(String str, View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
        getEaseOutTextView().setText(str);
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.viewContainer == null || motionEvent.getAction() != 0) {
            return true;
        }
        if (v80.b.k(this.context).l()) {
            this.viewContainer.performAccessibilityAction(16, null);
            return true;
        }
        n();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p() {
        this.viewContainer.measure(0, 0);
        float measuredWidth = this.displayPoint.x - this.viewContainer.getMeasuredWidth();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.viewContainer, "x", measuredWidth, getResources().getDimensionPixelSize(j70.d.chat_holder_padding_right) + measuredWidth);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(1L);
        objectAnimatorOfFloat.start();
        getEaseOutTextView().setVisibility(0);
        this.viewContainer.setVisibility(0);
        k();
    }

    public void q() {
        this.viewContainer.measure(0, 0);
        l();
        k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatedFloatingButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Point point = new Point();
        this.displayPoint = point;
        this.easeInAnimationListener = new b();
        this.context = context;
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = ((Activity) context).getWindowManager().getCurrentWindowMetrics().getBounds();
            point.set(bounds.width(), bounds.height());
        } else {
            ((Activity) context).getWindowManager().getDefaultDisplay().getSize(point);
        }
        setBackground(androidx.core.content.a.getDrawable(context, j70.e.btn_animated_chat_snowball_blue));
        View viewInflate = View.inflate(context, j70.i.view_cta_animated_chat, this);
        this.viewContainer = viewInflate;
        viewInflate.setAccessibilityDelegate(new a());
    }
}
